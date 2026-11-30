package tess.vs.valkyriensable.neoforge.mixins.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.eriksonn.aeronautics.api.levitite_blend_crystallization.LevititeClientCatalyzerHandler;
import dev.eriksonn.aeronautics.content.blocks.propeller.behaviour.PropellerActorBehaviour;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.mod.common.IShipObjectWorldProvider;
import tess.vs.valkyriensable.mixins.duck.sable.SubLevelContainerDuck;
import tess.vs.valkyriensable.wrapped.sable.wrapperManager.SubLevelWrapperManager;

@Mixin(PropellerActorBehaviour.class)
public abstract class a implements SubLevelWrapperManager, IShipObjectWorldProvider, SubLevelContainerDuck {

}
