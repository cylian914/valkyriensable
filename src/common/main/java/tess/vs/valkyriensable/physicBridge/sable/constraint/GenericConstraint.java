package tess.vs.valkyriensable.physicBridge.sable.constraint;

import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.GenericConstraintHandle;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import tess.vs.valkyriensable.physicBridge.sable.VSJointManager;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import javax.annotation.Nullable;
import java.util.Set;

public class GenericConstraint extends FreeConstraint implements GenericConstraintHandle {

    public GenericConstraint(VSJointManager owner, @javax.annotation.Nullable Long AId, VSJointPose pos1, @Nullable Long Bid, VSJointPose pos2, Set<ConstraintJointAxis> lockedAxes) {
        super(owner, AId, pos1, Bid, pos2);
        lockedAxes.stream().map(a -> VSD6Joint.D6Axis.values()[a.ordinal()]).forEach(a -> motion.put(a, VSD6Joint.D6Motion.LOCKED));
    }

    //TODO handle this changing to something on/off Sable
    @Override
    public void setFrame1(Vector3dc localPosition, Quaterniondc localOrientation) {
        pos1 = new VSJointPose(localPosition, localOrientation);
        invalidateJointCache();
    }

    //TODO handle this changing to something on/off Sable
    @Override
    public void setFrame2(Vector3dc localPosition, Quaterniondc localOrientation) {
        pos2 = new VSJointPose(localPosition, localOrientation);
        invalidateJointCache();
    }

    @Override
    public void setLimit(ConstraintJointAxis axis, double min, double max) {
        VSD6Joint.D6Axis d6axis = VSD6Joint.D6Axis.values()[axis.ordinal()];
        linearLimits.put(d6axis, new VSD6Joint.LinearLimitPair((float) min,(float) max, null, null, null, null));
        invalidateJointCache();
    }

    @Override
    public void lockAxes(ConstraintJointAxis... axes) {
        for (ConstraintJointAxis axis : axes) {
            motion.put(VSD6Joint.D6Axis.values()[axis.ordinal()], VSD6Joint.D6Motion.LOCKED);
        }
        invalidateJointCache();
    }
}
