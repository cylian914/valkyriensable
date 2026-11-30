package tess.vs.valkyriensable.neoforge.mixins.mixin.mixin2.flywheel;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.engine_room.flywheel.api.visualization.VisualEmbedding;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.impl.visualization.storage.BlockEntityStorage;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import net.minecraft.core.Vec3i;
import org.joml.Matrix3fc;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.mod.compat.flywheel.ShipEmbeddingManager;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.Wrapped;

@Debug(export = true)
@Mixin(value = BlockEntityStorage.class, priority = 1010)
public class BlockEntityStorageMixin {
    /*@Dynamic
    @WrapOperation(method = "sable$getOrCreateSubLevelEmbedding", at = @At(value = "INVOKE",
            target = "Ldev/engine_room/flywheel/api/visualization/VisualizationContext;createEmbedding(Lnet/minecraft/core/Vec3i;)Ldev/engine_room/flywheel/api/visualization/VisualEmbedding;"))
    private VisualEmbedding a(VisualizationContext ctx, Vec3i block, Operation<VisualEmbedding> original, @Local(argsOnly = true) ClientSubLevel subLevel) {
        if (subLevel instanceof ActuallyShip ship) {
            return ShipEmbeddingManager.INSTANCE.getOrCreateEmbedding((ClientShip) ship.getShip(), ctx);
        }
        return original.call(ctx, block);
    }

    @Dynamic
    @WrapOperation(method = "sable$updateEmbeddingTransforms", at = @At(value = "INVOKE",
            target = "Ldev/engine_room/flywheel/api/visualization/VisualEmbedding;transforms(Lorg/joml/Matrix4fc;Lorg/joml/Matrix3fc;)V"))
    private void b(VisualEmbedding ctx, Matrix4fc block, Matrix3fc fc, Operation<Void> original, @Local(argsOnly = true) ClientSubLevel subLevel) {
        if (subLevel instanceof ActuallyShip ship) {
            return;
        }
        original.call(ctx, block, fc);
    }*/
    @Dynamic
    @Inject(method = "sable$updateEmbeddingTransforms", at = @At("HEAD"), cancellable = true)
    private void b(VisualizationContext ctx, ClientSubLevel subLevel, VisualEmbedding embedding, CallbackInfo ci) {
        if (subLevel instanceof Wrapped)
            ci.cancel();
    }
}
