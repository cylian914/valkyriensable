package tess.vs.valkyriensable.physicBridge.sable.constraint;

import org.valkyrienskies.core.api.event.EventConsumer;
import org.valkyrienskies.core.api.event.RegisteredListener;
import org.valkyrienskies.core.api.events.PhysTickEvent;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointMaxForceTorque;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.core.internal.world.VsiPhysLevel;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import tess.vs.valkyriensable.physicBridge.sable.SableApiToVSApiPipeline;
import tess.vs.valkyriensable.physicBridge.sable.VSJointManager;

import javax.annotation.Nullable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public abstract class VSConstraint<VS extends VSJoint> implements EventConsumer<PhysTickEvent> {
    protected volatile Integer jointId;
    protected Queue<JointContainer> jointUpdate = new ConcurrentLinkedQueue<>();
    protected VSJointManager owner;

    protected boolean isEnable = false;
    protected boolean collisionEnableDirty = false;
    protected boolean collisionEnable = true;
    protected boolean dirty = true;

    public Long AShipID;
    public VSJointPose pos1;
    public Long BShipID;
    public VSJointPose pos2;
    public VSJointMaxForceTorque maxForceTorque;
    public double compliance;

    public VSConstraint(VSJointManager owner, Long AShipID, VSJointPose pos1, Long BShipID, VSJointPose pos2) {
        this(owner, AShipID, pos1, BShipID, pos2, null, VSJoint.DEFAULT_COMPLIANCE);
    }

    public VSConstraint(VSJointManager owner, Long AShipID, VSJointPose pos1, Long BShipID, VSJointPose pos2, VSJointMaxForceTorque maxForceTorque) {
        this(owner, AShipID, pos1, BShipID, pos2, maxForceTorque, VSJoint.DEFAULT_COMPLIANCE);
    }

    public VSConstraint(VSJointManager owner, Long AShipID, VSJointPose pos1, Long BShipID, VSJointPose pos2, VSJointMaxForceTorque maxForceTorque, double compliance) {
        this.owner = owner;
        this.AShipID = AShipID;
        this.pos1 = pos1;
        this.BShipID = BShipID;
        this.pos2 = pos2;
        this.maxForceTorque = maxForceTorque;
        this.compliance = compliance;
    }

    public Integer getJointId() {
        return jointId;
    }

    public VSJointManager getOwner() {
        return owner;
    }

    protected @Nullable ServerShip getShipA() {
        return (ServerShip) ValkyrienSkies.getShipById(owner.level, this.AShipID);
    }

    protected @Nullable ServerShip getShipB() {
        return (ServerShip) ValkyrienSkies.getShipById(owner.level, this.BShipID);
    }

    public boolean isDirty() {
        return dirty;
    }

    public void setDirty() {
        this.dirty = true;
    }

    public void enable() {
        if (isEnable)
            return;
        isEnable = true;
        owner.add(this);
    }

    public VS cache;
    public VS getJoint() {
        if (cache != null)
            return cache;
        return (cache = createJoint());
    }

    public abstract VS createJoint();

    public void invalidateJointCache() {
        owner.updateEntry(getJoint(), this);
        cache = null;
        setDirty();
    }

    public void remove() {
        if (!isEnable)
            return;
        isEnable = false;
        setDirty();
    }

    public void setContactsEnabled(boolean enabled) {
        if (collisionEnable != enabled) {
            collisionEnable = enabled;
            collisionEnableDirty = true;
        }
    }

    public VS uploadIfDirty() {
        if (!dirty)
            return getJoint();
        this.uploadJoint();
        if (!isEnable)
            return null;
        return getJoint();
    }

    public void uploadJoint() {
        dirty = false;
        Boolean collisionEnable = null;
        if (collisionEnableDirty) {
            collisionEnableDirty = false;
            collisionEnable = this.collisionEnable;
        }
        jointUpdate.add(new JointContainer(getJoint(), isEnable, collisionEnable));
        ValkyrienSkiesMod.getVsCore().getPhysTickEvent().on(this);
    }

    @Override
    public void accept(PhysTickEvent physTickEvent, RegisteredListener handler) {
        if (!physTickEvent.getWorld().getDimension().equals(ValkyrienSkies.getDimensionId(owner.level)))
            return;

        JointContainer joint;
        if ((joint = jointUpdate.poll()) != null) {
            VsiPhysLevel phyLevel = ((VsiPhysLevel)physTickEvent.getWorld());

            if (!joint.enable) {
                onVSRemove(joint, phyLevel);
            } else {
                onVSUpdate(joint, phyLevel, physTickEvent);
            }
        } else {
            handler.unregister();
        }
    }

    protected void onVSRemove(JointContainer jointContainer, VsiPhysLevel phyLevel) {
        if (jointId != null) {
            if (!(jointContainer.joint.getShipId1() == null && jointContainer.joint.getShipId0() == null))
                phyLevel.removeJoint(jointId);
            jointId = null;
        }
    }

    protected void onVSUpdate(JointContainer jointContainer, VsiPhysLevel phyLevel, PhysTickEvent physTickEvent) {
        if (jointId == null) {
            jointId = phyLevel.addJoint(jointContainer.joint);
        }
        else {
            if (jointContainer.enableCollision != null && jointContainer.joint.getShipId0() != null && jointContainer.joint.getShipId1() != null) {
                if (jointContainer.enableCollision)
                    phyLevel.enableCollisionBetween(jointContainer.joint.getShipId0(), jointContainer.joint.getShipId1());
                else
                    phyLevel.disableCollisionBetween(jointContainer.joint.getShipId0(), jointContainer.joint.getShipId1());
            }
            phyLevel.updateJoint(jointId, jointContainer.joint);
        }
    }

    public class JointContainer {
        public VS joint;
        public boolean enable;
        public Boolean enableCollision;

        public JointContainer(VS joint, boolean enable, Boolean enableCollision) {
            this.joint = joint;
            this.enable = enable;
            this.enableCollision = enableCollision;
        }
    }
}
