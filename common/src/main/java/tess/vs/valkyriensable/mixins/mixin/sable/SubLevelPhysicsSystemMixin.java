package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import tess.vs.valkyriensable.mixins.duck.sable.SubLevelContainerDuck;

import java.util.List;

@Mixin(SubLevelPhysicsSystem.class)
public class SubLevelPhysicsSystemMixin {

    @WrapOperation(method = {"tick", "tickPipelinePhysics"}, at = @At(value = "INVOKE",
            target = "Ldev/ryanhcode/sable/api/sublevel/ServerSubLevelContainer;getAllSubLevels()Ljava/util/List;"))
    private List<ServerSubLevel> addShipedSubLevel(ServerSubLevelContainer instance, Operation<List<ServerSubLevel>> original) {
        if (instance instanceof SubLevelContainerDuck d)
            return (List<ServerSubLevel>) d.getAllSubLevelsIncludingShips();
        return original.call(instance);
    }
}
