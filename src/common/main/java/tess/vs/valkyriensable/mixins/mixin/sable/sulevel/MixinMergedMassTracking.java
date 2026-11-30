package tess.vs.valkyriensable.mixins.mixin.sable.sulevel;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.PhysicsPipelineBody;
import dev.ryanhcode.sable.api.physics.mass.MassTracker;
import dev.ryanhcode.sable.api.physics.mass.MergedMassTracker;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

@Mixin(MergedMassTracker.class)
public class MixinMergedMassTracking {
    @Shadow
    private double lastMass;

    @WrapOperation(method = "update", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/physics/mass/MassTracker;getMass()D"))
    private double a(MassTracker instance, Operation<Double> original) {
        double mass = original.call(instance);
        return mass == 0 ? lastMass : mass;
    }

    @WrapOperation(method = "uploadData", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/physics/PhysicsPipeline;teleport(Ldev/ryanhcode/sable/api/physics/PhysicsPipelineBody;Lorg/joml/Vector3dc;Lorg/joml/Quaterniondc;)V"))
    private void dontTeleportIfVs(PhysicsPipeline instance, PhysicsPipelineBody body, Vector3dc pos, Quaterniondc orientation, Operation<Void> original) {
        if (body instanceof ActuallyShip)
            return;
        original.call(instance, body, pos, orientation);
    }
}
