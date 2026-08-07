package tess.vs.valkyriensable.mixins.mixin.VS;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.common.entity.handling.AbstractShipyardEntityHandler;

@Mixin(AbstractShipyardEntityHandler.class)
public class MixinAbstractShipyardEntityHandler {

    @WrapMethod(method = "moveEntityFromWorldToShipyard(Lnet/minecraft/world/entity/Entity;Lorg/valkyrienskies/core/api/ships/Ship;DDD)V")
    private void dontExecuteIfAlreadyInShip(Entity entity, Ship ship, double entityX, double entityY, double entityZ, Operation<Void> original) {
        if (!ship.getChunkClaim().contains(entity.chunkPosition().x, entity.chunkPosition().z))
            original.call(entity, ship, entityX, entityY, entityZ);
    }
}
