package tess.vs.valkyriensable.physicBridge.vs;

import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.world.level.Level;
import org.joml.*;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.physics_api.*;
import org.valkyrienskies.physics_api.dummy_impl.DummyPhysicsBodyReference;
import org.valkyrienskies.physics_api.joints.JointAndId;
import org.valkyrienskies.physics_api.simevents.ContactEvent;
import org.valkyrienskies.physics_api.simevents.FractureEventInfo;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SablePhysics implements PhysicsWorldReference {
    private final Map<Integer, DummyPhysicsBodyReference<?>> bodyMap = new HashMap<>();
    private int nextPhysicsBodyId;
    private boolean hasBeenDeleted;

    public SablePhysics() {

    }

    @Override
    public RayCastResult rayTrace(Vector3dc vector3dc, Vector3dc vector3dc1, double v, int... ints) {
        return null;
    }

    @Override
    public boolean clearRetainedFluid(int i, int[] ints) {
        return false;
    }

    @Override
    public void absorbFluid(int i, long l, long l1, Vector3ic vector3ic, int[] ints, int i1, int i2, double v, double[] doubles) {

    }

    @Override
    public void absorbSolidifyingFluid(int i, long l, long l1, Vector3ic vector3ic, int[] ints, double[] doubles) {

    }

    @Override
    public void absorbShallowFluid(int i, long l, long l1, Vector3ic vector3ic, int[] ints, double v, double[] doubles) {

    }

    @Override
    public void interceptFluidParcel(int i, double v, Vector3dc vector3dc, Vector3dc vector3dc1, double v1, Vector3dc vector3dc2, List<FluidParcelReceiver> list, Vector3dc vector3dc3, FluidParcelMomentum fluidParcelMomentum, double[] doubles) {

    }

    @Override
    public void interceptFluidParcel(int i, double v, Vector3dc vector3dc, Vector3dc vector3dc1, double v1, Vector3dc vector3dc2, List<FluidParcelReceiver> list, double[] doubles) {

    }

    @Override
    public FluidWorldCheckpoint captureFluidWorldCheckpoint() {
        return null;
    }

    @Override
    public PhysicsGeometryCheckpoint capturePhysicsGeometryCheckpoint(long l) {
        return null;
    }

    @Override
    public FluidWorldCheckpoint capturePhysicsTickCheckpoint() {
        return null;
    }

    @Override
    public void restorePhysicsTickCheckpoint(byte[] bytes, Map<Integer, Integer> map, Map<Integer, ? extends Map<Integer, Integer>> map1, Map<Integer, Integer> map2, Map<Integer, Integer> map3) {

    }

    @Override
    public void prepareRestoredPhysicsTick(Vector3dc vector3dc, double v) {

    }

    @Override
    public void restoreFluidWorldCheckpoint(byte[] bytes, Map<Integer, Integer> map, Map<Integer, ? extends Map<Integer, Integer>> map1, Map<Integer, Integer> map2) {

    }

    @Override
    public boolean pollFluidInputs() {
        return false;
    }

    @Override
    public boolean getSupportsFluidSourcePublications() {
        return false;
    }

    @Override
    public long getLastCapturedFluidInputSequence() {
        return 0;
    }

    @Override
    public long getCompletedFluidInputSequence() {
        return 0;
    }

    @Override
    public List<WorldIsland> preStep(Vector3dc vector3dc, double v) {
        return List.of();
    }

    @Override
    public void postStep() {

    }

    @Override
    public <T extends CollisionShapeReference> PhysicsBodyReference<T> createRigidBody(T t) {
        int id = this.nextPhysicsBodyId++;
        DummyPhysicsBodyReference<T> newBody = new DummyPhysicsBodyReference<>(id, this, PoseVel.Companion.getNULL_POSE_VEL(), new PhysicsBodyInertiaData((double)0.0F, (Matrix3dc)(new Matrix3d())), true, (double)1.0F, (double)1.0F, (double)1.0F, (double)1.0F, (Vector3dc)(new Vector3d()), (double)1.0F, true, 0, t, (Pose)null);
        bodyMap.put(id, newBody);
        return newBody;
    }

    @Override
    public boolean deleteRigidBody(int i) {
        DummyPhysicsBodyReference<?> var2;
        if ((var2 = this.bodyMap.remove(i)) != null) {
            var2.setHasBeenDeleted$physics_api(true);
            return true;
        }
        return false;
    }

    @Override
    public void deletePhysicsWorldResources() {
        bodyMap.forEach((ignored, b) -> b.setHasBeenDeleted$physics_api(true));
        bodyMap.clear();
        this.hasBeenDeleted = true;
    }

    @Override
    public boolean hasBeenDeleted() {
        return hasBeenDeleted;
    }

    @Override
    public boolean addConstraint(JointAndId jointAndId, boolean b) {
        return false;
    }

    @Override
    public boolean updateConstraint(JointAndId jointAndId) {
        return false;
    }

    @Override
    public boolean removeConstraint(int i) {
        return false;
    }

    @Override
    public List<JointAndId> getConstraints() {
        return List.of();
    }

    @Override
    public List<JointAndId> getConstraintsBrokenLastTick() {
        return List.of();
    }

    @Override
    public List<JointAndId> getConstraintsRemovedFromDeletedBodiesLastTick() {
        return List.of();
    }

    @Override
    public void disableCollisionBetweenBodies(int i, int i1) {

    }

    @Override
    public void enableCollisionBetweenBodies(int i, int i1) {

    }

    @Override
    public RayCastResultWithVelocity rayTraceWithVel(Vector3dc vector3dc, Vector3dc vector3dc1, double v, int... ints) {
        return null;
    }

    @Override
    public ShapeCastResult sweepBox(Vector3dc vector3dc, Quaterniondc quaterniondc, Vector3dc vector3dc1, Vector3dc vector3dc2, double v, int... ints) {
        return null;
    }

    @Override
    public ShapeCastResult sweepSphere(Vector3dc vector3dc, double v, Vector3dc vector3dc1, double v1, int... ints) {
        return null;
    }

    @Override
    public void setGroundBodyId(Integer integer) {

    }

    @Override
    public List<ContactEvent> getCollisionEvents() {
        return List.of();
    }

    @Override
    public List<FractureEventInfo> getFractureEvents() {
        return List.of();
    }
}
