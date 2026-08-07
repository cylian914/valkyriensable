package tess.vs.valkyriensable.wrapped.sable;

import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.Ship;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SubLevelWrapper {
    private static Map<Level, SubLevelWrapper> wrapperInstance = new ConcurrentHashMap<>();

    public Level level;
    public Map<Ship, SubLevel> wrappedShipList = new ConcurrentHashMap<>();
    public boolean dirty = true;

    public static SubLevelWrapper get(Level level) {
        return wrapperInstance.computeIfAbsent(level, SubLevelWrapper::new);
    }

    public SubLevelWrapper(Level level) {
        this.level = level;
    }

    public SubLevel getWrapSubLevel(Ship ship) {
        return wrappedShipList.computeIfAbsent(ship,
                (ship1) -> {
                    dirty = true;
                    return ship1 instanceof ClientShip cship ?
                            new VSClientSubLevel(level, cship) :
                            new VSServerSubLevel((ServerLevel) level, (ServerShip) ship1);
                }
        );
    }

    public void setDirty(boolean dirty) {
        this.dirty = dirty;
    }

    public boolean getDirty() {
        return dirty;
    }
}
