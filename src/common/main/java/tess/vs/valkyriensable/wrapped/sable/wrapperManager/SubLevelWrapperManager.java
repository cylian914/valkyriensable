package tess.vs.valkyriensable.wrapped.sable.wrapperManager;

import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.world.level.Level;
import org.valkyrienskies.core.api.ships.Ship;
import org.jetbrains.annotations.Nullable;
import org.valkyrienskies.core.api.world.ShipWorld;
import org.valkyrienskies.mod.common.IShipObjectWorldProvider;

import java.util.Iterator;
import java.util.List;

public interface SubLevelWrapperManager {
    @Nullable
    static SubLevelWrapperManager getWrappedSublevel(Level level) {
        if (level instanceof SubLevelWrapperManager swm)
            return swm;
        return null;
    }

    @Nullable
    default SubLevel getWrappedSublevel(long shipId) {
        return null;
    }

    @Nullable
    default List<? extends SubLevel> getAllWrappedSublevel() {
        return null;
    }

    @Nullable
    default SubLevel getWrappedSublevel(Ship ship) {
        if (ship == null)
            return null;
        return getWrappedSublevel(ship.getId());
    }
}
