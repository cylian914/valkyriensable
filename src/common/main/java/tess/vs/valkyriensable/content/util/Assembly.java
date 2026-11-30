package tess.vs.valkyriensable.content.util;

import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.AABB;
import org.joml.*;
import org.joml.primitives.AABBi;
import org.joml.primitives.AABBic;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.api.ships.ShipTeleportData;
import org.valkyrienskies.core.internal.ships.VsiServerShip;
import org.valkyrienskies.core.internal.world.VsiServerShipWorld;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.assembly.AssemblyUtil;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;
import org.valkyrienskies.mod.common.util.VectorConversionsMCKt;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.Wrapped;
import tess.vs.valkyriensable.wrapped.sable.ActuallySubLevel;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

public class Assembly {
    public static SubLevel toSable(ServerShip ship) {
        if (ship instanceof ActuallySubLevel as)
            return as.getSubLevel();
        Set<BlockPos> pos = new HashSet<>();
        ServerLevel level = VSGameUtilsKt.getLevelFromDimensionId(ValkyrienSkiesMod.getCurrentServer(), ship.getChunkClaimDimension());
        ship.getActiveChunksSet().forEach((x, z) -> {
            LevelChunk c = level.getChunk(x, z);
            for (int s = c.getMinSection(); s < c.getMaxSection(); s++) {
                LevelChunkSection section = c.getSection(c.getSectionIndexFromSectionY(s));
                if (section.hasOnlyAir())
                    continue;
                for (int i = 0; i < SectionPos.SECTION_SIZE; i++) {
                    for (int j = 0; j < SectionPos.SECTION_SIZE; j++) {
                        for (int k = 0; k < SectionPos.SECTION_SIZE; k++) {
                            BlockState state = section.getStates().get(i, j, k);
                            if (state.isAir())
                                continue;
                            pos.add(c.getPos().getBlockAt(i, j + (s * LevelChunkSection.SECTION_HEIGHT), k));
                        }
                    }
                }
            }
        });
        BlockPos centerBlockPos = VectorConversionsMCKt.toBlockPos(ship.getChunkClaim().getCenterBlockCoordinates(VSGameUtilsKt.getYRange(level), new Vector3i()));
        AABBic shipBB = ship.getShipAABB();
        BoundingBox3i bb = new BoundingBox3i(shipBB.minX(), shipBB.minY(), shipBB.minZ(), shipBB.maxX(), shipBB.maxY(), shipBB.maxZ());
        Vector3dc position =  ship.getTransform().getPosition();
        Quaterniondc rot = ship.getTransform().getRotation();
        ServerSubLevel sb = SubLevelAssemblyHelper.assembleBlocks(level, centerBlockPos, pos, bb);
        final ServerSubLevelContainer container = SubLevelContainer.getContainer(level);
        final SubLevelPhysicsSystem physicsSystem = container.physicsSystem();
        physicsSystem.getPipeline().teleport(sb, position, rot);
        return sb;
    }

    public static Ship toVS(ServerSubLevel sb) {
        if (sb instanceof ActuallyShip as)
            return as.getShip();

        Set<BlockPos> pos = new HashSet<>();
        for (PlotChunkHolder plot : sb.getPlot().getLoadedChunks()) {
            LevelChunk c = plot.getChunk();
            for (int s = c.getMinSection(); s < c.getMaxSection(); s++) {
                LevelChunkSection section = c.getSection(c.getSectionIndexFromSectionY(s));
                if (section.hasOnlyAir())
                    continue;
                for (int i = 0; i < SectionPos.SECTION_SIZE; i++) {
                    for (int j = 0; j < SectionPos.SECTION_SIZE; j++) {
                        for (int k = 0; k < SectionPos.SECTION_SIZE; k++) {
                            BlockState state = section.getStates().get(i, j, k);
                            if (state.isAir())
                                continue;
                            pos.add(c.getPos().getBlockAt(i, j + (s * LevelChunkSection.SECTION_HEIGHT), k));
                        }
                    }
                }
            }
        }


        final RigidBodyHandle handle = SubLevelContainer.getContainer(sb.getLevel()).physicsSystem().getPhysicsHandle(sb);
        Vector3dc linearVelocity = handle.getLinearVelocity(new Vector3d());
        Vector3dc angularVelocity = handle.getAngularVelocity(new Vector3d());
        ServerShip ship = ShipAssembler.assembleToShip(sb.getLevel(), pos, sb.logicalPose().scale().x);
        ((VsiServerShip) ship).unsafeSetKinematics(
                VSGameUtilsKt.getVsCore().newBodyKinematics(
                        linearVelocity,
                        angularVelocity,
                        VSGameUtilsKt.getVsCore().newBodyTransform(
                                sb.logicalPose().position(),
                                sb.logicalPose().orientation().normalize(),
                                ship.getTransform().getScaling(),
                                sb.logicalPose().rotationPoint()
                        )
                )
        );
        sb.markRemoved();
        return ship;
    }
}
