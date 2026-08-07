package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;

@Mixin(Pose3dc.class)
public interface MixinPose3dc {

    @WrapMethod(method = "transformPosition(Lorg/joml/Vector3dc;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;")
    default Vector3d shipToWorld(Vector3dc local, Vector3d dest, Operation<Vector3d> original) {
        if (((Pose3dDuck)this).getShip() == null)
            return original.call(local, dest);
        if (!((Pose3dDuck)this).getShip().getChunkClaim().contains(
                SectionPos.blockToSectionCoord(Mth.floor(local.x())),
                SectionPos.blockToSectionCoord(Mth.floor(local.z()))
        ))
            return dest.set(local);
        return ((Pose3dDuck)this).getShip().getShipToWorld().transformPosition(local, dest);
    }

    @WrapMethod(method = "transformPositionInverse(Lorg/joml/Vector3dc;Lorg/joml/Vector3d;)Lorg/joml/Vector3d;")
    default Vector3d worldToShip(Vector3dc global, Vector3d dest, Operation<Vector3d> original) {
        if (((Pose3dDuck)this).getShip() == null)
            return original.call(global, dest);
        if (((Pose3dDuck)this).getShip().getChunkClaim().contains(
                SectionPos.blockToSectionCoord(Mth.floor(global.x())),
                SectionPos.blockToSectionCoord(Mth.floor(global.z()))
        ))
            return dest.set(global);
        return ((Pose3dDuck)this).getShip().getWorldToShip().transformPosition(global, dest);
    }
}
