package tess.vs.valkyriensable.mixins.mixin.sable.storage;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.system.ticket.PhysicsChunkTicketManager;
import net.minecraft.server.level.DistanceManager;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.UUID;

@Mixin(PhysicsChunkTicketManager.class)
public class MixinPhysicsChunkTicketManager {
    @WrapMethod(method = "inhabitChunk")
    private void cancelIfWrapped(ServerLevel par1, DistanceManager par2, UUID par3, long par4, long par5, int par6, int par7, Operation<Void> original) {
        if (par3.getLeastSignificantBits() == -1)
            return;
        original.call(par1, par2, par3, par4, par5, par6, par7);
    }
}
