package tess.vs.valkyriensable.wrapped.VS;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4dc;
import org.joml.Vector3dc;
import org.joml.primitives.AABBdc;
import org.joml.primitives.AABBic;
import org.valkyrienskies.core.api.bodies.properties.BodyKinematics;
import org.valkyrienskies.core.api.bodies.properties.BodyTransform;
import org.valkyrienskies.core.api.ships.properties.ChunkClaim;
import org.valkyrienskies.core.api.ships.properties.IShipActiveChunksSet;
import org.valkyrienskies.core.api.ships.properties.ShipTransform;
import org.valkyrienskies.core.impl.game.bodies.VsBodyDataCommon;
import org.valkyrienskies.core.impl.game.ships.ShipDataCommon;

public class SableShipCommonData extends ShipDataCommon {
    public SableShipCommonData(long id, String slug, ChunkClaim chunkClaim, String chunkClaimDimension, BodyKinematics kinematics, AABBdc worldAABB, AABBic shipAABB, IShipActiveChunksSet activeChunksSet, VsBodyDataCommon body) {
        super(id, slug, chunkClaim, chunkClaimDimension, kinematics, worldAABB, shipAABB, activeChunksSet, body);
    }

    @Override
    public String getChunkClaimDimension() {
        return super.getChunkClaimDimension();
    }

    @Override
    public IShipActiveChunksSet getActiveChunksSet() {
        return null;
    }

    @Override
    public VsBodyDataCommon getBody() {
        return super.getBody();
    }

    @Override
    public ChunkClaim getChunkClaim() {
        return super.getChunkClaim();
    }

    @Override
    public BodyKinematics getKinematics() {
        return super.getKinematics();
    }

    @Override
    public void setKinematics(BodyKinematics newKinematic) {
        super.setKinematics(newKinematic);
    }

    @Override
    public AABBic getShipAABB() {
        return super.getShipAABB();
    }

    @Override
    public void setShipAABB(AABBic newShipAABB) {
        super.setShipAABB(newShipAABB);
    }

    @Override
    public String getSlug() {
        return super.getSlug();
    }

    @Override
    public void setSlug(String newSlug) {
        super.setSlug(newSlug);
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public void onSetBlock(int posX, int posY, int posZ, boolean newBlockIsAir, double oldBlockMass, double newBlockMass, boolean isRunningOnServer) {
        super.onSetBlock(posX, posY, posZ, newBlockIsAir, oldBlockMass, newBlockMass, isRunningOnServer);
    }

    @Override
    public void setFromTransform(BodyTransform transform) {
        super.setFromTransform(transform);
    }

    @Override
    public void unsafeSetKinematics(BodyKinematics kinematics) {
        super.unsafeSetKinematics(kinematics);
    }

    @NotNull
    @Override
    public Vector3dc getAngularVelocity() {
        return super.getAngularVelocity();
    }

    @NotNull
    @Override
    public Vector3dc getOmega() {
        return super.getOmega();
    }

    @NotNull
    @Override
    public ShipTransform getPrevTickShipTransform() {
        return super.getPrevTickShipTransform();
    }

    @NotNull
    @Override
    public IShipActiveChunksSet getShipActiveChunksSet() {
        return super.getShipActiveChunksSet();
    }

    @NotNull
    @Override
    public Matrix4dc getShipToWorld() {
        return super.getShipToWorld();
    }

    @NotNull
    @Override
    public ShipTransform getShipTransform() {
        return super.getShipTransform();
    }

    @Nullable
    @Override
    public AABBic getShipVoxelAABB() {
        return super.getShipVoxelAABB();
    }

    @NotNull
    @Override
    public ShipTransform getTransform() {
        return super.getTransform();
    }

    @NotNull
    @Override
    public Vector3dc getVelocity() {
        return super.getVelocity();
    }

    @NotNull
    @Override
    public Matrix4dc getWorldToShip() {
        return super.getWorldToShip();
    }
}
