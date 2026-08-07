package tess.vs.valkyriensable.mixins.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.simulated_team.simulated.content.physics_staff.PhysicsStaffClientHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.mod.common.world.RayCastExtraParameter;
import tess.vs.valkyriensable.mixins.EntityMixinDuck;

@Mixin(PhysicsStaffClientHandler.class)
public class PhysicsStaffClientHandlerMixin {
    private static RayCastExtraParameter parameter = new RayCastExtraParameter();

    static {
        parameter.setShouldTransformHitPos(false);
    }

    @WrapOperation(method = "onItemUsed", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;pick(DFZ)Lnet/minecraft/world/phys/HitResult;"))
    private HitResult getUntranformedHit(LocalPlayer instance, double hitDistance, float partialTicks, boolean hitFluids, Operation<HitResult> original) {
        ((EntityMixinDuck)instance).setExtraClipParameter(parameter);
        return original.call(instance, hitDistance, partialTicks, hitFluids);
    }
}
