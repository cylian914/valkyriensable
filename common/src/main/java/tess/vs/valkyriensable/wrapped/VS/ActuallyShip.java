package tess.vs.valkyriensable.wrapped.VS;

import net.minecraft.world.level.Level;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.ValkyrienSkiesMod;
import org.valkyrienskies.mod.common.util.GameToPhysicsAdapter;
import tess.vs.valkyriensable.wrapped.Wrapped;

public interface ActuallyShip extends Wrapped {
    Ship getShip();
    Level getLevel();

    default GameToPhysicsAdapter getGTPA() {
        return ValkyrienSkiesMod.getOrCreateGTPA(ValkyrienSkies.getDimensionId(getLevel()));
    }
}
