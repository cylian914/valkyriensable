package tess.vs.valkyriensable.mixins.mixin.sable.mixin2.replaceRyanhStupidMixin;

import com.bawnorton.mixinsquared.TargetHandler;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.ActiveSableCompanion;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import dev.ryanhcode.sable.companion.math.JOMLConversion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.mixinterface.clip_overwrite.ClipContextExtension;
import dev.ryanhcode.sable.mixinterface.clip_overwrite.LevelPoseProviderExtension;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.joml.Vector3dc;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

@Debug(export = true)
@Mixin(value = BlockGetter.class, priority = 1110)
public interface BlockGetterMixin {

    /*@TargetHandler(
            mixin = "dev.ryanhcode.sable.mixin.clip_overwrite.BlockGetterMixin",
            name = "clip",
            prefix = "wrapMethod"
    )
    @WrapOperation(method = "@MixinSquared:Handler", at = @At(value = "NEW", target = "(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/level/ClipContext$Block;Lnet/minecraft/world/level/ClipContext$Fluid;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/level/ClipContext;"))
    default ClipContext reuseContext(Vec3 from, Vec3 to, ClipContext.Block block, ClipContext.Fluid fluid, CollisionContext collisionCtx, Operation<ClipContext> original, @Local(argsOnly = true) ClipContext clipCtx) {
        ((ClipContextAccesor)clipCtx).setFrom(from);
        ((ClipContextAccesor)clipCtx).setTo(to);
        return clipCtx;
    }*/

   /* @WrapMethod(method = "clip")
    default BlockHitResult ClipIncludeSubLevel(ClipContext clipContext, Operation<BlockHitResult> original) {
        if (!(((Object)this) instanceof final Level level) || (clipContext instanceof final ClipContextExtension extension && extension.sable$doNotProject())) {
            return original.call(clipContext);
        }

        final SubLevel ignoredSubLevel = clipContext instanceof final ClipContextExtension extension ?
                extension.sable$getIgnoredSubLevel() : null;

        final Predicate<SubLevel> subLevelIgnoring = clipContext instanceof final ClipContextExtension extension ?
                extension.sable$getSubLevelIgnoring() : null;

        final ActiveSableCompanion helper = Sable.HELPER;

        final SubLevel fromSubLevel = helper.getContaining(level, clipContext.getFrom());
        if (fromSubLevel != null) {
            Pose3dc pose = fromSubLevel.logicalPose();

            if (level instanceof final LevelPoseProviderExtension extension) {
                pose = extension.sable$getPose(fromSubLevel);
            }

            final Vector3dc from = pose.transformPosition(JOMLConversion.toJOML(clipContext.getFrom()));
            ((ClipContextAccesor)clipContext).setFrom(JOMLConversion.toMojang(from));
        }

        final SubLevel toSubLevel = helper.getContaining(level, clipContext.getTo());
        if (toSubLevel != null) {
            Pose3dc pose = toSubLevel.logicalPose();

            if (level instanceof final LevelPoseProviderExtension extension) {
                pose = extension.sable$getPose(toSubLevel);
            }

            final Vector3dc to = pose.transformPosition(JOMLConversion.toJOML(clipContext.getTo()));
            ((ClipContextAccesor)clipContext).setTo(JOMLConversion.toMojang(to));
        }

        BlockHitResult minResult;
        double minDistance = Double.MAX_VALUE;

        if (clipContext instanceof final ClipContextExtension extension && extension.sable$isIgnoreMainLevel()) {
            final Vec3 diff = clipContext.getFrom().subtract(clipContext.getTo());
            minResult = BlockHitResult.miss(clipContext.getTo(), Direction.getNearest(diff.x, diff.y, diff.z), BlockPos.containing(clipContext.getTo()));
        } else {
            minResult = original.call(clipContext);
            minDistance = minResult.getLocation().distanceTo(clipContext.getFrom());
        }


        final BoundingBox3d bounds = new BoundingBox3d(clipContext.getFrom(), clipContext.getTo());
        final Iterable<SubLevel> subLevels = helper.getAllIntersecting(level, bounds);

        for (final SubLevel subLevel : subLevels) {
            if (subLevel == ignoredSubLevel || (subLevelIgnoring != null && subLevelIgnoring.test(subLevel))) {
                continue; // skip the data we are ignoring
            }

            // Do the raycast within the data
            Pose3dc pose = subLevel.logicalPose();

            if (level instanceof final LevelPoseProviderExtension extension) {
                pose = extension.sable$getPose(subLevel);
            }

            Vec3 originalFrom = clipContext.getFrom();
            Vec3 originalTo = clipContext.getTo();

            final Vector3dc from = pose.transformPositionInverse(JOMLConversion.toJOML(originalFrom));
            final Vector3dc to = pose.transformPositionInverse(JOMLConversion.toJOML(originalTo));

            if (helper.getContaining(level, from) != subLevel)
                continue; // we projected the ray inward, but the start is not in the plot. something is weird.


            ((ClipContextAccesor)clipContext).setFrom(JOMLConversion.toMojang(from));
            ((ClipContextAccesor)clipContext).setTo(JOMLConversion.toMojang(to));
            final BlockHitResult subResult = original.call(clipContext);
            final double distance = subResult.getLocation().distanceTo(clipContext.getFrom());
            ((ClipContextAccesor)clipContext).setFrom(originalFrom);
            ((ClipContextAccesor)clipContext).setTo(originalTo);

            if ((distance < minDistance || minResult.getType() == HitResult.Type.MISS) && subResult.getType() != HitResult.Type.MISS) {
                minResult = subResult;
                minDistance = distance;
            }
        }

        return minResult;
    }*/
}
