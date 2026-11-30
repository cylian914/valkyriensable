package tess.vs.valkyriensable.physicBridge.vs.constraint;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.server.level.ServerLevel;
import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.valkyrienskies.core.internal.joints.VSJointPose;

import java.util.UUID;

public class SableJointPose extends VSJointPose {
    @JsonIgnore
    private boolean dirty;
    @JsonIgnore
    private UUID subId;
    @JsonIgnore
    private boolean shoouldBeRemove = false;
    @JsonIgnore
    private Vector3dc originalPos;
    @JsonIgnore
    private Quaterniondc originalRot;

    public SableJointPose(UUID subId, Pose3dc transformer, Vector3dc pos, Quaterniondc rot) {
        super(new Vector3d(), new Quaterniond());
        this.originalPos = pos;
        this.originalRot = rot;
        this.subId = subId;
        this.update(transformer);
    }

    public void update(Pose3dc pose3d) {
        pose3d.transformPosition(originalPos, (Vector3d) pos);
        pose3d.orientation().mul(originalRot, (Quaterniond) rot);
        this.dirty = true;
    }

    public void update(ServerLevel level) {
        SubLevel sb = SubLevelContainer.getContainer(level).getSubLevel(subId);
        if (sb == null) {
            shoouldBeRemove = true;
            return;
        }
        this.update(sb.logicalPose());
    }

    public boolean isDirty() {
        return dirty;
    }

    public void removeDirty() {
        this.dirty = false;
    }

    public UUID getSubId() {
        return subId;
    }

    public boolean shouldRemoveJoint() {
        return shoouldBeRemove;
    }
}
