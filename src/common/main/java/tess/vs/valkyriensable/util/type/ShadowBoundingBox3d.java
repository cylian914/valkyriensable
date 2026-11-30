package tess.vs.valkyriensable.util.type;

import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import org.joml.primitives.AABBdc;

public class ShadowBoundingBox3d extends BoundingBox3d {
    public AABBdc master;

    public ShadowBoundingBox3d(AABBdc aabb) {
        this.master = aabb;
    }

    @Override
    public double minX() {
        return this.maxX = master.minX();
    }

    @Override
    public double minY() {
        return this.minY = master.minY();
    }

    @Override
    public double minZ() {
        return this.minZ = master.minZ();
    }

    @Override
    public double maxX() {
        return this.maxX = master.maxX();
    }

    @Override
    public double maxY() {
        return this.maxY = master.maxY();
    }

    @Override
    public double maxZ() {
        return this.maxZ = master.maxZ();
    }
}
