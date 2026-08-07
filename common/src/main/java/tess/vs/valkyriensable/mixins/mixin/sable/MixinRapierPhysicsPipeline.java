package tess.vs.valkyriensable.mixins.mixin.sable;

import dev.ryanhcode.sable.api.physics.PhysicsPipelineBody;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.impl.rapier.RapierPhysicsPipeline;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import tess.vs.valkyriensable.physicBridge.VS.VsPhyBridge;
import tess.vs.valkyriensable.wrapped.Wrapped;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

@Mixin(value = RapierPhysicsPipeline.class, remap = false)
public class MixinRapierPhysicsPipeline {

    @Inject(method = "init", at = @At("HEAD"))
    private void alsoInit(Vector3dc gravity, double universalDrag, CallbackInfo ci) {
        VsPhyBridge.INSTANCE.init(gravity, universalDrag);
    }

    @Inject(method = "dispose", at = @At("HEAD"))
    private void alsoDispose(CallbackInfo ci) {
        VsPhyBridge.INSTANCE.dispose();
    }

    @Inject(method = "addConstraint", at = @At("HEAD"), cancellable = true)
    private <T extends PhysicsConstraintHandle> void dontLetRapierUseVSShip(@Nullable PhysicsPipelineBody sublevelA, @Nullable PhysicsPipelineBody sublevelB,
        PhysicsConstraintConfiguration<T> configuration, CallbackInfoReturnable<T> cir) {
        if ((sublevelA == null || sublevelA instanceof Wrapped) && (sublevelB == null || sublevelB instanceof Wrapped) && sublevelA != sublevelB) {
            cir.setReturnValue(VsPhyBridge.INSTANCE.addConstraint(sublevelA, sublevelB, configuration));
            return;
        }
        if (sublevelA instanceof Wrapped && !(sublevelB instanceof Wrapped) || sublevelB instanceof Wrapped && !(sublevelA instanceof Wrapped)) {
            cir.setReturnValue(null);
            return;
        }
    }

    @Inject(method = "add(Ldev/ryanhcode/sable/sublevel/ServerSubLevel;Ldev/ryanhcode/sable/companion/math/Pose3dc;)V", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(ServerSubLevel subLevel, Pose3dc pose,
        CallbackInfo ci) {
        if (subLevel instanceof Wrapped) {
            VsPhyBridge.INSTANCE.add(subLevel, pose);
            ci.cancel();
        }
    }

    @Inject(method = "remove(Ldev/ryanhcode/sable/sublevel/ServerSubLevel;)V", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(ServerSubLevel subLevel, CallbackInfo ci) {
        if (subLevel instanceof Wrapped) {
            VsPhyBridge.INSTANCE.remove(subLevel);
            ci.cancel();
        }
    }

    @Inject(method = "readPose", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(ServerSubLevel body, Pose3d dest,
        CallbackInfoReturnable<Pose3d> cir) {
        if (body instanceof Wrapped)
            cir.setReturnValue(VsPhyBridge.INSTANCE.readPose(body, dest));
    }

    @Inject(method = "onStatsChanged", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip2(ServerSubLevel serverSubLevel, CallbackInfo ci) {
        if (serverSubLevel instanceof Wrapped) {
            VsPhyBridge.INSTANCE.onStatsChanged(serverSubLevel);
            ci.cancel();
        }
    }

    @Inject(method = "teleport", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(PhysicsPipelineBody body, Vector3dc position, Quaterniondc orientation,
        CallbackInfo ci) {
        if (body instanceof SubLevel sb && sb instanceof Wrapped) {
            if (body instanceof VSServerSubLevel) {
                VsPhyBridge.INSTANCE.teleport(body, position, orientation);
            }
            ci.cancel();
        }
    }

    @Inject(method = "applyImpulse", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(PhysicsPipelineBody body, Vector3dc position, Vector3dc force, CallbackInfo ci) {
        if (body instanceof Wrapped) {
            if (body instanceof VSServerSubLevel) {
                VsPhyBridge.INSTANCE.applyImpulse(body, position, force);
            }
            ci.cancel();
        }
    }

    @Inject(method = "applyLinearAndAngularImpulse", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(PhysicsPipelineBody body, Vector3dc force, Vector3dc torque, boolean wakeUp,
        CallbackInfo ci) {
        if (body instanceof Wrapped) {
            if (body instanceof VSServerSubLevel) {
                VsPhyBridge.INSTANCE.applyLinearAndAngularImpulse(body, force, torque, wakeUp);
            }
            ci.cancel();
        }
    }

    @Inject(method = "addLinearAndAngularVelocity", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip2(PhysicsPipelineBody body, Vector3dc linearVelocity, Vector3dc angularVelocity,
        CallbackInfo ci) {
        if (body instanceof Wrapped) {
            VsPhyBridge.INSTANCE.addLinearAndAngularVelocity(body, linearVelocity, angularVelocity);
            ci.cancel();
        }
    }

    @Inject(method = "getLinearVelocity", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip2(PhysicsPipelineBody body, Vector3d dest, CallbackInfoReturnable<Vector3d> cir) {
        if (body instanceof Wrapped)
            cir.setReturnValue(VsPhyBridge.INSTANCE.getLinearVelocity(body, dest));
    }

    @Inject(method = "getAngularVelocity", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip3(PhysicsPipelineBody body, Vector3d dest, CallbackInfoReturnable<Vector3d> cir) {
        if (body instanceof Wrapped)
            cir.setReturnValue(VsPhyBridge.INSTANCE.getAngularVelocity(body, dest));
    }

    @Inject(method = "wakeUp", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip3(PhysicsPipelineBody body, CallbackInfo ci) {
        if (body instanceof Wrapped) {
            VsPhyBridge.INSTANCE.wakeUp(body);
            ci.cancel();
        }
    }
}
