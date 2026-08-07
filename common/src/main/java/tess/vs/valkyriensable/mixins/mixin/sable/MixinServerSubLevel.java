package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tess.vs.valkyriensable.mixins.duck.sable.Pose3dDuck;

@Mixin(ServerSubLevel.class)
public class MixinServerSubLevel {

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE",
        target = "Ldev/ryanhcode/sable/sublevel/system/SubLevelPhysicsSystem;getNextRuntimeID()I"))
    private int dontShareVSSubLevelToEngine(SubLevelPhysicsSystem instance, Operation<Integer> original, final ServerLevel level, final int plotX, final int plotY, final Pose3d pose) {
        if (Pose3dDuck.class.cast(pose).getShip() != null)
            return -1;
        return original.call(instance);
    }
}
