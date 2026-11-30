package tess.vs.valkyriensable.mixins.mixin.sable.minecraft.SubLevelWrapperManager;

import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import tess.vs.valkyriensable.wrapped.sable.wrapperManager.SubLevelWrapperManager;

@Mixin(Level.class)
public class MixinLevel implements SubLevelWrapperManager {

    //dummy implementation, should never be called normally
    @Override
    public @Nullable SubLevel getWrappedSublevel(long shipId) {
        return null;
    }
}
