package tess.vs.valkyriensable.mixins.mixin.VS;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.joml.Vector3i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.core.impl.game.ChunkClaimImpl;

@Mixin(ChunkClaimImpl.class)
public class MixinChunkClaimImpl {

    /*@WrapOperation(method = "getCenterBlockCoordinates", at = @At(value = "INVOKE", target = "Lorg/joml/Vector3i;set(III)Lorg/joml/Vector3i;"))
    private Vector3i actuallyReturnMiddle(Vector3i instance, int x, int y, int z, Operation<Vector3i> original) {
        return original.call(instance, x + 8, y, z + 8);
    }*/
}
