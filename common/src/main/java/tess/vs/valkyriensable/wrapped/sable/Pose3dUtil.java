package tess.vs.valkyriensable.wrapped.sable;

import dev.ryanhcode.sable.companion.math.Pose3d;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;

public class Pose3dUtil {
    public static Pose3d newShipPose(Ship ship) {
        return setShip(new Pose3d(), ship);
    }

    public static Pose3d setShip(Pose3d pos, Ship ship) {
        Pose3dDuck.class.cast(pos).setShip(ship);
        return pos;
    }
}
