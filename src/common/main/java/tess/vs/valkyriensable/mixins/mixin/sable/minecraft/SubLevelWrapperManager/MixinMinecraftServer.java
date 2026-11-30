package tess.vs.valkyriensable.mixins.mixin.sable.minecraft.SubLevelWrapperManager;

import dev.ryanhcode.sable.sublevel.SubLevel;
import it.unimi.dsi.fastutil.Function;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.valkyrienskies.core.api.bodies.properties.BodyKinematics;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.impl.game.ships.ShipData;
import org.valkyrienskies.core.internal.world.VsiServerShipWorld;
import org.valkyrienskies.mod.common.VSGameUtilsKt;
import tess.vs.valkyriensable.util.Long2ObjectOpenHashMapListView;
import tess.vs.valkyriensable.wrapped.sable.VSServerSubLevel;
import tess.vs.valkyriensable.wrapped.sable.wrapperManager.SubLevelWrapperManager;

import java.util.Iterator;
import java.util.List;

@Mixin(value = MinecraftServer.class, priority = 1005)
public class MixinMinecraftServer implements SubLevelWrapperManager {
    @Unique
    Long2ObjectOpenHashMap<VSServerSubLevel> sublevelWrapper = new Long2ObjectOpenHashMap<>();
    @Unique
    Long2ObjectOpenHashMapListView<VSServerSubLevel> sublevelWrapperListView = new Long2ObjectOpenHashMapListView<>(sublevelWrapper);


    @Dynamic
    @Shadow
    private VsiServerShipWorld shipWorld;

    @Override
    public @Nullable SubLevel getWrappedSublevel(long shipId) {
        VSServerSubLevel sb = sublevelWrapper.get(shipId);
        if (sb != null)
            return sb;
        ServerShip ship = shipWorld.getAllShips().getById(shipId);
        if (ship == null)
            throw new RuntimeException("No ship wth this id???");
        sb = new VSServerSubLevel(
                VSGameUtilsKt.getLevelFromDimensionId((MinecraftServer) (Object) this, ship.getChunkClaimDimension()),
                ship
        );
        sublevelWrapper.put(shipId, sb);
        sb.allocateInSublevelContainer();
        return sb;
    }

    @Override
    public @Nullable List<VSServerSubLevel> getAllWrappedSublevel() {
        return sublevelWrapperListView;
    }
}
