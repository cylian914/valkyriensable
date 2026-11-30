package tess.vs.valkyriensable.mixins.mixin.sable.physicPipeline;

import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.PhysicsPipelineBody;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintConfiguration;
import dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.impl.rapier.RapierPhysicsPipeline;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import tess.vs.valkyriensable.mixins.duck.sable.PhysicPipelineDuck;
import tess.vs.valkyriensable.physicBridge.sable.SableApiToVSApiPipeline;
import tess.vs.valkyriensable.wrapped.Wrapped;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

@Mixin(value = RapierPhysicsPipeline.class, remap = false)
public class MixinRapierPhysicsPipeline implements PhysicPipelineDuck {
    SableApiToVSApiPipeline pipeline;

    @Override
    public SableApiToVSApiPipeline getPipeline() {
        return pipeline;
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void createPipeline(ServerLevel level, CallbackInfo ci) {
        pipeline = new SableApiToVSApiPipeline(level, (PhysicsPipeline) (Object)this);
    }

    @Inject(method = "init", at = @At("HEAD"))
    private void alsoInit(Vector3dc gravity, double universalDrag, CallbackInfo ci) {
        pipeline.init(gravity, universalDrag);
    }

    @Inject(method = "dispose", at = @At("HEAD"))
    private void alsoDispose(CallbackInfo ci) {
        pipeline.dispose();
    }

    @Inject(method = "addConstraint", at = @At("HEAD"), cancellable = true)
    private <T extends PhysicsConstraintHandle> void dontLetRapierUseVSShip(@Nullable PhysicsPipelineBody sublevelA, @Nullable PhysicsPipelineBody sublevelB,
        PhysicsConstraintConfiguration<T> configuration, CallbackInfoReturnable<T> cir) {
        if (sublevelA != sublevelB && (
                ((sublevelA == null || sublevelA instanceof SubLevel) && sublevelB instanceof Wrapped) ||
                ((sublevelB == null || sublevelB instanceof SubLevel) && sublevelA instanceof Wrapped))
        ) {
            cir.setReturnValue(pipeline.addConstraint(sublevelA, sublevelB, configuration));
        }
    }

    @Inject(method = "add(Ldev/ryanhcode/sable/sublevel/ServerSubLevel;Ldev/ryanhcode/sable/companion/math/Pose3dc;)V", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(ServerSubLevel subLevel, Pose3dc pose,
        CallbackInfo ci) {
        if (subLevel instanceof Wrapped) {
            pipeline.add(subLevel, pose);
            ci.cancel();
        }
    }

    @Inject(method = "remove(Ldev/ryanhcode/sable/sublevel/ServerSubLevel;)V", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(ServerSubLevel subLevel, CallbackInfo ci) {
        if (subLevel instanceof Wrapped) {
            pipeline.remove(subLevel);
            ci.cancel();
        }
    }

    @Inject(method = "readPose", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(ServerSubLevel body, Pose3d dest,
        CallbackInfoReturnable<Pose3d> cir) {
        if (body instanceof Wrapped)
            cir.setReturnValue(pipeline.readPose(body, dest));
    }

    @Inject(method = "onStatsChanged", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip2(ServerSubLevel serverSubLevel, CallbackInfo ci) {
        if (serverSubLevel instanceof Wrapped) {
            pipeline.onStatsChanged(serverSubLevel);
            ci.cancel();
        }
    }

    @Inject(method = "teleport", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(PhysicsPipelineBody body, Vector3dc position, Quaterniondc orientation,
        CallbackInfo ci) {
        if (body instanceof SubLevel sb && sb instanceof Wrapped) {
            if (body instanceof VSServerSubLevel) {
                pipeline.teleport(body, position, orientation);
            }
            ci.cancel();
        }
    }

    @Inject(method = "applyImpulse", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(PhysicsPipelineBody body, Vector3dc position, Vector3dc force, CallbackInfo ci) {
        if (body instanceof Wrapped) {
            if (body instanceof VSServerSubLevel) {
                pipeline.applyImpulse(body, position, force);
            }
            ci.cancel();
        }
    }

    @Inject(method = "applyLinearAndAngularImpulse", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip(PhysicsPipelineBody body, Vector3dc force, Vector3dc torque, boolean wakeUp,
        CallbackInfo ci) {
        if (body instanceof Wrapped) {
            if (body instanceof VSServerSubLevel) {
                pipeline.applyLinearAndAngularImpulse(body, force, torque, wakeUp);
            }
            ci.cancel();
        }
    }

    @Inject(method = "addLinearAndAngularVelocity", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip2(PhysicsPipelineBody body, Vector3dc linearVelocity, Vector3dc angularVelocity,
        CallbackInfo ci) {
        if (body instanceof Wrapped) {
            pipeline.addLinearAndAngularVelocity(body, linearVelocity, angularVelocity);
            ci.cancel();
        }
    }

    @Inject(method = "getLinearVelocity", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip2(PhysicsPipelineBody body, Vector3d dest, CallbackInfoReturnable<Vector3d> cir) {
        if (body instanceof Wrapped)
            cir.setReturnValue(pipeline.getLinearVelocity(body, dest));
    }

    @Inject(method = "getAngularVelocity", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip3(PhysicsPipelineBody body, Vector3d dest, CallbackInfoReturnable<Vector3d> cir) {
        if (body instanceof Wrapped)
            cir.setReturnValue(pipeline.getAngularVelocity(body, dest));
    }

    @Inject(method = "wakeUp", at = @At("HEAD"), cancellable = true)
    private void dontLetRapierUseVSShip3(PhysicsPipelineBody body, CallbackInfo ci) {
        if (body instanceof Wrapped) {
            pipeline.wakeUp(body);
            ci.cancel();
        }
    }
}
