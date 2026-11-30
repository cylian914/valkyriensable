package tess.vs.valkyriensable.neoforge;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import tess.vs.valkyriensable.Constants;
import tess.vs.valkyriensable.ValkyrienSable;
import tess.vs.valkyriensable.mixins.mixinSquared.VaSaMixinBehavior;
import tess.vs.valkyriensable.wrapped.VS.SableActiveChunkSet;

@Mod(Constants.MOD_ID)
public class ValkyrienSableForge {

    public static IEventBus modEventBus;

    public ValkyrienSableForge(IEventBus modEventBus, Dist veryUsefulDist) {
        ValkyrienSableForge.modEventBus = modEventBus;
        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        ValkyrienSable.init();
        new SableActiveChunkSet(new LongOpenHashSet());
    }

    static {
        VaSaMixinBehavior.removeMixinMethod("dev.ryanhcode.sable.neoforge.mixin.block_entity_visible.LevelRendererMixin",
                "isBlockEntityRendererVisible");
    }
}