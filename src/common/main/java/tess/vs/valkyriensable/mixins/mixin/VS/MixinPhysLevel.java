package tess.vs.valkyriensable.mixins.mixin.VS;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.impl.shadow.Ex;
import org.valkyrienskies.core.impl.shadow.PhysLevelImpl;
import org.valkyrienskies.core.impl.shadow.PhysicState;
import org.valkyrienskies.core.impl.shadow.ServerShipWorldImpl;
import org.valkyrienskies.physics_api.PhysicsWorldReference;
import tess.vs.valkyriensable.physicBridge.vs.SablePhysics;

@Mixin(PhysLevelImpl.class) //todo this crashes, find something better
public class MixinPhysLevel {
    @Mutable
    @Shadow
    @Final
    public PhysicsWorldReference physicEngine;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void useDummyImpl(String physicEngine, PhysicsWorldReference idTophysShipGetter, Function0 physState, PhysicState ex, Ex serverShipWorldImpl, ServerShipWorldImpl physShipGetter, Function1 physBodyGetter, Function1 par8, CallbackInfo ci) {
        this.physicEngine = new SablePhysics();
    }
}
