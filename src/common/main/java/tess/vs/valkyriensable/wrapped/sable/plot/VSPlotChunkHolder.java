package tess.vs.valkyriensable.wrapped.sable.plot;

import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.plot.HeatDataChunkSection;
import dev.ryanhcode.sable.sublevel.plot.PlotChunkHolder;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.lighting.LevelLightEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.primitives.AABBic;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

public class VSPlotChunkHolder extends PlotChunkHolder {
    private VSServerSubLevel subLevel;
    private BoundingBox3i box = new BoundingBox3i();

    public VSPlotChunkHolder(LevelChunk chunk, ChunkPos pos, LevelHeightAccessor levelHeightAccessor, LevelLightEngine levelLightEngine, LevelChangeListener levelChangeListener, PlayerProvider playerProvider, VSServerSubLevel subLevel) {
        super(chunk, pos, levelHeightAccessor, levelLightEngine, levelChangeListener, playerProvider);
        this.subLevel = subLevel;
        buildBoundingBox();
    }

    public VSPlotChunkHolder(ChunkPos pos, VSServerSubLevel subLevel) {
        this(subLevel.getLevel().getChunk(pos.x, pos.z), pos, subLevel.getLevel().getChunk(pos.x, pos.z).getHeightAccessorForGeneration(), null, null, null, subLevel);
    }

    @Override
    public void handleBlockChange(int x, int y, int z, BlockState oldState, BlockState newState) {

    }

    @Override
    protected void buildBoundingBox() {
        if (subLevel == null)
            return;
        AABBic shipAABB = subLevel.getShip().getShipAABB();
        if (shipAABB == null)
            return;
        box.set(0, subLevel.getShip().getShipAABB().minY(), 0, 16, subLevel.getShip().getShipAABB().maxY(), 16);
    }

    @Override
    public BoundingBox3ic getBoundingBox() {
        return box;
    }

    @Override
    public @NotNull LevelChunk getTickingChunk() {
        return super.getTickingChunk();
    }

    @Override
    public @Nullable HeatDataChunkSection getHeatSection(int y) {
        return null;
    }

    @Override
    public void setHeatSection(int y, HeatDataChunkSection section) {

    }
}
