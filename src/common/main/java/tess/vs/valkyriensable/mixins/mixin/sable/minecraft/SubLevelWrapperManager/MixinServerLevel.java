package tess.vs.valkyriensable.mixins.mixin.sable.minecraft.SubLevelWrapperManager;

import dev.ryanhcode.sable.sublevel.SubLevel;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.progress.ChunkProgressListener;
import net.minecraft.world.RandomSequences;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.ServerLevelData;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tess.vs.valkyriensable.wrapped.sable.VSClientSubLevel;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;
import tess.vs.valkyriensable.wrapped.sable.wrapperManager.SubLevelWrapperManager;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

@Debug(export = true)
@Mixin(ServerLevel.class)
public class MixinServerLevel extends MixinLevel implements SubLevelWrapperManager {
    @Mutable
    @Shadow
    @Final
    private MinecraftServer server;

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;<init>(Lnet/minecraft/world/level/storage/WritableLevelData;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/core/Holder;Ljava/util/function/Supplier;ZZJI)V", shift = At.Shift.AFTER))
    private void putServerEarlyBecauseSableMixinAreTrash(MinecraftServer server, Executor dispatcher, LevelStorageSource.LevelStorageAccess levelStorageAccess, ServerLevelData serverLevelData, ResourceKey dimension, LevelStem levelStem, ChunkProgressListener progressListener, boolean isDebug, long biomeZoomSeed, List customSpawners, boolean tickTime, RandomSequences randomSequences, CallbackInfo ci) {
        this.server = server;
    }

    @Override
    public @Nullable SubLevel getWrappedSublevel(long shipId) {
        return server.getWrappedSublevel(shipId);
    }

    @Override
    public List<? extends SubLevel> getAllWrappedSublevel() {
        return server.getAllWrappedSublevel();
    }
}
