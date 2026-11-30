package tess.vs.valkyriensable.content.item;

import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.api.physics.constraint.FixedConstraintConfiguration;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniond;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.mod.api.ValkyrienSkies;

public class JointStick<T extends VSJoint> extends Item {
    public static Properties getDefaultProperties() {
        return new Properties().stacksTo(1);
    }
    public JointHandler<T> jointHandler;
    public int jointId = -1;

    public JointStick(Properties properties, JointHandler<T> jointHandler) {
        super(properties);
        this.jointHandler = jointHandler;
    }


    protected Vec3 pos;
    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        if (useOnContext.getLevel().isClientSide())
            return InteractionResult.SUCCESS_NO_ITEM_USED;
        Vec3 pos = useOnContext.getClickLocation();
        if (this.pos == null) {
            this.pos = pos;
            return InteractionResult.SUCCESS_NO_ITEM_USED;
        }
        ServerLevel level = (ServerLevel) useOnContext.getLevel();
        ServerSubLevel s1 = (ServerSubLevel) level.getWrappedSublevel(ValkyrienSkies.getShipManagingBlock(level, this.pos));
        if (s1 == null)
            s1 = (ServerSubLevel) ActiveSableCompanion.INSTANCE.getContaining(level, this.pos);
        ServerSubLevel s2 = (ServerSubLevel) level.getWrappedSublevel(ValkyrienSkies.getShipManagingBlock(level, pos));
        if (s2 == null)
            s2 = (ServerSubLevel) ActiveSableCompanion.INSTANCE.getContaining(level, pos);

        createJoint(s1, s2, pos, level);
        this.pos = null;
        return InteractionResult.SUCCESS_NO_ITEM_USED;
    }

    public void createJoint(ServerSubLevel s1, ServerSubLevel s2, Vec3 pos, ServerLevel level) {
        SubLevelContainer.getContainer(level).physicsSystem().getPipeline().addConstraint(
                s1,
                s2,
                new FixedConstraintConfiguration(ValkyrienSkies.toJOML(this.pos), ValkyrienSkies.toJOML(pos), new Quaterniond())
        );
        /*ValkyrienSkiesMod.getOrCreateGTPA(ValkyrienSkies.getDimensionId(useOnContext.getLevel()))
                .addJoint(jointHandler.create(useOnContext.getLevel(), this.pos, pos, useOnContext.getPlayer()), 0, (i) -> jointId = i);*/
    }

    @FunctionalInterface
    public interface JointHandler<T extends VSJoint> {
        T create(Level level, Vec3 pos1, Vec3 pos2, @Nullable Player player);
        default void removeJoint(int jointId) {

        }

        default T updateJoint(Level level, Vec3 pos1, Vec3 pos2, @Nullable Player player, int jointId) {
            T joint = create(level, pos1, pos2, player);
            removeJoint(jointId);
            return joint;
        }
    }
}
