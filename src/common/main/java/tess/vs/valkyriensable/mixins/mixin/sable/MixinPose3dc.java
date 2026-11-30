package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.valkyrienskies.core.api.bodies.properties.BodyTransform;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

@Mixin(Pose3dc.class)
public interface MixinPose3dc {

    @WrapMethod(method = "transformPosition(Lorg/joml/Vector3dc;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;")
    default Vector3d shipToWorld(Vector3dc local, Vector3d dest, Operation<Vector3d> original) {
        Ship ship = ((Pose3dDuck)this).getShip().get();
        if (ship == null)
            return original.call(local, dest);
        return ((Pose3dDuck)this).getBodyTransformGetter().apply(ship).getToWorld().transformPosition(local, dest);
    }

    @WrapMethod(method = "transformPositionInverse(Lorg/joml/Vector3dc;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;")
    default Vector3d worldToShip(Vector3dc global, Vector3d dest, Operation<Vector3d> original) {
        Ship ship = ((Pose3dDuck)this).getShip().get();
        if (ship == null)
            return original.call(global, dest);
        return ((Pose3dDuck)this).getBodyTransformGetter().apply(ship).getToModel().transformPosition(global, dest);
    }
}
