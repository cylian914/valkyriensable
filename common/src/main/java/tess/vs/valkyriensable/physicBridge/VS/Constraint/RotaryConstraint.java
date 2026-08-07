package tess.vs.valkyriensable.physicBridge.VS.Constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.RotaryConstraintHandle;
import net.minecraft.core.Direction;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJointMaxForceTorque;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.core.internal.joints.VSRevoluteJoint;
import org.valkyrienskies.core.util.VectorConversionsKt;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.util.VectorConversionsMCKt;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

public class RotaryConstraint extends FreeConstraint implements RotaryConstraintHandle {
    private static Vector3d positiveXAxis = new Vector3d(1, 0, 0);

    public RotaryConstraint(ActuallyShip A, Vector3d pos1, Vector3d dir1, ActuallyShip B, Vector3d pos2, Vector3d dir2) {
        super(A, pos1, B, pos2, new Quaterniond());
        this.pose1 = new VSJointPose(pos1, new Quaterniond().rotateTo(positiveXAxis, dir1));
        this.pose2 = new VSJointPose(pos2, new Quaterniond().rotateTo(positiveXAxis, dir2));
        for (VSD6Joint.D6Axis axis : VSD6Joint.D6Axis.values()) {
            motion.put(axis, VSD6Joint.D6Motion.LOCKED);
        }
        motion.put(VSD6Joint.D6Axis.TWIST, VSD6Joint.D6Motion.LIMITED);

    }

    @Override
    public void getJointImpulses(Vector3d linearImpulseDest, Vector3d angularImpulseDest) {

    }

    @Override
    public void setMotor(ConstraintJointAxis axis, double target, double stiffness, double damping, boolean hasMaxForce, double maxForce) {
        if (axis != DEFAULT_AXIS)
            return;

        if (stiffness != 0) {
            motion.put(VSD6Joint.D6Axis.TWIST, VSD6Joint.D6Motion.LIMITED);
        }
        else {
            motion.put(VSD6Joint.D6Axis.TWIST, VSD6Joint.D6Motion.FREE);
        }

        invalidateJointCache();
        maxForce = ((VSServerSubLevel) B).sableToVSForces(maxForce);
        drives.put(VSD6Joint.D6Drive.SLERP, new VSD6Joint.D6JointDrive((float) stiffness, (float) damping, (float) (hasMaxForce?maxForce:Float.MAX_VALUE), true));

        Vector3d pos = (drivePosition == null)?B.getShip().getTransform().getShipToWorld().transformPosition(new Vector3d((Aid==null)?pose2.getPos():pose1.getPos())):new Vector3d(drivePosition.getPose().getPos());

        drivePosition = new VSD6Joint.DrivePosition(new VSJointPose(pos, new Quaterniond().rotateX(target)), true);
        driveVelocity = new VSD6Joint.DriveVelocity(new Vector3f(0, 0, 0), new Vector3f(0, 0, 0), true);
    }

    @Override
    public boolean isValid() {
        return true;
    }

    @Override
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
}
