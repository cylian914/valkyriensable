package tess.vs.valkyriensable.wrapped.VS;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import org.joml.Vector3i;
import org.valkyrienskies.core.api.world.LevelYRange;
import org.valkyrienskies.core.impl.chunk_tracking.ShipActiveChunksSet;

public class SableActiveChunkSet extends ShipActiveChunksSet {
    public SableActiveChunkSet(LongOpenHashSet chunkClaimSet) {
        super(chunkClaimSet);
    }

    @Override
    public boolean addChunkPos(int chunkX, int chunkZ) {
        return super.addChunkPos(chunkX, chunkZ);
    }

    @Override
    public boolean containsChunkPos(int i, int i1) {
        return super.containsChunkPos(i, i1);
    }

    @Override
    public void getMinMaxWorldPos(Vector3i vector3i, Vector3i vector3i1, LevelYRange levelYRange) {
        super.getMinMaxWorldPos(vector3i, vector3i1, levelYRange);
    }

    @Override
    public int getTotalChunks() {
        return super.getTotalChunks();
    }

    @Override
    public boolean removeChunkPos(int i, int i1) {
        return super.removeChunkPos(i, i1);
    }
}
