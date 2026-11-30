package tess.vs.valkyriensable.mixins.mixin.sable;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.companion.math.BoundingBox3ic;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;
import tess.vs.valkyriensable.content.block.VeryOriginalSticker;
import tess.vs.valkyriensable.wrapped.Wrapped;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

@Mixin(SubLevelAssemblyHelper.class)
public class MixinSubLevelAssemblyHelper {
    @WrapMethod(method = "assembleBlocks")
    private static ServerSubLevel useVSAssemblyAnchorIsShip(ServerLevel level, BlockPos anchor, Iterable<BlockPos> blocks, BoundingBox3ic bounds, Operation<ServerSubLevel> original) {
        Set<BlockPos> b = new HashSet<>();
        AtomicBoolean useVS = new AtomicBoolean(false);
        AtomicBoolean dontUseVS = new AtomicBoolean(false);
        blocks.forEach((bp) -> {
            if (level.getBlockState(bp).getBlock() instanceof VeryOriginalSticker.VeryOriginalStickerVS)
                useVS.set(true);
            if (level.getBlockState(bp).getBlock() instanceof VeryOriginalSticker.VeryOriginalStickerSable)
                dontUseVS.set(true);
            b.add(bp);
        });
        if (!useVS.get()) {
            Ship anchorShip;
            if (!dontUseVS.get() && (anchorShip = ValkyrienSkies.getShipManagingBlock(level, anchor)) != null && !(anchorShip instanceof Wrapped)) {
                return (ServerSubLevel) level.getWrappedSublevel(ShipAssembler.assembleToShipFull(level, b, anchorShip.getTransform().getScaling().x(), anchor).getShip());
            }
            return original.call(level, anchor, blocks, bounds);
        }
        return (ServerSubLevel) level.getWrappedSublevel(ShipAssembler.assembleToShipFull(level, b, 1.0, anchor).getShip());
    }
}
