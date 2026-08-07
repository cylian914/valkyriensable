package tess.vs.valkyriensable.physicBridge.VS.Constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.GenericConstraintHandle;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import java.util.Set;

public class GenericConstraint extends FreeConstraint implements GenericConstraintHandle {

    public GenericConstraint(@Nullable ActuallyShip A, Vector3d pos1, Quaterniond rot1, @Nullable ActuallyShip B, Vector3d pos2, Quaterniond rot2, Set<ConstraintJointAxis> lockedAxes) {
        super(A, pos1, B, pos2, new Quaterniond());
        pose1 = new VSJointPose(pose1.getPos(), rot1);
        pose2 = new VSJointPose(pose2.getPos(), rot2);
        lockedAxes.stream().map(a -> VSD6Joint.D6Axis.values()[a.ordinal()]).forEach(a -> motion.put(a, VSD6Joint.D6Motion.LOCKED));
    }

    @Override
    public void setFrame1(Vector3dc localPosition, Quaterniondc localOrientation) {
        pose1 = new VSJointPose(localPosition, localOrientation);
        invalidateJointCache();
    }

    @Override
    public void setFrame2(Vector3dc localPosition, Quaterniondc localOrientation) {
        pose2 = new VSJointPose(localPosition, localOrientation);
        invalidateJointCache();
    }

    @Override
    public void setLimit(ConstraintJointAxis axis, double min, double max) {
        VSD6Joint.D6Axis d6axis = VSD6Joint.D6Axis.values()[axis.ordinal()];
        linearLimits.put(d6axis, new VSD6Joint.LinearLimitPair((float) min,(float) max, null, null, null, null));
    }

    @Override
    public void lockAxes(ConstraintJointAxis... axes) {
        for (ConstraintJointAxis axis : axes) {
            motion.put(VSD6Joint.D6Axis.values()[axis.ordinal()], VSD6Joint.D6Motion.LOCKED);
        }
    }
}
