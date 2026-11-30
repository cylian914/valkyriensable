package tess.vs.valkyriensable.mixins.mixin.sable.storage;

import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelTrackingSystem;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tess.vs.valkyriensable.wrapped.Wrapped;

@Debug(export = true)
@Mixin(SubLevelTrackingSystem.class)
public class MixinSubLevelTrackingSystem {
    @Inject(method = {"onSubLevelAdded", "onSubLevelRemoved"}, at = @At("HEAD"), cancellable = true)
    private void cancel(CallbackInfo ci, @Local(argsOnly = true) SubLevel sb) {
        if (sb instanceof Wrapped)
            ci.cancel();
    }

    @Inject(method = "sendFullSync", at = @At("HEAD"), cancellable = true)
    private void cancel(CallbackInfo ci, @Local(argsOnly = true) ServerSubLevel sb) {
        this.cancel(ci, (SubLevel) sb);
    }
}
