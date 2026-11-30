package tess.vs.valkyriensable.wrapped.sable.plot;

import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelReactionWheel;
import dev.ryanhcode.sable.api.block.BlockSubLevelLiftProvider;
import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.plot.EmbeddedPlotLevelAccessor;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import it.unimi.dsi.fastutil.objects.ObjectCollection;
import kotlin.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.primitives.AABBic;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.util.VectorConversionsMCKt;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

import java.util.*;

public class VSServerSubLevelPlot extends ServerLevelPlot {
    public VSServerSubLevelPlot(SubLevelContainer plotContainer, int x, int z, VSServerSubLevel subLevel) {
        super(plotContainer, x, z, 0, subLevel);
    }

    private Map<ChunkPos, PlotChunkHolder> chunkHolders = new HashMap<>();

    public void afterInit() {
        getSubLevel().getShip().getActiveChunksSet().forEach((cx, cz) -> {
            Level l = getSubLevel().getLevel();
            LevelChunk c = l.getChunk(cx, cz);
            c.getBlockEntities().forEach((pos, be) -> {
                if (be instanceof BlockEntitySubLevelActor actor)
                    blockEntityActors.put(pos, actor);
            });
            chunkHolders.computeIfAbsent(c.getPos(), (cPos) -> new VSPlotChunkHolder(cPos, getSubLevel()));
        });
    }

    @Override
    public void addContraption(KinematicContraption contraption) {

    }

    @Override
    public void removeContraption(KinematicContraption contraption) {

    }

    @Override
    public Collection<KinematicContraption> getContraptions() {
        return super.getContraptions();
    }

    @Override
    public void tick() {

    }

    @Override
    public EmbeddedPlotLevelAccessor getEmbeddedLevelAccessor() {
        return super.getEmbeddedLevelAccessor();
    }

    @Override
    public BlockPos getCenterBlock() {
        return VectorConversionsMCKt.toBlockPos(getSubLevel().getShip().getChunkClaim().getCenterBlockCoordinates(VSGameUtilsKt.getYRange(getSubLevel().getLevel()), new Vector3i()));
    }

    @Override
    protected void newChunk(ChunkPos pos, LevelChunk chunk, boolean initializeLighting) {

    }

    @Override
    public LevelLightEngine getLightEngine() {
        return super.getLightEngine();
    }

    @Override
    public void newEmptyChunk(ChunkPos pos) {

    }

    @Override
    protected void onRemoveChunkHolder(LevelChunk levelChunk) {
        super.onRemoveChunkHolder(levelChunk);
    }

    @Override
    public void expandIfNecessary(BlockPos blockPos) {

    }

    @Override
    public void setBiome(ResourceKey<Biome> biome) {
        super.setBiome(biome);
    }

    @Override
    public void addChunkHolder(ChunkPos localChunkPos, PlotChunkHolder holder, boolean initializeLighting) {

    }

    @Override
    public LevelChunk getChunk(ChunkPos local) {
        return getSubLevel().getLevel().getChunk(local.x, local.z);
    }

    @Override
    public ChunkPos getCenterChunk() {
        return new ChunkPos(getSubLevel().getShip().getChunkClaim().getXMiddle(), getSubLevel().getShip().getChunkClaim().getZMiddle());
    }

    @Override
    public Collection<PlotChunkHolder> getLoadedChunks() {
        return chunkHolders.values();
    }

    @Override
    public void updateBoundingBox() {
        AABBic shipAABB = ((ActuallyShip)getSubLevel()).getShip().getShipAABB();
        if (shipAABB == null)
            return;
        if (this.localBounds == null)
            localBounds = new BoundingBox3i(shipAABB.minX(), shipAABB.minY(), shipAABB.minZ(), shipAABB.maxX(), shipAABB.maxY(), shipAABB.maxZ());
        else
            localBounds.set(shipAABB.minX(), shipAABB.minY(), shipAABB.minZ(), shipAABB.maxX(), shipAABB.maxY(), shipAABB.maxZ());
    }

    @Override
    public BoundingBox3ic getBoundingBox() {
        return super.getBoundingBox();
    }

    @Override
    public void setBoundingBox(BoundingBox3ic bounds) {

    }

    @Override
    public void onRemove() {

    }

    @Override
    public void kickAllEntities() {
        super.kickAllEntities();
    }

    @Override
    public void destroyAllBlocks() {
        super.destroyAllBlocks();
    }

    @Override
    public CompoundTag save() {
        return new CompoundTag();
    }

    @Override
    public void load(CompoundTag tag) {

    }

    @Override
    public void onBlockChange(BlockPos pos, BlockState state) {
        final Level level = getSubLevel().getLevel();
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof BlockEntitySubLevelActor actor) {
            blockEntityActors.put(pos, actor);
        } else {
            blockEntityActors.remove(pos);
        }
        chunkHolders.computeIfAbsent(new ChunkPos(pos), (cPos) -> new VSPlotChunkHolder(cPos, getSubLevel()));
    }

    @Override
    public Iterable<BlockEntitySubLevelActor> getBlockEntityActors() {
        return super.getBlockEntityActors();
    }

    @Override
    public Collection<BlockEntitySubLevelReactionWheel> getBlockEntityReactionWheels() {
        return super.getBlockEntityReactionWheels();
    }

    @Override
    public Set<Map.Entry<BlockPos, BlockEntitySubLevelReactionWheel>> getBlockEntityReactionWheelMap() {
        return super.getBlockEntityReactionWheelMap();
    }

    @Override
    public ObjectCollection<BlockSubLevelLiftProvider.LiftProviderContext> getLiftProviders() {
        return super.getLiftProviders();
    }

    @Override
    public VSServerSubLevel getSubLevel() {
        return (VSServerSubLevel)super.getSubLevel();
    }

    @Override
    public @Nullable PlotChunkHolder getChunkHolder(ChunkPos local) {
        return super.getChunkHolder(local);
    }
}
