package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.companion.math.Pose3d;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;

@Mixin(Pose3d.class)
public class MixinPose3d implements Pose3dDuck {
    @Unique
    private Ship ship = null;

    @Override
    public void setShip(Ship ship) {
        this.ship = ship;
    }

    @Override
    public Ship getShip() {
        return ship;
    }

    @WrapMethod(method = "position()Lorg/joml/Vector3d;")
    private Vector3d returnShipPos(Operation<Vector3d> original) {
        if (ship == null)
            return original.call();
        return (Vector3d) (ship instanceof ClientShip cs?cs.getRenderTransform():ship.getTransform()).getPositionInWorld();
    }

    @WrapMethod(method = "orientation()Lorg/joml/Quaterniond;")
    private Quaterniond returnShipRot(Operation<Quaterniond> original) {
        if (ship == null)
            return original.call();
        return new Quaterniond((ship instanceof ClientShip cs?cs.getRenderTransform():ship.getTransform()).getShipToWorldRotation());
    }

    @WrapMethod(method = "rotationPoint()Lorg/joml/Vector3d;")
    private Vector3d returnRotationPoint(Operation<Vector3d> original) {
        if (ship == null)
            return original.call();
        return new Vector3d((ship instanceof ClientShip cs?cs.getRenderTransform():ship.getTransform()).getPositionInModel());
    }

    @WrapMethod(method = "scale()Lorg/joml/Vector3d;")
    private Vector3d returnShipScale(Operation<Vector3d> original) {
        if (ship == null)
            return original.call();
        return new Vector3d((ship instanceof ClientShip cs?cs.getRenderTransform():ship.getTransform()).getShipToWorldScaling());
    }

}
