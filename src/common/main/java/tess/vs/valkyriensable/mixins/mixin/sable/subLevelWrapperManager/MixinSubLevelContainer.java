package tess.vs.valkyriensable.mixins.mixin.sable.subLevelWrapperManager;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.storage.SubLevelRemovalReason;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.api.ships.properties.ChunkClaim;
import org.valkyrienskies.core.api.world.ShipWorld;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.IShipObjectWorldProvider;
import tess.vs.valkyriensable.mixins.duck.sable.SubLevelContainerDuck;
import tess.vs.valkyriensable.wrapped.Wrapped;
import tess.vs.valkyriensable.wrapped.sable.Pose3dUtil;
import tess.vs.valkyriensable.wrapped.sable.WrappedSublevel;
import tess.vs.valkyriensable.wrapped.sable.wrapperManager.SubLevelWrapperManager;

import java.util.BitSet;
import java.util.List;
import java.util.UUID;

@Debug(export = true)
@Mixin(SubLevelContainer.class)
public abstract class MixinSubLevelContainer implements SubLevelWrapperManager, IShipObjectWorldProvider, SubLevelContainerDuck {
    @Shadow @Final private Level level;

    @Shadow
    @Final
    @Mutable
    protected List<SubLevel> allSubLevels;

    @Shadow
    @Final
    private int logPlotSize;
    @Shadow
    @Final
    private int logSideLength;
    @Shadow
    @Final
    private int originX;
    @Shadow
    @Final
    private int originZ;
    @Shadow
    @Final
    protected SubLevel[] subLevels;
    @Unique
    protected List<SubLevel> sublevelWithoutShip = new ReferenceArrayList<>();

    @Override
    public List<? extends SubLevel> getSublevelWithoutShip() {
        return sublevelWithoutShip;
    }

    @Unique
    private int shipyardToPlotSize;

    @Override
    public int getShipyardToContainerSize() {
        return shipyardToPlotSize;
    }

    @Override
    public @Nullable ShipWorld getShipObjectWorld() {
        return ((IShipObjectWorldProvider)level).getShipObjectWorld();
    }

