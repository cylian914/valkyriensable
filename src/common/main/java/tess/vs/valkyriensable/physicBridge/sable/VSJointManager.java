package tess.vs.valkyriensable.physicBridge.sable;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import kotlin.Pair;
import net.minecraft.server.level.ServerLevel;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import tess.vs.valkyriensable.physicBridge.sable.constraint.VSConstraint;

import java.util.*;

public class VSJointManager {
    public Set<JointEntry<?>> constraints = new HashSet<>();
    public Map<VSConstraint<?>, JointEntry<?>> dirtyEntry = new HashMap<>();
    public ServerLevel level;

    public VSJointManager(ServerLevel level) {
        this.level = level;
    }

    public void updateJoints() {
        dirtyEntry.forEach((j, e) -> {
            constraints.remove(e);
            add(j);
        });
        constraints.removeIf((e) -> {
            boolean remove = e.update() == null;
            if (remove)
                e.onRemove();
            return remove;
        });
    }

    public void add(VSConstraint<?> constraint) {
        JointEntry<?> entry;
        ServerSubLevel sb;
        if (constraint.AShipID == null && (sb = (ServerSubLevel) Sable.HELPER.getContaining(level, constraint.pos1.pos)) != null) {
            entry = new JointEntryWithSablePos<>(constraint, sb.getUniqueId(), constraint.pos1, true);
        } else if (constraint.BShipID == null && (sb = (ServerSubLevel) Sable.HELPER.getContaining(level, constraint.pos2.pos)) != null) {
            entry = new JointEntryWithSablePos<>(constraint, sb.getUniqueId(), constraint.pos2, false);
        } else
            entry = new JointEntry<>(constraint);
        entry.onAdd();
        constraints.add(entry);
    }

    public <T extends VSJoint> void updateEntry(T joint, VSConstraint<T> constraint) {
        if (joint.getPose0() == constraint.pos1 && joint.getPose1() == constraint.pos2)
            return;
        Optional<JointEntry<?>> entry = constraints.stream().filter((c) -> c.joint == constraint).findFirst();
        if (entry.isEmpty())
            return;
        dirtyEntry.put(constraint, entry.get());
    }

    public static class JointEntry<T extends VSConstraint<?>> {
        public T joint;

        public JointEntry(T joint) {
            this.joint = joint;
        }

        public void onAdd() {

        }

        public void onRemove() {

        }

        public VSJoint update() {
            joint.uploadIfDirty();
            return joint.getJoint();
        }
    }

    public class JointEntryWithSablePos<T extends VSConstraint<?>> extends JointEntry<T> {
        public UUID sableSublevel;
        public VSJointPose sablePos;
        boolean pos1IsSable;

        public JointEntryWithSablePos(T joint, UUID sableSublevel, VSJointPose sablePos, boolean pos1IsSable) {
            super(joint);
            this.sableSublevel = sableSublevel;
            this.sablePos = sablePos;
            this.pos1IsSable = pos1IsSable;
        }

        @Override
        public VSJoint update() {
            VSJointPose updatedPose = createUpdatedPose();
            if (updatedPose == null) {
                joint.remove();  //sublevel got removed, the joint need to be removed too.
            } else {
                if (pos1IsSable)
                    joint.pos1 = updatedPose;
                else
                    joint.pos2 = updatedPose;
            }
            //TODO not blow up the cache each update?
            joint.invalidateJointCache();
            return super.update();
        }

        @Override
        public void onRemove() {
            if (pos1IsSable)
                joint.pos1 = sablePos;
            else
                joint.pos2 = sablePos;
        }

        public VSJointPose createUpdatedPose() {
            ServerSubLevel sb = (ServerSubLevel) SubLevelContainer.getContainer(level).getSubLevel(sableSublevel);
            if (sb == null) {
                return null;
            }
            Pose3d pose3d = sb.logicalPose();
            return new VSJointPose(
                    pose3d.transformPosition(sablePos.pos, new Vector3d()),
                    pose3d.orientation().mul(sablePos.rot, new Quaterniond())
            );
        }
    }
}
