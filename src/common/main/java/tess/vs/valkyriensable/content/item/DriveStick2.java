package tess.vs.valkyriensable.content.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import org.joml.Quaterniond;
import org.joml.Vector3f;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.util.GameToPhysicsAdapter;
import java.util.EnumMap;

public class DriveStick2 extends Item {
    public DriveStick2(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        if (useOnContext.getLevel().isClientSide())
            return super.useOn(useOnContext);
        ServerLevel level = (ServerLevel) useOnContext.getLevel();
        Ship s1 = ValkyrienSkies.getShipManagingBlock(level, useOnContext.getClickedPos());
        EnumMap<VSD6Joint.D6Axis, VSD6Joint.D6Motion> freeMap = new EnumMap<>(VSD6Joint.D6Axis.class);
        for (VSD6Joint.D6Axis axis : VSD6Joint.D6Axis.values()) {
            freeMap.put(axis, VSD6Joint.D6Motion.FREE);
        }
        EnumMap<VSD6Joint.D6Drive, VSD6Joint.D6JointDrive> drive = new EnumMap<>(VSD6Joint.D6Drive.class);
        drive.put(VSD6Joint.D6Drive.SWING, new VSD6Joint.D6JointDrive(10000.0f, 850.0f, Float.MAX_VALUE, true));
        GameToPhysicsAdapter gpta = ValkyrienSkiesMod.getOrCreateGTPA(ValkyrienSkies.getDimensionId(level));

        Quaterniond rot = new Quaterniond();
        rot.rotateZ(1);

        gpta.addJoint(new VSD6Joint(
                null,
                new VSJointPose(s1.getShipToWorld().transformPosition(ValkyrienSkies.toJOML(useOnContext.getClickLocation())), new Quaterniond()),
                s1.getId(),
                new VSJointPose(ValkyrienSkies.toJOML(useOnContext.getClickLocation()), new Quaterniond()),
                null,
                VSJoint.DEFAULT_COMPLIANCE,
                freeMap,
                null,
                null,
                null,
                null,
                null,
                drive,
                new VSD6Joint.DrivePosition(new VSJointPose(s1.getShipToWorld().transformPosition(ValkyrienSkies.toJOML(useOnContext.getClickLocation())), rot), true),
                new VSD6Joint.DriveVelocity(new Vector3f(), new Vector3f(), true)
        ), 0, (i) -> {});
        return InteractionResult.SUCCESS;
    }
}
