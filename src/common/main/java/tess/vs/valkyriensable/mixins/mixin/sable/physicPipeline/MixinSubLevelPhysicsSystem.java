package tess.vs.valkyriensable.mixins.mixin.sable.physicPipeline;

import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tess.vs.valkyriensable.mixins.duck.sable.PhysicPipelineDuck;
import tess.vs.valkyriensable.physicBridge.sable.SableApiToVSApiPipeline;

@Mixin(SubLevelPhysicsSystem.class)
public class MixinSubLevelPhysicsSystem {
    @Shadow
    @Final
    private PhysicsPipeline pipeline;

    @Inject(method = "tickPipelinePhysics", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/platform/SableEventPublishPlatform;postPhysicsTick(Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;D)V", shift = At.Shift.AFTER))
    private void tickSableApiToVSApiPipeline(ServerSubLevelContainer container, CallbackInfo info) {
        ((PhysicPipelineDuck)pipeline).getPipeline().tickPipeline();
    }
}
