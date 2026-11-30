package tess.vs.valkyriensable.mixins.duck.sable;

import org.valkyrienskies.core.api.bodies.properties.BodyTransform;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import java.util.function.Function;
import java.util.function.Supplier;

public interface Pose3dDuck {
    void setShip(Supplier<Ship> ship);
    Supplier<Ship> getShip();
    void setBodyTransformGetter(Function<Ship, BodyTransform> ship);
    Function<Ship, BodyTransform> getBodyTransformGetter();
    BodyTransform getBodyTransform();
}
