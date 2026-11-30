package tess.vs.valkyriensable.neoforge.mixins.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import dev.ryanhcode.sable.command.SableAssembleCommands;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;
import org.valkyrienskies.mod.common.command.commands.PerfTestCommand;
import tess.vs.valkyriensable.wrapped.VS.DummyServerShip;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static net.minecraft.commands.Commands.literal;

@Mixin(PerfTestCommand.class)
public class MixinPerfTest {
    @WrapOperation(method = "register", at = @At(value = "INVOKE", target = "Lcom/mojang/brigadier/builder/RequiredArgumentBuilder;executes(Lcom/mojang/brigadier/Command;)Lcom/mojang/brigadier/builder/ArgumentBuilder;"))
    private ArgumentBuilder addSableArgument(RequiredArgumentBuilder instance, Command command, Operation<ArgumentBuilder> original) {
        instance.then(literal("sable").executes(command));
        return original.call(instance, command);
    }

    @WrapMethod(method = "register$lambda$2")
    private static int useSableAssembly(CommandContext ctx, Operation<Integer> original, @Share("useSable") LocalBooleanRef useSable) {
        useSable.set(ctx.getInput().endsWith("sable"));
        return original.call(ctx);
    }

    @WrapOperation(method = "register$lambda$2", at = @At(value = "INVOKE", target = "Lorg/valkyrienskies/mod/common/assembly/ShipAssembler;batchAssembleToShips(Lnet/minecraft/server/level/ServerLevel;Ljava/util/List;D)Ljava/util/List;"))
    private static List<ShipAssembler.AssembleContext> useSableForAssembly(ServerLevel serverLevel, List<? extends Set<? extends BlockPos>> sets, double v, Operation<List<ShipAssembler.AssembleContext>> original, @Share("useSable") LocalBooleanRef useSable) {
        if (!useSable.get())
            return original.call(serverLevel, sets, v);
        return sets.stream().map((blocks) -> {
            BlockPos anchor = blocks.stream().findFirst().get();
            final BoundingBox3i bounds = new BoundingBox3i(anchor.getX(), anchor.getY(), anchor.getZ(), anchor.getX() + 1, anchor.getY() + 1, anchor.getZ() + 1);
            bounds.set(
                    bounds.minX - 1,
                    bounds.minY - 1,
                    bounds.minZ - 1,
                    bounds.maxX + 1,
                    bounds.maxY + 1,
                    bounds.maxZ + 1
            );
            SubLevelAssemblyHelper.assembleBlocks(serverLevel, anchor, (Iterable<BlockPos>)blocks, bounds);
            return new ShipAssembler.AssembleContext(new DummyServerShip(), new Vector3d(), new Vector3d());
        }).toList();
    }
}
