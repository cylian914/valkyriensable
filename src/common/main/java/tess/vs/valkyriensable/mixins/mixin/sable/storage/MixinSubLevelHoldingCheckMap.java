package tess.vs.valkyriensable.mixins.mixin.sable.storage;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.mixinterface.toast.SableToastableServer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.storage.holding.SubLevelHoldingChunk;
import dev.ryanhcode.sable.sublevel.storage.holding.SubLevelHoldingChunkMap;
import dev.ryanhcode.sable.sublevel.storage.serialization.SubLevelData;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tess.vs.valkyriensable.wrapped.Wrapped;

@Debug(export = true)
@Mixin(SubLevelHoldingChunkMap.class)
public class MixinSubLevelHoldingCheckMap {
    @WrapOperation(method = "saveAll", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/sublevel/storage/holding/SubLevelHoldingChunk;markKeepLoaded()V"))
    private void cancelIfNull(SubLevelHoldingChunk instance, Operation<Void> original) {
        if (instance == null)
            return;
        original.call(instance);
    }

    @WrapOperation(method = "moveAndSaveSubLevel(Ldev/ryanhcode/sable/sublevel/ServerSubLevel;Ldev/ryanhcode/sable/sublevel/storage/serialization/SubLevelData;Ldev/ryanhcode/sable/sublevel/storage/holding/GlobalSavedSubLevelPointer;Lnet/minecraft/world/level/ChunkPos;)Ldev/ryanhcode/sable/sublevel/storage/holding/GlobalSavedSubLevelPointer;", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/mixinterface/toast/SableToastableServer;sable$reportSubLevelSaveFailure(Ldev/ryanhcode/sable/sublevel/storage/serialization/SubLevelData;)V"))
    private void cancelIfCausedByVS(SableToastableServer instance, SubLevelData data, Operation<Void> original) {
        if (data.fullTag().getCompound("user_data").getBoolean("vs"))
            return;
        original.call(instance, data);
    }
}
