package tess.vs.valkyriensable.physicBridge.VS;

import dev.ryanhcode.sable.api.physics.PhysicsPipelineBody;
import dev.ryanhcode.sable.api.physics.constraint.*;
import dev.ryanhcode.sable.api.physics.object.box.BoxHandle;
import dev.ryanhcode.sable.api.physics.object.box.BoxPhysicsObject;
import dev.ryanhcode.sable.api.physics.object.rope.RopeHandle;
import dev.ryanhcode.sable.api.physics.object.rope.RopePhysicsObject;
import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.config.PhysicsConfigData;
import dev.ryanhcode.sable.platform.SableEventPlatform;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.valkyrienskies.core.api.ships.properties.ShipIdKt;
import org.valkyrienskies.core.internal.joints.VSSpringJoint;
import org.valkyrienskies.core.internal.ships.VsiPhysShip;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.physics_api.joints.SpringJoint;
import tess.vs.valkyriensable.physicBridge.VS.Constraint.*;
import tess.vs.valkyriensable.wrapped.CombinedPhysicPipeline;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class VsPhyBridge implements CombinedPhysicPipeline {
    public static VsPhyBridge INSTANCE = new VsPhyBridge();

    public static Queue<VSConstraint<?>> constraints = new ConcurrentLinkedQueue<>();
    public static Queue<VSConstraint<?>> toRemove = new ConcurrentLinkedQueue<>();
    //public static Queue<Long> toDisableDrag = new ConcurrentLinkedQueue<>();

    static {
        SableEventPlatform.INSTANCE.onPostPhysicsTick((e, time) -> {
            constraints.stream().filter(VSConstraint::isDirty).forEach(VSConstraint::updateJoint);
        });

        SableEventPlatform.INSTANCE.onPostPhysicsTick((e, time) -> {
            toRemove.stream().forEach((j) -> {j.remove();j.updateJoint();});
            toRemove.clear();
        });

        /*ValkyrienSkiesMod.getVsCore().getPhysTickEvent().on((plevel, b) -> {
            if (!plevel.getWorld().getDimension().equals("minecraft:dimension:minecraft:overworld") || toDisableDrag.peek() == null)
                return;
            ((VsiPhysShip)plevel.getWorld().getShipById(toDisableDrag.poll())).getDragController().disableDrag();
        });*/
    }

    @Override
    public void init(Vector3dc gravity, double universalDrag) {
        toRemove.clear();
    }

    @Override
    public void dispose() {
        toRemove.addAll(constraints);
        constraints.clear();
    }

    @Override
    public void prePhysicsTicks() {

    }

    @Override
    public void physicsTick(double timeStep) {

    }

    @Override
    public void postPhysicsTicks() {

    }

    @Override
    public void tick() {

    }

    @Override
    public void add(ServerSubLevel subLevel, Pose3dc pose) {

    }

    @Override
    public void remove(ServerSubLevel subLevel) {

    }

    @Override
    public void add(KinematicContraption contraption) {

    }

    @Override
    public void remove(KinematicContraption contraption) {

    }

    @Override
    public Pose3d readPose(ServerSubLevel subLevel, Pose3d dest) {
        return dest.set(subLevel.logicalPose());
    }

    @Override
    public RopeHandle addRope(RopePhysicsObject rope) {
        return null;
    }

    @Override
    public BoxHandle addBox(BoxPhysicsObject boxPhysicsObject) {
        return null;
    }

    @Override
    public void handleChunkSectionAddition(LevelChunkSection chunk, int x, int y, int z, boolean uploadDataIfGlobal) {

    }

    @Override
    public void handleChunkSectionRemoval(int x, int y, int z) {

    }

    @Override
    public void handleBlockChange(SectionPos sectionPos, LevelChunkSection chunk, int x, int y, int z, BlockState oldState, BlockState newState) {

    }

    @Override
    public void onStatsChanged(@NotNull ServerSubLevel serverSubLevel) {

    }

    @Override
    public void teleport(PhysicsPipelineBody body, Vector3dc position, Quaterniondc orientation) {

    }

    @Override
    public void applyImpulse(PhysicsPipelineBody body, Vector3dc position, Vector3dc force) {
        if (!(body instanceof VSServerSubLevel vss))
            return;
        //toDisableDrag.add(vss.getShip().getId());
        Vector3dc centerOfMass = vss.getShip().getKinematics().getPositionInModel();


        vss.getGTPA().applyModelForce(vss.getShip().getId(), vss.sableToVSForces(force, new Vector3d()),
               // vss.getShip().getTransform().getWorldToShip().transformPosition(position, new Vector3d()));
                position);
    }

    @Override
    public void applyLinearAndAngularImpulse(PhysicsPipelineBody body, Vector3dc force, Vector3dc torque, boolean wakeUp) {
        if (!(body instanceof VSServerSubLevel vss))
            return;
        vss.getGTPA().applyModelForce(vss.getShip().getId(), vss.sableToVSForces(force, new Vector3d()), null);
        vss.getGTPA().applyWorldTorque(vss.getShip().getId(), force);
    }

    @Override
    public void addLinearAndAngularVelocity(PhysicsPipelineBody body, Vector3dc linearVelocity, Vector3dc angularVelocity) {

    }

    @Override
    public void resetVelocity(PhysicsPipelineBody body) {
        CombinedPhysicPipeline.super.resetVelocity(body);
    }

    @Override
    public Vector3d getLinearVelocity(PhysicsPipelineBody body, Vector3d dest) {
        return CombinedPhysicPipeline.super.getLinearVelocity(body, dest);
    }

    @Override
    public Vector3d getAngularVelocity(PhysicsPipelineBody body, Vector3d dest) {
        return CombinedPhysicPipeline.super.getAngularVelocity(body, dest);
    }

    @Override
    public void wakeUp(PhysicsPipelineBody body) {

    }

    @Override
    public <T extends PhysicsConstraintHandle> T addConstraint(@Nullable PhysicsPipelineBody sublevelA, @Nullable PhysicsPipelineBody sublevelB, PhysicsConstraintConfiguration<T> configuration) {
        if (sublevelA == null && sublevelB == null)
            throw new RuntimeException("Missing \"sublevel\"");

        return switch (configuration) {
            case FixedConstraintConfiguration fcc -> (T)new FixedConstraint((ActuallyShip) sublevelA, (Vector3d)fcc.pos1(), (ActuallyShip) sublevelB, (Vector3d)fcc.pos2(), (Quaterniond)fcc.orientation());
            case FreeConstraintConfiguration fcc -> (T)new FreeConstraint((ActuallyShip) sublevelA, (Vector3d)fcc.pos1(), (ActuallyShip) sublevelB, (Vector3d)fcc.pos2(), (Quaterniond)fcc.orientation());
            case GenericConstraintConfiguration gcc -> (T)new GenericConstraint((ActuallyShip) sublevelA, (Vector3d)gcc.pos1(), (Quaterniond)gcc.orientation1(), (ActuallyShip) sublevelB, (Vector3d)gcc.pos2(), (Quaterniond)gcc.pos2(), gcc.lockedAxes());
            case RotaryConstraintConfiguration rcc -> (T)new RotaryConstraint((ActuallyShip)sublevelA,(Vector3d)rcc.pos1(), (Vector3d)rcc.normal1(), (ActuallyShip) sublevelB,(Vector3d) rcc.pos2(), (Vector3d)rcc.normal2());
        };
    }

    @Override
    public void updateConfigFrom(PhysicsConfigData data) {

    }

    @Override
    public int getNextRuntimeID() {
        return -1;
    }
}
