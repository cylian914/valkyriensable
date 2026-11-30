package tess.vs.valkyriensable.mixins.mixin.sable.storage;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import dev.ryanhcode.sable.api.physics.mass.MassTracker;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.storage.serialization.SubLevelSerializer;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.core.api.ships.ServerShip;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

@Mixin(SubLevelSerializer.class)
public class MixinSubLevelSerializer {
    @WrapOperation(method = "serialize", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/sublevel/ServerSubLevel;getSelfMassTracker()Ldev/ryanhcode/sable/api/physics/mass/MassTracker;"))
    private static MassTracker a(ServerSubLevel instance, Operation<MassTracker> original, @Share("massFuckedUp") LocalRef<Vector3dc> massFuckedUp) {
        MassTracker m = original.call(instance);
        if (instance instanceof ActuallyShip ship && m.getCenterOfMass() == null) {
            massFuckedUp.set(((ServerShip)ship.getShip()).getInertiaData().getCenterOfMass());
        }
        return m;
    }

    @WrapOperation(method = "serialize", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/physics/mass/MassTracker;getCenterOfMass()Lorg/joml/Vector3dc;"))
    private static Vector3dc lessFuckUpShip(MassTracker instance, Operation<Vector3dc> original, @Share("massFuckedUp")LocalRef<Vector3dc> massFuckedUp) {
        if (massFuckedUp.get() != null)
            return massFuckedUp.get();
        return original.call(instance);
    }
}
