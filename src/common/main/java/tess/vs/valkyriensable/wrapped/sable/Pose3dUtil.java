package tess.vs.valkyriensable.wrapped.sable;

import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import net.minecraft.world.level.Level;
import org.valkyrienskies.core.api.bodies.properties.BodyTransform;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.IShipObjectWorldClientProvider;
import org.valkyrienskies.mod.common.IShipObjectWorldProvider;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import java.util.function.Supplier;

public class Pose3dUtil {
    public static Supplier<Ship> shipGetterFromId(Level level, long shipId) {
        return () -> ((IShipObjectWorldProvider)level).getShipObjectWorld().getAllShips().getById(shipId);
    }

    public static Pose3d newShipPose(Level level, long shipid) {
        return newShipPose(shipGetterFromId(level, shipid));
    }

    public static Pose3d newShipPoseClient(Level level, long shipid) {
        Pose3d p = newShipPose(level, shipid);
        setUseRenderTransform(p);
        return p;
    }

    public static void setUseRenderTransform(Pose3d pose3d) {
        ((Pose3dDuck)(Object)pose3d).setBodyTransformGetter((s) -> ((ClientShip)s).getRenderTransform());
    }

    public static Pose3d newShipPose(Supplier<Ship> ship) {
        return setShip(new Pose3d(), ship);
    }

    public static Pose3d setShip(Pose3d pos, Supplier<Ship> ship) {
        Pose3dDuck.class.cast(pos).setShip(ship);
        return pos;
    }

    public static Ship getShip(Pose3dc pos) {
        return Pose3dDuck.class.cast(pos).getShip().get();
    }
}
