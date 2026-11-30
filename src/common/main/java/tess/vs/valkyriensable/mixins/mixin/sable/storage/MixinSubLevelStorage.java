package tess.vs.valkyriensable.mixins.mixin.sable.storage;

import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.sublevel.storage.holding.GlobalSavedSubLevelPointer;
import dev.ryanhcode.sable.sublevel.storage.serialization.SubLevelData;
import dev.ryanhcode.sable.sublevel.storage.serialization.SubLevelStorage;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Surrogate;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Debug(export = true)
@Mixin(SubLevelStorage.class)
public class MixinSubLevelStorage {
    @Inject(method = "attemptSaveSubLevel(Ldev/ryanhcode/sable/sublevel/storage/holding/GlobalSavedSubLevelPointer;Ldev/ryanhcode/sable/sublevel/storage/serialization/SubLevelData;)V", at = @At("HEAD"), cancellable = true)
    private void dontSaveIfVSShip(CallbackInfo ci, @Local(argsOnly = true) SubLevelData data) {
        if (data != null && data.uuid().getLeastSignificantBits() == -1)
            ci.cancel();
    }

    @Inject(method = "attemptSaveSubLevel(Lnet/minecraft/world/level/ChunkPos;Ldev/ryanhcode/sable/sublevel/storage/serialization/SubLevelData;)Ldev/ryanhcode/sable/sublevel/storage/holding/GlobalSavedSubLevelPointer;", at = @At("HEAD"), cancellable = true)
    private void dontSaveIfVSShip(CallbackInfoReturnable<GlobalSavedSubLevelPointer> cir, @Local(argsOnly = true) SubLevelData data) {
        if (data.uuid().getLeastSignificantBits() == -1)
            cir.setReturnValue(null);
    }
}