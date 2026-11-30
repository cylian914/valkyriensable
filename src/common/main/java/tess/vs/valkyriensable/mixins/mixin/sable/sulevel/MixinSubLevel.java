package tess.vs.valkyriensable.mixins.mixin.sable.sulevel;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.SubLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.Pose3dUtil;

@Mixin(value = SubLevel.class, remap = false)
public class MixinSubLevel {
    @WrapOperation(method = "<init>", at = @At(value = "NEW", target = "(Ldev/ryanhcode/sable/companion/math/Pose3dc;)Ldev/ryanhcode/sable/companion/math/Pose3d;", ordinal = 0))
    private Pose3d copyShip(Pose3dc pose, Operation<Pose3d> original) {
        if (this instanceof ActuallyShip)
            return Pose3dUtil.setShip(original.call(pose), Pose3dDuck.class.cast(pose).getShip());
        return original.call(pose);
    }
}
