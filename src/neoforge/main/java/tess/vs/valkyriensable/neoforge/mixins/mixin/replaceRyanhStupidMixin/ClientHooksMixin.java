package tess.vs.valkyriensable.neoforge.mixins.mixin.replaceRyanhStupidMixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.client.ClientHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientHooks.class)
public class ClientHooksMixin {
    @WrapOperation(method = "isBlockEntityRendererVisible", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/culling/Frustum;isVisible(Lnet/minecraft/world/phys/AABB;)Z"))
    private static boolean projectSubLevel(Frustum instance, AABB aabb, Operation<Boolean> original) {
        final SubLevel subLevel = Sable.HELPER.getContainingClient(aabb.getCenter());
        if (subLevel != null) {
            final BoundingBox3d bb = new BoundingBox3d(aabb);
            aabb = bb.transform(subLevel.logicalPose(), bb).toMojang();
        }

        return original.call(instance, aabb);
    }
}
