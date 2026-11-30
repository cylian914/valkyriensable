package tess.vs.valkyriensable.mixins.mixin.sable.mixin2.client;

import com.bawnorton.mixinsquared.TargetHandler;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.api.sublevel.ClientSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import tess.vs.valkyriensable.mixins.duck.sable.SubLevelContainerDuck;
import tess.vs.valkyriensable.wrapped.Wrapped;

import java.util.List;
import java.util.Map;

@Debug(export = true)
@Mixin(value = LevelRenderer.class, priority = 2010)
public class Mixin2LevelRenderer {

    @TargetHandler(
            mixin = "dev.ryanhcode.sable.mixin.sublevel_render.impl.vanilla.LevelRendererMixin",
            name = "sable$renderSubLevels",
            prefix = "handler"
    )
    @Redirect(method = "@MixinSquared:Handler", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/sublevel/ClientSubLevelContainer;getAllSubLevels()Ljava/util/List;"))
    private List returnAllSubsWithoutShips(ClientSubLevelContainer instance) {
        return ((SubLevelContainerDuck)instance).getSublevelWithoutShip();
    }

    @TargetHandler(
            mixin = "dev.ryanhcode.sable.mixin.sublevel_render.impl.vanilla.LevelRendererMixin",
            name = "sable$renderSubLevelLayers",
            prefix = "handler"
    )
    @Redirect(method = "@MixinSquared:Handler", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/sublevel/ClientSubLevelContainer;getAllSubLevels()Ljava/util/List;"))
    private List returnAllSubsWithoutShips2(ClientSubLevelContainer instance) {
        return ((SubLevelContainerDuck)instance).getSublevelWithoutShip();
    }

    @TargetHandler(
            mixin = "dev.ryanhcode.sable.mixin.debug_render.LevelRendererMixin",
            name = "renderLevel"
    )
    @Redirect(method = "@MixinSquared:Handler", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;getAllSubLevels()Ljava/util/List;"))
    private List returnAllSubsWithoutShips3(SubLevelContainer instance) {
        return ((SubLevelContainerDuck)instance).getSublevelWithoutShip();
    }

    @TargetHandler(
            mixin = "dev.ryanhcode.sable.neoforge.mixin.block_outline_render.LevelRendererMixin",
            name = "sable$preRenderHitOutline"
    )
    @WrapOperation(method = "@MixinSquared:Handler", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/ActiveSableCompanion;getContaining(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/Vec3i;)Ldev/ryanhcode/sable/sublevel/SubLevel;"))
    private SubLevel returnNullIfWrapped(ActiveSableCompanion instance, Level level, Vec3i blockpos, Operation<SubLevel> original) {
        SubLevel sb = original.call(instance, level, blockpos);
        if (sb instanceof Wrapped)
            return null;
        return sb;
    }
}
