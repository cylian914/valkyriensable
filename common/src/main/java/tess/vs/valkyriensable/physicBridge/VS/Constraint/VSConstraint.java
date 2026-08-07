package tess.vs.valkyriensable.physicBridge.VS.Constraint;

import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle;
import org.jetbrains.annotations.NotNull;
import org.valkyrienskies.core.api.event.EventConsumer;
import org.valkyrienskies.core.api.event.RegisteredListener;
import org.valkyrienskies.core.api.events.PhysTickEvent;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.world.VsiPhysLevel;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import tess.vs.valkyriensable.physicBridge.VS.VsPhyBridge;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;

public abstract class VSConstraint<VS extends VSJoint> implements EventConsumer<PhysTickEvent> {
    protected volatile Integer jointId;
    protected String dimId;
    protected boolean isEnable = false;
    protected boolean collisionEnableDirty = false;
    protected boolean collisionEnable = true;

    protected VS cache;
    protected volatile Queue<JointContainer> jointUpdate = new ConcurrentLinkedQueue<>();

    public VSConstraint(String dimId) {
        this.dimId = dimId;

    }

    protected boolean dirty = true;
    public boolean isDirty() {
        return dirty;
    }

    public void setDirty() {
        this.dirty = true;
    }

    public VS getJoint() {
        if (cache != null)
            return cache;
        return (cache = createJoint());
    }

    public abstract VS createJoint();

    public void invalidateJointCache() {
        cache = null;
        setDirty();
    }

    public void add() {
        if (isEnable)
            return;

        isEnable = true;
        VsPhyBridge.constraints.add(this);
    }

    public void updateJoint() {
        dirty = false;
        Boolean collisionEnable = null;
        if (collisionEnableDirty) {
            collisionEnableDirty = false;
            collisionEnable = this.collisionEnable;
        }
        jointUpdate.add(new JointContainer(getJoint(), isEnable, dimId, collisionEnable));
        ValkyrienSkiesMod.getVsCore().getPhysTickEvent().on(this);
    }

    @Override
    public void accept(PhysTickEvent physTickEvent, RegisteredListener handler) {
        if (!physTickEvent.getWorld().getDimension().equals(dimId))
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
            if (jointContainer.joint.getShipId1() != null
                    && (jointContainer.joint.getShipId0() == null || phyLevel.getShipById(jointContainer.joint.getShipId0()) != null)
                    && (jointContainer.joint.getShipId1() == null || phyLevel.getShipById(jointContainer.joint.getShipId1()) != null))
                phyLevel.removeJoint(jointId);
            jointId = null;
        }
        VsPhyBridge.constraints.remove(this);
    }

    protected void onVSUpdate(JointContainer jointContainer, VsiPhysLevel phyLevel, PhysTickEvent physTickEvent) {
        if (jointId == null)
            jointId = phyLevel.addJoint(jointContainer.joint);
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

    public class JointContainer {
        public VS joint;
        public boolean enable;
        public String dimId;
        public Boolean enableCollision;

        public JointContainer(VS joint, boolean enable, String dimId, Boolean enableCollision) {
            this.joint = joint;
            this.enable = enable;
            this.dimId = dimId;
            this.enableCollision = enableCollision;
        }

        public JointContainer(VS joint, boolean enable, String dimId) {
           this(joint, enable, dimId, null);
        }
    }
}
