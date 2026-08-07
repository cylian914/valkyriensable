package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.network.client.ClientSubLevelPunchHelper;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.mod.mixinducks.feature.clip_replace.HitResultDuck;

@Mixin(ClientSubLevelPunchHelper.class)
public class mixinClientSubLevelPunchHelper {
    @WrapOperation(method = "clientTryPunch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/BlockHitResult;getLocation()Lnet/minecraft/world/phys/Vec3;"))
    private static Vec3 useInShipLoc(BlockHitResult instance, Operation<Vec3> original) {
        return ((HitResultDuck)instance).getLocationInShip(original);
    }
}
