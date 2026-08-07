package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.api.SubLevelHelper;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;

@Mixin(SubLevelHelper.class)
public class SubLevelHelperMixin {

    @WrapOperation(method = {"getLoadingDependencyChain", "getConnectedChain"}, at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/objects/ObjectOpenHashSet;contains(Ljava/lang/Object;)Z"))
    private static boolean removeWrapedSubLevel(ObjectOpenHashSet instance, Object k, Operation<Boolean> original) {
        return k instanceof VSServerSubLevel || original.call(instance, k);
    }
}
