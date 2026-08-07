package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.wrapped.sable.SubLevelWrapper;
import java.util.UUID;

@Mixin(SubLevelContainer.class)
public class MixinSubLevelContainer {
    @Shadow @Final private Level level;

    @ModifyReturnValue(method = "getSubLevel(Ljava/util/UUID;)Ldev/ryanhcode/sable/sublevel/SubLevel;", at = @At("RETURN"))
    private SubLevel getWrappedShipUsingId(SubLevel original, UUID id) {
        if (original != null || id == null || id.getLeastSignificantBits() != -1)
            return original;
        Ship ship = VSGameUtilsKt.getShipObjectWorld(level).getAllShips().getById(id.getMostSignificantBits());
        if (ship == null)
            return null;
        return SubLevelWrapper.get(level).getWrapSubLevel(ship);
    }
}
