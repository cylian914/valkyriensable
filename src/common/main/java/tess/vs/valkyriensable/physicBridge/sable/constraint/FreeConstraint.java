package tess.vs.valkyriensable.physicBridge.sable.constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintHandle;
import org.joml.*;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.internal.joints.*;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import tess.vs.valkyriensable.physicBridge.sable.SableApiToVSApiPipeline;
import tess.vs.valkyriensable.physicBridge.sable.VSJointManager;

import javax.annotation.Nullable;
import java.util.EnumMap;

public class FreeConstraint extends VSConstraint<VSD6Joint> implements FreeConstraintHandle {
    protected EnumMap<VSD6Joint.D6Axis, VSD6Joint.D6Motion> motion;
    protected VSD6Joint.LinearLimit distanceLimit;
    protected EnumMap<VSD6Joint.D6Axis, VSD6Joint.LinearLimitPair> linearLimits;
    protected VSD6Joint.AngularLimitPair twistLimit;
    protected VSD6Joint.LimitCone swingLimit;
    protected VSD6Joint.LimitPyramid pyramidSwingLimit;
    protected EnumMap<VSD6Joint.D6Drive, VSD6Joint.D6JointDrive> drives;
    protected VSD6Joint.DrivePosition drivePosition;
    protected VSD6Joint.DriveVelocity driveVelocity;

    public FreeConstraint(VSJointManager owner, @Nullable Long AId, VSJointPose pos1, @Nullable Long Bid, VSJointPose pos2) {
        super(owner, AId, pos1, Bid, pos2);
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
    }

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

    @Override
    public void getJointImpulses(Vector3d linearImpulseDest, Vector3d angularImpulseDest) {

    }

    @Override
    public void setMotor(ConstraintJointAxis axis, double target, double stiffness, double damping, boolean hasMaxForce, double maxForce) {
        VSD6Joint.D6Drive driveAxis = VSD6Joint.D6Drive.values()[axis.ordinal()];
        if (driveAxis == VSD6Joint.D6Drive.TWIST || driveAxis == VSD6Joint.D6Drive.SLERP)
            driveAxis = VSD6Joint.D6Drive.SWING;
        else if (driveAxis == VSD6Joint.D6Drive.SWING)
            driveAxis = VSD6Joint.D6Drive.TWIST;
        drives.put(driveAxis, new VSD6Joint.D6JointDrive((float) stiffness, (float) damping, (float) (hasMaxForce? SableApiToVSApiPipeline.sableToVSForces(getShipB(), maxForce):Float.MAX_VALUE), true));


        Vector3d pos;
        Quaterniond rot = new Quaterniond();
        if (drivePosition != null) {
            pos = new Vector3d(drivePosition.getPose().getPos());
            rot.set(drivePosition.getPose().getRot());
        } else {
            if (this.AShipID == null) {
                pos =  new Vector3d(pos1.getPos());
                //rot.set(pose1.getRot());
            } else {
                Ship ship;
                if ((ship = getShipA()) != null) {
                    pos = ship.getTransform().getToWorld().transformPosition(new Vector3d(pos1.getPos()));
                } else {
                    ship = getShipB();
                    pos = ship.getTransform().getToWorld().transformPosition(new Vector3d(pos1.getPos()));
                }
                //rot.set(ship.getTransform().getRotation());
            }
        }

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
        invalidateJointCache();
    }

    @Override
    public boolean isValid() {
        return true;
    }
}
