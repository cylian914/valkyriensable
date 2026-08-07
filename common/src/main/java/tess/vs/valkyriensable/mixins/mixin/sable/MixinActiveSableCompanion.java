package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.wrapped.sable.SubLevelWrapper;

@Mixin(ActiveSableCompanion.class)
public class MixinActiveSableCompanion {

    @ModifyReturnValue(method = "getContaining(Lnet/minecraft/world/level/Level;II)Ldev/ryanhcode/sable/sublevel/SubLevel;", at = @At(
        "RETURN"))
    private SubLevel useVSSubLevel(SubLevel original, final Level level, final int chunkX, final int chunkZ) {
        if (original != null)
            return original;
        Ship ship = VSGameUtilsKt.getShipManagingPos(level, chunkX, chunkZ);
        if (ship == null)
            return null;
        return SubLevelWrapper.get(level).getWrapSubLevel(ship);
    }
}
