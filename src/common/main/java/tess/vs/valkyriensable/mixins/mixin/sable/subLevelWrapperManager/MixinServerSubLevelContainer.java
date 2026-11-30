package tess.vs.valkyriensable.mixins.mixin.sable.subLevelWrapperManager;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collection;
import java.util.Set;

@Mixin(ServerSubLevelContainer.class)
public abstract class MixinServerSubLevelContainer extends MixinSubLevelContainer {

    @ModifyReturnValue(method = "collectForceLoadedSubLevels", at = @At("RETURN"))
    private Collection<ServerSubLevel> addVSShipToForceLoad(Collection<ServerSubLevel> original) {
        if (getAllWrappedSublevel() == null || getAllWrappedSublevel().isEmpty())
            return original;
        Set<ServerSubLevel> set;
        if (original instanceof Set<ServerSubLevel>)
            set =  (Set<ServerSubLevel>) original;
        else
            set = new ObjectOpenHashSet<>();
        set.addAll((Collection<? extends ServerSubLevel>) getAllWrappedSublevel());
        return original;
    }
}
