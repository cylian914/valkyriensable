package tess.vs.valkyriensable.physicBridge.sable.constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintHandle;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.valkyrienskies.core.internal.joints.VSFixedJoint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointMaxForceTorque;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.physicBridge.sable.VSJointManager;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import javax.annotation.Nullable;

public class FixedConstraint extends VSConstraint<VSFixedJoint> implements FixedConstraintHandle {

    public FixedConstraint(VSJointManager owner, @Nullable Long AId, VSJointPose pos1, @Nullable Long Bid, VSJointPose pos2) {
        super(owner, AId, pos1, Bid, pos2);
    }

    @Override
    public VSFixedJoint createJoint() {
        return new VSFixedJoint(
                AShipID,
                pos1,
                BShipID,
                pos2,
                maxForceTorque,
                compliance
        );
    }

    @Override
    public void getJointImpulses(Vector3d linearImpulseDest, Vector3d angularImpulseDest) {

    }

    @Override
    public void setMotor(ConstraintJointAxis axis, double target, double stiffness, double damping, boolean hasMaxForce, double maxForce) {

    }

    @Override
    public boolean isValid() {
        return true;
    }
}
