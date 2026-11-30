package tess.vs.valkyriensable.physicBridge.sable.constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.RotaryConstraintHandle;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import tess.vs.valkyriensable.physicBridge.sable.SableApiToVSApiPipeline;
import tess.vs.valkyriensable.physicBridge.sable.VSJointManager;

import javax.annotation.Nullable;

public class RotaryConstraint extends FreeConstraint implements RotaryConstraintHandle {
    public RotaryConstraint(VSJointManager owner, @Nullable Long AId, VSJointPose pos1, @Nullable Long Bid, VSJointPose pos2) {
        super(owner, AId, pos1, Bid, pos2);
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
        maxForce = SableApiToVSApiPipeline.sableToVSForces(getShipB(), maxForce);
        drives.put(VSD6Joint.D6Drive.SLERP, new VSD6Joint.D6JointDrive((float) stiffness, (float) damping, (float) (hasMaxForce?maxForce:Float.MAX_VALUE), true));

        Vector3d pos;
        if (drivePosition != null) {
            pos = new Vector3d(drivePosition.getPose().getPos());
        } else {
            if (this.AShipID == null) {
                pos =  new Vector3d(pos1.getPos());
            } else {
                Ship ship;
                if ((ship = getShipA()) != null) {
                    pos = ship.getTransform().getToWorld().transformPosition(new Vector3d(pos1.getPos()));
                } else {
                    ship = getShipB();
                    pos = ship.getTransform().getToWorld().transformPosition(new Vector3d(pos1.getPos()));
                }
            }
        }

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
                AShipID,
                pos1,
                BShipID,
                pos2,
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
