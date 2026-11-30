package tess.vs.valkyriensable.wrapped.VS;

import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.util.GameToPhysicsAdapter;
import tess.vs.valkyriensable.wrapped.Wrapped;

import java.util.function.Supplier;

public interface ActuallyShip extends Wrapped {
    @Nullable
    Ship getShip();
    long getShipId();
    Level getLevel();

    default GameToPhysicsAdapter getGTPA() {
        return ValkyrienSkiesMod.getOrCreateGTPA(ValkyrienSkies.getDimensionId(getLevel()));
    }
}