    @Override
    public @Nullable SubLevel getWrappedSublevel(long shipId) {
        return level.getWrappedSublevel(shipId);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    protected void swapSublevelListForOurs(CallbackInfo ci) {
        /*this.originalSublevelsList = allSubLevels;
        this.allSubLevels = new JointReferenceArrayList<>(
                new WrapListWithChecked<>((v) -> (!(v instanceof Wrapped)), originalSublevelsList),
                new WrapListWithChecked<>((v) -> (v instanceof ActuallyShip), level.getAllWrappedSublevel())
        );*/
        this.shipyardToPlotSize = Math.ceilDiv(ChunkClaim.DIAMETER, 1 << logPlotSize);
    }

    @WrapOperation(method = "allocateSubLevel", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;createSubLevel(IILdev/ryanhcode/sable/companion/math/Pose3d;Ljava/util/UUID;)Ldev/ryanhcode/sable/sublevel/SubLevel;"))
    private SubLevel returnVSShip(SubLevelContainer instance, int i, int j, Pose3d pose3d, UUID uuid, Operation<SubLevel> original) {
        Ship ship = Pose3dUtil.getShip(pose3d);
        if (ship == null)
            return original.call(instance, i, j, pose3d, uuid);
        return getWrappedSublevel(ship);
    }

    @Definition(id = "subLevels", field = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;subLevels:[Ldev/ryanhcode/sable/sublevel/SubLevel;")
    @Expression("this.subLevels[?] = ?")
    @WrapOperation(method = "allocateSubLevel", at = @At("MIXINEXTRAS:EXPRESSION"))
    private void fillOtherIndex(SubLevel[] array, int index, SubLevel value, Operation<Void> original) {
        if (value instanceof Wrapped)
            return;
        original.call(array, index, value);
    }

    @WrapOperation(method = "allocateSubLevel", at = @At(value = "INVOKE", target = "Ljava/util/BitSet;set(I)V"))
    private void fillOtherIndex(BitSet instance, int bitIndex, Operation<Void> original, @Local SubLevel sb) {
        if (sb instanceof Wrapped)
            return;
        original.call(instance, bitIndex);
    }

    @Definition(id = "allSubLevels", field = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;allSubLevels:Ljava/util/List;")
    @Definition(id = "add", method = "Ljava/util/List;add(Ljava/lang/Object;)Z")
    @Expression("this.allSubLevels.add(?)")
    @WrapOperation(method = "*", at = @At("MIXINEXTRAS:EXPRESSION"))
    private <E> boolean addNormalSubToTheOtherList(List<E> instance, E e, Operation<Boolean> original) {
        if (!(e instanceof Wrapped))
            sublevelWithoutShip.add((SubLevel) e);
        return original.call(instance, e);
    }

    @Definition(id = "allSubLevels", field = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;allSubLevels:Ljava/util/List;")
    @Definition(id = "remove", method = "Ljava/util/List;remove(Ljava/lang/Object;)Z")
    @Expression("this.allSubLevels.remove(?)")
    @WrapOperation(method = "*", at = @At("MIXINEXTRAS:EXPRESSION"))
    private <E> boolean removeNormalSubToTheOtherList(List<E> instance, E e, Operation<Boolean> original) {
        sublevelWithoutShip.remove((SubLevel) e);
        return original.call(instance, e);
    }

    @Expression("? < 0")
    @WrapOperation(method = {"getSubLevel(II)Ldev/ryanhcode/sable/sublevel/SubLevel;", "getLocalPlot", "allocateSubLevel"}, at = @At(value = "MIXINEXTRAS:EXPRESSION"), require = 2)
    private boolean removeXAndZInferior0Check(int left, int right, Operation<Boolean> original) {
        return false;
    }

    @Definition(id = "logSideLength", field = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;logSideLength:I")
    @Expression("? >= (1 << this.logSideLength)")
    @WrapOperation(method = {"getSubLevel(II)Ldev/ryanhcode/sable/sublevel/SubLevel;", "getLocalPlot", "allocateSubLevel"}, at = @At(value = "MIXINEXTRAS:EXPRESSION"), require = 2)
    private boolean removeXAndZSuperiorOrAboveToPlotLength(int left, int right, Operation<Boolean> original) {
        return false;
    }

    @Definition(id = "subLevels", field = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;subLevels:[Ldev/ryanhcode/sable/sublevel/SubLevel;")
    @Expression("this.subLevels[?]")
    @WrapOperation(method = {"getSubLevel(II)Ldev/ryanhcode/sable/sublevel/SubLevel;", "getLocalPlot"}, at = @At("MIXINEXTRAS:EXPRESSION"), require = 0)
    private SubLevel returnVSSublevel(SubLevel[] array, int index, Operation<SubLevel> original, int x, int z) {
        if (x < 0 || x >= (1 << this.logSideLength) || z < 0 || z >= (1 << this.logSideLength)) {
            final int x2 = x + originX;
            final int z2 = z + originZ;
            Ship s = getShipObjectWorld().getAllShips()
                    .getByChunkPos(x2 << this.logPlotSize, z2 << this.logPlotSize, ValkyrienSkies.getDimensionId(level));
            if (s == null) {
                SubLevel sb = this.allSubLevels.stream().filter((sb2) -> {
                    ChunkPos plotpos = sb2.getPlot().plotPos;
                    return plotpos.x == x2 && plotpos.z == z2;
                }).findAny().orElse(null);
                if (sb != null)
                    //if a ship is on sable side but not VS side it mean it got deleted
                    sb.markRemoved();
                return sb;
            }
            return getWrappedSublevel(s);
        }
        return original.call(array, index);
    }

    @Definition(id = "subLevels", field = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;subLevels:[Ldev/ryanhcode/sable/sublevel/SubLevel;")
    @Expression("this.subLevels[?] = null")
    @WrapOperation(method = "removeSubLevel(IILdev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;)V", at = @At("MIXINEXTRAS:EXPRESSION"))
    private void dontRemoveFromVariableIfShip(SubLevel[] array, int index, SubLevel value, Operation<Void> original, int x, int z) {
        if (x < 0 || x >= (1 << this.logSideLength) || z < 0 || z >= (1 << this.logSideLength))
            return;
        original.call(array, index, value);
    }

    @WrapOperation(method = "removeSubLevel(IILdev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;)V", at = @At(value = "INVOKE", target = "Ljava/util/BitSet;clear(I)V"))
    private void dontRemoveFromVariableIfShip(BitSet instance, int bitIndex, Operation<Void> original) {
        if (bitIndex < 0 || bitIndex > subLevels.length)
            return;
        original.call(instance, bitIndex);
    }

    @WrapOperation(method = "removeSubLevel(IILdev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;)V", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/sublevel/SubLevel;onRemove()V"))
    private void dontCallOnRemoveForUnload(SubLevel instance, Operation<Void> original, @Local(argsOnly = true)SubLevelRemovalReason reason) {
        if (reason != SubLevelRemovalReason.UNLOADED || !(instance instanceof WrappedSublevel)) {
            original.call(instance);
        }
    }

    /*@WrapOperation(method = "removeSubLevel(IILdev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;)V", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/sublevel/SubLevelContainer;getSubLevel(II)Ldev/ryanhcode/sable/sublevel/SubLevel;"))
    private SubLevel grabVSSublevelFromListIfItReturnNull(SubLevelContainer instance, int i, int j, Operation<SubLevel> original) {
        SubLevel sb = original.call(instance, i, j);
        ValkyrienSable.breakpoint();
        if (sb != null)
            return sb;
        allSubLevels.forEach((s) -> {
            ChunkPos plotpos = s.getPlot().plotPos;
            LogUtils.getLogger().warn("({}, {})", plotpos.x, plotpos.z);
        });

        return ;
    }*/

    //@WrapOperation(method = "removeSubLevel(IILdev/ryanhcode/sable/sublevel/storage/SubLevelRemovalReason;)V", at = @At(value = "NEW", target = "(Ljava/lang/String;)Ljava/lang/IllegalStateException;"))
}
