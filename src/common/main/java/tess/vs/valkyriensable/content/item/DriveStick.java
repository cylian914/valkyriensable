package tess.vs.valkyriensable.content.item;

import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintHandle;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import org.joml.Quaterniond;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.util.GameToPhysicsAdapter;

import java.util.Collection;

public class DriveStick extends Item {
    public DriveStick(Properties properties) {
        super(properties);
    }

    boolean dir = false;

    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        if (useOnContext.getLevel().isClientSide())
            return super.useOn(useOnContext);
        ServerLevel level = (ServerLevel) useOnContext.getLevel();
        Ship s1 = ValkyrienSkies.getShipManagingBlock(level, useOnContext.getClickedPos());
        ServerSubLevel s2;
        if (s1 != null) {
            s2 = (ServerSubLevel) level.getWrappedSublevel(s1);
            GameToPhysicsAdapter gpta = ValkyrienSkiesMod.getOrCreateGTPA(ValkyrienSkies.getDimensionId(level));
            Collection<Integer> joints = gpta.getJointsFromShip(s1.getId());
            if (joints != null && !joints.isEmpty()) {
                for (int j : joints) {
                    gpta.removeJoint(j);
                }
                return InteractionResult.SUCCESS;
            }
        } else {
            s2 = (ServerSubLevel) ActiveSableCompanion.INSTANCE.getContaining(level, useOnContext.getClickedPos());
        }
        if (s2 == null)
            return InteractionResult.PASS;
        FreeConstraintHandle handle = SubLevelContainer.getContainer(level).physicsSystem().getPipeline().addConstraint(
                null,
                s2,
                new FreeConstraintConfiguration(ValkyrienSkies.toJOML(s2.logicalPose().transformPosition(useOnContext.getClickLocation())), ValkyrienSkies.toJOML(useOnContext.getClickLocation()), new Quaterniond())
        );
        handle.setMotor(ConstraintJointAxis.ANGULAR_Z, 1, 10000.0f, 850.0f, false, 0);
        return InteractionResult.SUCCESS;
    }
}
