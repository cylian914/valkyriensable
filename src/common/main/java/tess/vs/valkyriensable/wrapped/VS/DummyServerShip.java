package tess.vs.valkyriensable.wrapped.VS;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.primitives.AABBdc;
import org.joml.primitives.AABBic;
import org.valkyrienskies.core.api.bodies.properties.BodyKinematics;
import org.valkyrienskies.core.api.bodies.properties.BodyTransform;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.ServerShipTransformProvider;
import org.valkyrienskies.core.api.ships.properties.ChunkClaim;
import org.valkyrienskies.core.api.ships.properties.IShipActiveChunksSet;
import org.valkyrienskies.core.api.ships.properties.ShipInertiaData;
import org.valkyrienskies.core.api.ships.properties.ShipTransform;

public class DummyServerShip implements ServerShip {
    @Override
    public @NotNull ShipInertiaData getInertiaData() {
        return null;
    }

    @Override
    public @Nullable String getSlug() {
        return "";
    }

    @Override
    public void setSlug(String s) {

    }

    @Override
    public boolean isStatic() {
        return false;
    }

    @Override
    public void setStatic(boolean b) {

    }

    @Override
    public @Nullable ServerShipTransformProvider getTransformProvider() {
        return null;
    }

    @Override
    public void setTransformProvider(ServerShipTransformProvider serverShipTransformProvider) {

    }

    @Override
    public void unsafeSetTransform(BodyTransform bodyTransform) {

    }

    @Override
    public long getId() {
        return 0;
    }

    @Override
    public @Nullable Long getBodyId() {
        return 0L;
    }

    @Override
    public void setBodyId(Long aLong) {

    }

    @Override
    public @NotNull BodyKinematics getKinematics() {
        return null;
    }

    @Override
    public @NotNull ShipTransform getPrevTickTransform() {
        return null;
    }

    @Override
    public @NotNull ChunkClaim getChunkClaim() {
        return null;
    }

    @Override
    public @NotNull String getChunkClaimDimension() {
        return "";
    }

    @Override
    public @NotNull AABBdc getWorldAABB() {
        return null;
    }

    @Override
    public @Nullable AABBic getShipAABB() {
        return null;
    }

    @Override
    public @NotNull IShipActiveChunksSet getActiveChunksSet() {
        return null;
    }
}
