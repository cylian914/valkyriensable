package tess.vs.valkyriensable.mixins.mixin.sable.mixin2.replaceRyanhStupidMixin;

import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClipContext.class)
public interface ClipContextAccesor {
    @Accessor("from") @Mutable
    void setFrom(Vec3 newFrom);

    @Accessor("to") @Mutable
    void setTo(Vec3 newTo);
}
