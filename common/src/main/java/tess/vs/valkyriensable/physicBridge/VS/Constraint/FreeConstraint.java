package tess.vs.valkyriensable.physicBridge.VS.Constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintHandle;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.valkyrienskies.core.internal.joints.*;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

import javax.annotation.Nullable;
import java.util.EnumMap;

public class FreeConstraint extends VSConstraint<VSD6Joint> implements FreeConstraintHandle {
    ActuallyShip A;
    ActuallyShip B;

    protected Long Aid;
    protected Long Bid;
    protected VSJointPose pose1;
    protected VSJointPose pose2;
    protected VSJointMaxForceTorque maxForceTorque;
    protected double compliance;
    protected EnumMap<VSD6Joint.D6Axis, VSD6Joint.D6Motion> motion;
    protected VSD6Joint.LinearLimit distanceLimit;
    protected EnumMap<VSD6Joint.D6Axis, VSD6Joint.LinearLimitPair> linearLimits;
    protected VSD6Joint.AngularLimitPair twistLimit;
    protected VSD6Joint.LimitCone swingLimit;
    protected VSD6Joint.LimitPyramid pyramidSwingLimit;
    protected EnumMap<VSD6Joint.D6Drive, VSD6Joint.D6JointDrive> drives;
    protected VSD6Joint.DrivePosition drivePosition;
    protected VSD6Joint.DriveVelocity driveVelocity;

    public FreeConstraint(@Nullable ActuallyShip A, Vector3d pos1, @Nullable ActuallyShip B, Vector3d pos2, Quaterniond originalOrientation) {
        super(VSGameUtilsKt.getDimensionId(((A==null)?B:A).getLevel()));

        this.A = A;
        this.B = B;

        Aid = (A==null)?null:A.getShip().getId();
        Bid = (B==null)?null:B.getShip().getId();
        pose1 = new VSJointPose(pos1, (A==null)?new Quaterniond(originalOrientation):A.getShip().getTransform().getRotation().div(originalOrientation, new Quaterniond()));
        pose2 = new VSJointPose(pos2, (B==null)?new Quaterniond(originalOrientation):B.getShip().getTransform().getRotation().div(originalOrientation, new Quaterniond()));
        maxForceTorque = null;
        compliance = VSJoint.DEFAULT_COMPLIANCE;
        motion = new EnumMap<>(VSD6Joint.D6Axis.class);
        distanceLimit = null;
        linearLimits = new EnumMap<>(VSD6Joint.D6Axis.class);
        twistLimit = null;
        swingLimit = null;
        pyramidSwingLimit = null;
        drives = new EnumMap<>(VSD6Joint.D6Drive.class);
        drivePosition = null;
        driveVelocity = null;
        for (VSD6Joint.D6Axis axis : VSD6Joint.D6Axis.values()) {
            linearLimits.put(axis, new VSD6Joint.LinearLimitPair(Float.MIN_VALUE, Float.MAX_VALUE, null, null, null, null));
        }
        for (VSD6Joint.D6Axis axis : VSD6Joint.D6Axis.values()) {
            motion.put(axis, VSD6Joint.D6Motion.FREE);
        }
        add();
    }

    public VSD6Joint createJoint() {
        return new VSD6Joint(
                Aid,
                pose1,
                Bid,
                pose2,
                maxForceTorque,
                compliance,
                motion,
                distanceLimit,
                linearLimits,
                twistLimit,
                swingLimit,
                pyramidSwingLimit,
                drives,
                drivePosition,
                driveVelocity
        );
    }

    @Override
    public void getJointImpulses(Vector3d linearImpulseDest, Vector3d angularImpulseDest) {

    }

    @Override
    public void setMotor(ConstraintJointAxis axis, double target, double stiffness, double damping, boolean hasMaxForce, double maxForce) {
        invalidateJointCache();
        VSD6Joint.D6Drive driveAxis = VSD6Joint.D6Drive.values()[axis.ordinal()];
        maxForce = ((VSServerSubLevel) B).sableToVSForces(maxForce);
        drives.put(driveAxis, new VSD6Joint.D6JointDrive((float) stiffness, (float) damping, (float) (hasMaxForce?maxForce:Float.MAX_VALUE), true));

        Vector3d pos = (drivePosition == null)?B.getShip().getTransform().getShipToWorld().transformPosition(new Vector3d((Aid==null)?pose2.getPos():pose1.getPos())):new Vector3d(drivePosition.getPose().getPos());
        Quaterniond rot = new Quaterniond((drivePosition == null)?((Aid==null)?pose2:pose1).getRot():drivePosition.getPose().getRot());

        switch (axis) {
            case LINEAR_X -> pos.set(target, pos.y(), pos.z());
            case LINEAR_Y -> pos.set(pos.x(), target, pos.z());
            case LINEAR_Z -> pos.set(pos.x(), pos.y(), target);
            case ANGULAR_X -> rot.rotateX(target);
            case ANGULAR_Y -> rot.rotateY(target);
            case ANGULAR_Z -> rot.rotateZ(target);
        }
        drivePosition = new VSD6Joint.DrivePosition(new VSJointPose(pos, rot), true);
        driveVelocity = new VSD6Joint.DriveVelocity(new Vector3f(0, 0, 0), new Vector3f(0, 0, 0), true);
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
