package tess.vs.valkyriensable;


import net.minecraft.network.protocol.common.custom.NeighborUpdatesDebugPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.valkyrienskies.core.api.ships.ServerShip;
import tess.vs.valkyriensable.mixins.mixinSquared.VaSaMixinBehavior;

@Mod(Constants.MOD_ID)
public class ValkyrienSableForge {

    public ValkyrienSableForge(IEventBus eventBus) {

        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        ValkyrienSable.init();

    }

    static {
        VaSaMixinBehavior.removeMixinMethod("dev.ryanhcode.sable.neoforge.mixin.block_entity_visible.LevelRendererMixin",
                "isBlockEntityRendererVisible");
    }
}