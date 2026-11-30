package tess.vs.valkyriensable.neoforge.mixins.mixin.mixin2.create;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.logging.LogUtils;
import com.simibubi.create.content.contraptions.chassis.StickerBlockEntity;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.createmod.catnip.animation.LerpedFloat;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

@Debug(export = true)
@Mixin(value = StickerBlockEntity.class, priority = 1010)
public class StickerBlockEntityMixin {
    @Dynamic
    @Definition(id = "constraintPos2", field = "Lcom/simibubi/create/content/contraptions/chassis/StickerBlockEntity;sable$constraintPos2:Lorg/joml/Vector3d;")
    @Expression("this.constraintPos2 = ?")
    @WrapOperation(method = "sable$tryAttach", at = @At("MIXINEXTRAS:EXPRESSION"))
    private void a(StickerBlockEntity instance, Vector3d value, Operation<Void> original, @Local(name = "otherSubLevel") ServerSubLevel otherSublevel) {
        if (!(otherSublevel instanceof ActuallyShip ship)) {
            original.call(instance, value);
            return;
        }
        otherSublevel.logicalPose().transformPositionInverse(value);
        original.call(instance, value);
    }
}
