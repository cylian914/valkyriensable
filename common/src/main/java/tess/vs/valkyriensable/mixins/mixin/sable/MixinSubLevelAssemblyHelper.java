package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import kotlin.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.RoundingMode;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;
import tess.vs.valkyriensable.wrapped.sable.SubLevelWrapper;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Mixin(SubLevelAssemblyHelper.class)
public class MixinSubLevelAssemblyHelper {
    @WrapMethod(method = "assembleBlocks")
    private static ServerSubLevel useVSAssemblyAnchorIsShip(ServerLevel level, BlockPos anchor, Iterable<BlockPos> blocks, BoundingBox3ic bounds, Operation<ServerSubLevel> original) {
        Ship anchorShip;
        if ((anchorShip = ValkyrienSkies.getShipManagingBlock(level, anchor)) != null) {
           /* Pair<BlockPos, BlockPos> aabb = ShipAssembler.findMinAndMax(blocks);
            BlockPos minB = aabb.getFirst();
            BlockPos maxB = aabb.getSecond();
            Vector3d oldMin = ValkyrienSkies.toJOMLd(minB);
            Vector3d oldMax = ValkyrienSkies.toJOMLd(maxB);

            //offset to center from corner of structure
            Vector3d offset = oldMax.get(new Vector3d())
                    .sub(oldMin)
                    .add(1.0, 1.0, 1.0)
                    .div(2.0);
            Vector3d fromCenter = offset.get(new Vector3d()).add(oldMin);
            Vector3d worldOldCenter = anchorShip.getShipToWorld().transformPosition(fromCenter.get(new Vector3d()));
            Ship ship = VSGameUtilsKt.getShipObjectWorld(level).createNewShipAtBlock(
                    new Vector3i(worldOldCenter, RoundingMode.FLOOR),
                    false,
                    anchorShip.getTransform().getScaling().x(), ValkyrienSkies.getDimensionId(level)
            );*/
            Set<BlockPos> b = new HashSet<>();
            blocks.forEach(b::add);
            return (ServerSubLevel) SubLevelWrapper.get(level).getWrapSubLevel(ShipAssembler.assembleToShipFull(level, b, anchorShip.getTransform().getScaling().x(), anchor).getShip());
        }
        else
            return original.call(level, anchor, blocks, bounds);
    }

}
