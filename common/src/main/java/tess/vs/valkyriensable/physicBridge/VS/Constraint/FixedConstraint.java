package tess.vs.valkyriensable.physicBridge.VS.Constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintHandle;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.valkyrienskies.core.internal.joints.VSFixedJoint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointMaxForceTorque;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import javax.annotation.Nullable;

public class FixedConstraint extends VSConstraint<VSFixedJoint> implements FixedConstraintHandle {

    private Long AShipID;
    private VSJointPose pos1;
    private Long BShipID;
    private VSJointPose pos2;
    private VSJointMaxForceTorque maxForceTorque;
    private double compliance;

    public FixedConstraint(@Nullable ActuallyShip A, Vector3d pos1, @Nullable ActuallyShip B, Vector3d pos2, Quaterniond originalOrientation) {
        super(VSGameUtilsKt.getDimensionId(((A==null)?B:A).getLevel()));

        AShipID = (A == null)?null:A.getShip().getId();
        this.pos1 = new VSJointPose(pos1, (A==null)?new Quaterniond(originalOrientation):A.getShip().getTransform().getRotation().div(originalOrientation, new Quaterniond()));
        BShipID = (B == null)?null:B.getShip().getId();
        this.pos2 = new VSJointPose(pos2, (B==null)?new Quaterniond(originalOrientation):B.getShip().getTransform().getRotation().div(originalOrientation, new Quaterniond()));
        maxForceTorque = null;
        compliance = VSJoint.DEFAULT_COMPLIANCE;
        add();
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
