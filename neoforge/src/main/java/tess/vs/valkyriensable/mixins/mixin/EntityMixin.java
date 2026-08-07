package tess.vs.valkyriensable.mixins.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.mod.common.world.RayCastExtraParameter;
import org.valkyrienskies.mod.mixinducks.feature.clip_replace.ClipContextDuck;
import tess.vs.valkyriensable.mixins.EntityMixinDuck;

@Mixin(Entity.class)
public class EntityMixin implements EntityMixinDuck {
    @Unique
    private RayCastExtraParameter param = null;

    @WrapOperation(method = "pick", at = @At(value = "NEW", target = "(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/level/ClipContext;"))
    private ClipContext setParameter(Vec3 from, Vec3 _to, ClipContext.Block block, ClipContext.Fluid fluid, Entity entity, Operation<ClipContext> original) {
        ClipContext ret = original.call(from, _to, block, fluid, entity);
        if (param != null) {
            ((ClipContextDuck) ret).setRayCastExtraParameter(param);
            param = null;
        }
        return ret;
    }

    @Override
    public void setExtraClipParameter(RayCastExtraParameter param) {
        this.param = param;
    }
}
