package tess.vs.valkyriensable.physicBridge.sable;

import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.PhysicsPipelineBody;
import dev.ryanhcode.sable.api.physics.constraint.*;
import dev.ryanhcode.sable.api.physics.object.box.BoxHandle;
import dev.ryanhcode.sable.api.physics.object.box.BoxPhysicsObject;
import dev.ryanhcode.sable.api.physics.object.rope.RopeHandle;
import dev.ryanhcode.sable.api.physics.object.rope.RopePhysicsObject;
import dev.ryanhcode.sable.api.sublevel.KinematicContraption;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.config.PhysicsConfigData;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import tess.vs.valkyriensable.physicBridge.sable.constraint.*;
import tess.vs.valkyriensable.physicBridge.vs.constraint.SableJointPose;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.Wrapped;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

public class SableApiToVSApiPipeline implements PhysicsPipeline {
    public ServerLevel level;
    public PhysicsPipeline normalPipeline;
    public VSJointManager jointManager;

    public SableApiToVSApiPipeline(ServerLevel level, PhysicsPipeline normalPipeline) {
        this.level = level;
        this.normalPipeline = normalPipeline;
        this.jointManager = new VSJointManager(level);
    }

    public void tickPipeline() {
        jointManager.updateJoints();
    }

    @Override
    public void init(Vector3dc gravity, double universalDrag) {

    }

    @Override
    public void dispose() {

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
        if (!(body instanceof VSServerSubLevel vss) || body.isRemoved())
            return;
        ValkyrienSkiesMod.getVsCore().teleportShip(ValkyrienSkies.getShipWorld(vss.getLevel().getServer()),
                vss.getShip(),
                ValkyrienSkiesMod.getVsCore().newShipTeleportData(
                        position, orientation.normalize(new Quaterniond()),
                        new Vector3d(), new Vector3d(), null,
                        null, null
                ));
    }

    @Override
    public void applyImpulse(PhysicsPipelineBody body, Vector3dc position, Vector3dc force) {
        if (!(body instanceof VSServerSubLevel vss) || body.isRemoved())
            return;
        Vector3dc centerOfMass = vss.getShip().getKinematics().getPositionInModel();

        vss.getGTPA().applyBodyForce(vss.getShip().getId(), vss.sableToVSForces(force, new Vector3d()),
                position.sub(centerOfMass, new Vector3d()));
    }

    @Override
    public void applyLinearAndAngularImpulse(PhysicsPipelineBody body, Vector3dc force, Vector3dc torque, boolean wakeUp) {
        if (!(body instanceof VSServerSubLevel vss) || body.isRemoved())
            return;
        vss.getGTPA().applyBodyForce(vss.getShip().getId(), vss.sableToVSForces(force, new Vector3d()), new Vector3d());
        vss.getGTPA().applyBodyTorque(vss.getShip().getId(), vss.sableToVSForces(torque, new Vector3d()));
    }

    @Override
    public void addLinearAndAngularVelocity(PhysicsPipelineBody body, Vector3dc linearVelocity, Vector3dc angularVelocity) {
        if (!(body instanceof VSServerSubLevel vss) || body.isRemoved())
            return;
        double mass = vss.getMassTracker().getMass();
        this.applyLinearAndAngularImpulse(body, linearVelocity.mul(mass, new Vector3d()), angularVelocity.mul(mass, new Vector3d()), true);
    }

    @Override
    public void resetVelocity(PhysicsPipelineBody body) {
            PhysicsPipeline.super.resetVelocity(body);
    }

    @Override
    public Vector3d getLinearVelocity(PhysicsPipelineBody body, Vector3d dest) {
        if (!(body instanceof VSServerSubLevel vss) || body.isRemoved())
            return PhysicsPipeline.super.getLinearVelocity(body, dest);
        return vss.getShip().getVelocity().get(dest);
    }

    @Override
    public Vector3d getAngularVelocity(PhysicsPipelineBody body, Vector3d dest) {
        if (!(body instanceof VSServerSubLevel vss) || body.isRemoved())
            return PhysicsPipeline.super.getAngularVelocity(body, dest);
        return vss.getShip().getAngularVelocity().get(dest);
    }

    @Override
    public void wakeUp(PhysicsPipelineBody body) {
        //VS automatically wakeup ship when needed so this is useless
    }

