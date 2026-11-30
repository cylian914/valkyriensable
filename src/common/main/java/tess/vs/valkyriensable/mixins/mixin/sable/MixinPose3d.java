package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.companion.math.Pose3d;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.*;
import org.valkyrienskies.core.api.bodies.properties.BodyTransform;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;

import java.util.function.Function;
import java.util.function.Supplier;

@Mixin(Pose3d.class)
public class MixinPose3d implements Pose3dDuck {
    @Mutable
    @Shadow
    @Final
    private Vector3d position;
    @Mutable
    @Shadow
    @Final
    private Quaterniond orientation;
    @Mutable
    @Shadow
    @Final
    private Vector3d rotationPoint;
    @Mutable
    @Shadow
    @Final
    private Vector3d scale;
    @Unique
    private Supplier<Ship> shipGetter = () -> null;
    @Unique
    private Function<Ship, BodyTransform> bodyTransformGetter = Ship::getTransform;

    @Override
    public void setShip(Supplier<Ship> ship) {
        this.shipGetter = ship;
    }

    @Override
    public Supplier<Ship> getShip() {
        return shipGetter;
    }

    @Override
    public void setBodyTransformGetter(Function<Ship, BodyTransform> ship) {
        this.bodyTransformGetter = ship;
    }

    public Function<Ship, BodyTransform> getBodyTransformGetter() {
        return bodyTransformGetter;
    }

    @Override
    public BodyTransform getBodyTransform() {
        Ship ship = shipGetter.get();
        if (ship == null)
            return null;
        return bodyTransformGetter.apply(ship);
    }

    @WrapMethod(method = "position()Lorg/joml/Vector3d;")
    private Vector3d returnShipPos(Operation<Vector3d> original) {
        BodyTransform ship = getBodyTransform();
        if (ship == null)
            return original.call();
        return position = (Vector3d) ship.getPosition();
    }

    @WrapMethod(method = "orientation()Lorg/joml/Quaterniond;")
    private Quaterniond returnShipRot(Operation<Quaterniond> original) {
        BodyTransform ship = getBodyTransform();
        if (ship == null)
            return original.call();
        return orientation = new Quaterniond(ship.getRotation());
    }

    @WrapMethod(method = "rotationPoint()Lorg/joml/Vector3d;")
    private Vector3d returnRotationPoint(Operation<Vector3d> original) {
        BodyTransform ship = getBodyTransform();
        if (ship == null)
            return original.call();
        return rotationPoint = new Vector3d(ship.getPositionInModel());
    }

    @WrapMethod(method = "scale()Lorg/joml/Vector3d;")
    private Vector3d returnShipScale(Operation<Vector3d> original) {
        BodyTransform ship = getBodyTransform();
        if (ship == null)
            return original.call();
        return scale = new Vector3d(ship.getScaling());
    }
}
