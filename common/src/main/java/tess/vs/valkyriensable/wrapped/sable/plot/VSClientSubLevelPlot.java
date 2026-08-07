package tess.vs.valkyriensable.wrapped.sable.plot;

import dev.ryanhcode.sable.api.block.BlockEntitySubLevelActor;
import dev.ryanhcode.sable.api.block.BlockEntitySubLevelReactionWheel;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.plot.ClientLevelPlot;
import dev.ryanhcode.sable.sublevel.plot.EmbeddedPlotLevelAccessor;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3dc;
import org.joml.primitives.AABBic;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.VSClientSubLevel;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class VSClientSubLevelPlot extends ClientLevelPlot {
    /**
     * Creates a new plot at the given plot coordinate.
     *
     * @param plotContainer the parent plot container of this level plot
     * @param x             the global X coordinate of the plot, in units of {@code 1 << logSize} chunks
     * @param z             the global Z coordinate of the plot, in units of {@code 1 << logSize} chunks
     * @param subLevel      the sub-level using this plot
     */
    public VSClientSubLevelPlot(SubLevelContainer plotContainer, int x, int z, VSClientSubLevel subLevel) {
        super(plotContainer, x, z, 0, subLevel);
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
        return super.getCenterBlock();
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
        super.expandIfNecessary(blockPos);
    }

    @Override
    public void addChunkHolder(ChunkPos localChunkPos, PlotChunkHolder holder, boolean initializeLighting) {

    }

    @Override
    public LevelChunk getChunk(ChunkPos local) {
        return super.getChunk(local);
    }

    @Override
    public ChunkPos getCenterChunk() {
        return super.getCenterChunk();
    }

    @Override
    public Collection<PlotChunkHolder> getLoadedChunks() {
        return super.getLoadedChunks();
    }

    @Override
    public void updateBoundingBox() {
        AABBic shipAABB = ((ActuallyShip)getSubLevel()).getShip().getShipAABB();
        if (this.localBounds == null)
            localBounds = new BoundingBox3i(shipAABB.minX(), shipAABB.minY(), shipAABB.minZ(), shipAABB.maxX(), shipAABB.maxY(), shipAABB.maxZ());
        else
            localBounds.set(shipAABB.minX(), shipAABB.minY(), shipAABB.minZ(), shipAABB.maxX(), shipAABB.maxY(), shipAABB.maxZ());
    }

    @Override
    public BoundingBox3ic getBoundingBox() {
        updateBoundingBox();
        return super.getBoundingBox();
    }

    @Override
    public void setBoundingBox(BoundingBox3ic bounds) {

    }

    @Override
    public void onRemove() {

    }

    @Override
    public void onBlockChange(BlockPos pos, BlockState state) {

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
    public boolean contains(double x, double z) {
        return VSGameUtilsKt.getShipManagingPos(this.getSubLevel().getLevel(), x,0, z) != null;
    }

    @Override
    public boolean contains(Vec3 point) {
        return super.contains(point);
    }

    @Override
    public boolean contains(Vector3dc point) {
        return super.contains(point);
    }

    @Override
    public ChunkPos getChunkMin() {
        return new ChunkPos(((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getXStart(), ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getZStart());
    }

    @Override
    public ChunkPos getChunkMax() {
        return new ChunkPos(((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getXEnd(), ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getXEnd());

    }

    @Override
    public boolean contains(ChunkPos chunk) {
        return ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().contains(chunk.x, chunk.z);
    }

    @Override
    public ChunkPos toLocal(ChunkPos global) {
        return new ChunkPos(global.x - ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getXMiddle(),
                global.z - ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getZMiddle());
    }

    @Override
    public ChunkPos toGlobal(ChunkPos local) {
        return new ChunkPos(local.x + ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getXMiddle(),
                local.z + ((ActuallyShip)getSubLevel()).getShip().getChunkClaim().getZMiddle());
    }

    @Override
    public @Nullable PlotChunkHolder getChunkHolder(ChunkPos local) {
        return super.getChunkHolder(local);
    }
}