    @Override
    public <T extends PhysicsConstraintHandle> T addConstraint(@Nullable PhysicsPipelineBody sublevelA, PhysicsPipelineBody sublevelB, PhysicsConstraintConfiguration<T> configuration) {
        if (sublevelA == sublevelB)
            throw new RuntimeException("can't apply joint on the same ship");

        VSConstraint<?> constraint = switch (configuration) {
            case FixedConstraintConfiguration fcc -> new FixedConstraint(this.jointManager, getId(sublevelA), getPose(sublevelA, fcc.pos1(), fcc.orientation()), getId(sublevelB), getPose(sublevelB, fcc.pos2(), new Quaterniond()));
            case FreeConstraintConfiguration fcc -> new FreeConstraint(this.jointManager, getId(sublevelA), getPose(sublevelA, fcc.pos1(), fcc.orientation()), getId(sublevelB), getPose(sublevelB, fcc.pos2(), new Quaterniond()));
            case GenericConstraintConfiguration gcc -> new GenericConstraint(this.jointManager, getId(sublevelA), getPose(sublevelA, gcc.pos1(), gcc.orientation1()), getId(sublevelB), getPose(sublevelB, gcc.pos2(), gcc.orientation2()), gcc.lockedAxes());
            case RotaryConstraintConfiguration rcc -> new RotaryConstraint(this.jointManager, getId(sublevelA), getPose(sublevelA, rcc.pos1(), rcc.normal1()), getId(sublevelB), getPose(sublevelB, rcc.pos2(), rcc.normal2()));
            default -> null; //TODO throw in dev env
        };
        if (constraint == null)
            return null;
        constraint.enable();
        return (T) constraint;
    }

    private static Long getId(PhysicsPipelineBody body) {
        return body == null?null:(body instanceof ActuallyShip a)?a.getShipId():null;
    }

    private static VSJointPose getPose(PhysicsPipelineBody body, Vector3dc pos, Quaterniondc orientation) {
        return new VSJointPose(pos, orientation);
    }

    private static Quaterniond getGlobalRotFromRelative(PhysicsPipelineBody sb, Quaterniondc orientation) {
        return getGlobalRotFromRelative(sb, orientation, new Quaterniond());
    }

    private static Quaterniond getGlobalRotFromRelative(PhysicsPipelineBody body, Quaterniondc orientation, Quaterniond result) {
        Quaterniondc sbRot = !(body instanceof SubLevel sb)?JOMLConversion.QUAT_IDENTITY:sb.logicalPose().orientation();
        return orientation.div(sbRot, result);
    }

    private static Vector3d positiveXAxis = new Vector3d(1, 0, 0);
    private static VSJointPose getPose(PhysicsPipelineBody body, Vector3dc pos, Vector3dc dir) {
        return getPose(body, pos, new Quaterniond().rotateTo(positiveXAxis, dir));
    }

    @Override
    public void updateConfigFrom(PhysicsConfigData data) {

    }

    @Override
    public int getNextRuntimeID() {
        return -1;
    }


    public static double sableToVSForces(SubLevel sb, double sableForce) {
        if (sb instanceof VSServerSubLevel ssb) return
                ssb.sableToVSForces(sableForce);
        return sableForce;
    }

    public static double sableToVSForces(ServerShip sb, double sableForce) {
        if (sb != null)
            return sableToVSForces(ValkyrienSkiesMod.getCurrentServer().getWrappedSublevel(sb), sableForce);
        return sableForce;
    }

    public static Vector3d sableToVSForces(SubLevel sb, Vector3d sableForce) {
        if (sb instanceof VSServerSubLevel ssb) {
            return ssb.sableToVSForces(sableForce);
        }
        return sableForce;
    }

    public static Vector3d sableToVSForces(ServerShip sb, Vector3d sableForce) {
        if (sb != null) {
            return sableToVSForces(ValkyrienSkiesMod.getCurrentServer().getWrappedSublevel(sb), sableForce);
        }
        return sableForce;
    }

    public static Vector3d sableToVSForces(SubLevel sb, Vector3dc sableForce, Vector3d dest) {
        if (sb instanceof VSServerSubLevel ssb) {
            return ssb.sableToVSForces(sableForce, dest);
        }
        return dest.set(sableForce);
    }

    public static Vector3d sableToVSForces(ServerShip sb, Vector3dc sableForce, Vector3d dest) {
        if (sb != null) {
            return sableToVSForces(ValkyrienSkiesMod.getCurrentServer().getWrappedSublevel(sb), sableForce, dest);
        }
        return dest.set(sableForce);
    }
}
