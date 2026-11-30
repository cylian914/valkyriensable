package tess.vs.valkyriensable.mixins.mixin.sable.minecraft.SubLevelWrapperManager;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.storage.SubLevelRemovalReason;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.internal.world.VsiClientShipWorld;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import tess.vs.valkyriensable.util.Long2ObjectOpenHashMapListView;
import tess.vs.valkyriensable.wrapped.sable.VSClientSubLevel;
import tess.vs.valkyriensable.wrapped.sable.wrapperManager.SubLevelWrapperManager;

import java.util.Iterator;
import java.util.List;

@Mixin(value = Minecraft.class, priority = 1005)
public class MixinMinecraft implements SubLevelWrapperManager {
    @Unique
    Long2ObjectOpenHashMap<VSClientSubLevel> sublevelWrapper = new Long2ObjectOpenHashMap<>();
    @Unique
    Long2ObjectOpenHashMapListView<VSClientSubLevel> sublevelWrapperListView = new Long2ObjectOpenHashMapListView<>(sublevelWrapper);

    @Dynamic
    @Shadow
    private VsiClientShipWorld shipObjectWorld = null;

    @Shadow
    @Nullable
    public ClientLevel level;

    @Override
    public @Nullable ClientSubLevel getWrappedSublevel(long shipId) {
        VSClientSubLevel sb =  sublevelWrapper.get(shipId);
        if (sb != null)
            return sb;
        ClientShip ship = shipObjectWorld.getAllShips().getById(shipId);
        if (ship == null)
            return null;
        sb = new VSClientSubLevel(this.level, ship);
        sublevelWrapper.put(shipId, sb);
        sb.allocateInSublevelContainer();
        return sb;
    }

    @Override
    public List<VSClientSubLevel> getAllWrappedSublevel() {
        return sublevelWrapperListView;
    }

    @Dynamic
    @Inject(method = "deleteShipObjectWorldClient", at = @At(value = "INVOKE", target = "Lorg/valkyrienskies/core/internal/world/VsiClientShipWorld;destroyWorld()V"))
    private void onShipObjectCreation(CallbackInfo cbi) {
        sublevelWrapper.clear();
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void addVSEventListener(CallbackInfo ci) {
        ValkyrienSkies.api().getShipLoadEventClient().on((e, reg) -> {
            this.getWrappedSublevel(e.getShip());
        });
        ValkyrienSkies.api().getShipUnloadEventClient().on((e, reg) -> {
            SubLevel sb = sublevelWrapper.get(e.getShip().getId());
            SubLevelContainer.getContainer(sb.getLevel()).removeSubLevel(sb, SubLevelRemovalReason.REMOVED);
            sublevelWrapper.remove(e.getShip().getId());
        });
    }
}
