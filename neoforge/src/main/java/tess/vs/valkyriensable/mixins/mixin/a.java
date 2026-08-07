package tess.vs.valkyriensable.mixins.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.constraint.ConstraintJointAxis;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.FreeConstraintHandle;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.simulated_team.simulated.config.server.physics.SimPhysics;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffServerHandler;
import dev.simulated_team.simulated.service.SimConfigService;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.impl.shadow.Fr;
import org.valkyrienskies.core.internal.joints.VSD6Joint;
import org.valkyrienskies.core.internal.joints.VSJoint;
import org.valkyrienskies.core.internal.joints.VSJointPose;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.util.GameToPhysicsAdapter;
import tess.vs.valkyriensable.physicBridge.VS.Constraint.FreeConstraint;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.Wrapped;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mixin(PhysicsStaffServerHandler.class)
public class a {

    @Shadow private ServerLevel level;

    /*@Inject(method = "toggleLock", at = @At("HEAD"), cancellable = true)
    private void a(UUID uuid, CallbackInfo ci) {
        final ServerSubLevelContainer container = SubLevelContainer.getContainer(level);
        final ServerSubLevel subLevel = (ServerSubLevel) container.getSubLevel(uuid);
        if (!(subLevel instanceof Wrapped))
            return;

        PhysicsPipeline pipeline = container.physicsSystem().getPipeline();
        FreeConstraintHandle c = pipeline.addConstraint(null, subLevel,  new FreeConstraintConfiguration(JOMLConversion.ZERO,
                subLevel.logicalPose().transformPositionInverse(JOMLConversion.ZERO, new Vector3d()),
                new Quaterniond()));
        final SimPhysics config = SimConfigService.INSTANCE.server().physics;
        final float angularStiffness = config.physicsStaffAngularStiffness.getF();
        final float angularDamping = config.physicsStaffAngularDamping.getF();

        final float linearStiffness = config.physicsStaffLinearStiffness.getF();
        final float linearDamping = config.physicsStaffLinearDamping.getF();

        for (final ConstraintJointAxis angularAxis : ConstraintJointAxis.ANGULAR) {
            c.setMotor(angularAxis, 0.0, angularStiffness, angularDamping, false, 0.0);
        }
        c.setMotor(ConstraintJointAxis.LINEAR_X, 1, linearStiffness, linearDamping, false, 0.0);
        c.setMotor(ConstraintJointAxis.LINEAR_Y, 1, linearStiffness, linearDamping, false, 0.0);
        c.setMotor(ConstraintJointAxis.LINEAR_Z, 1, linearStiffness, linearDamping, false, 0.0);

        ci.cancel();
    }
*/


}
