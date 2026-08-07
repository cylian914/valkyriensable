package tess.vs.valkyriensable.wrapped.sable;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.BoundingBox3dc;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.render.SubLevelRenderData;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.plot.VSClientSubLevelPlot;
import tess.vs.valkyriensable.wrapped.sable.rendering.VSVanillaSubLevelRenderData;

import java.util.UUID;

public class VSClientSubLevel extends ClientSubLevel implements ActuallyShip {
    public ClientShip ship;
    public VSVanillaSubLevelRenderData renderData;

    public VSClientSubLevel(Level level, ClientShip ship) {
        super(level, Integer.MIN_VALUE, Integer.MIN_VALUE, Pose3dUtil.newShipPose(ship));
        this.ship = ship;
    }

    @Override
    public Ship getShip() {
        return ship;
    }

    @Override
    public Pose3dc renderPose(float pt) {
        return logicalPose();
    }

    @Override
    public SubLevelRenderData getRenderData() {
        renderData = renderData == null?new VSVanillaSubLevelRenderData(this):renderData;
        updateBoundingBox();
        renderData.resize();
        return renderData;
    }

    @Override
    public void updateRenderData() {

    }

    @Override
    public void onPlotBoundsChanged() {

    }

    @Override
    public @NotNull UUID getUniqueId() {
        return new UUID(ship.getId(), -1);
    }

    @Override
    protected LevelPlot createPlot(SubLevelContainer plotContainer, int plotX, int plotY, int logPlotSize) {
        return new VSClientSubLevelPlot(plotContainer, plotX, plotY, this);
    }

    @Override
    public void updateLastPose() {
        super.updateLastPose();
    }

    @Override
    public void updateBoundingBox() {
        super.updateBoundingBox();
    }

    @Override
    public Pose3d logicalPose() {
        return super.logicalPose();
    }

    @Override
    public Pose3dc lastPose() {
        return super.lastPose();
    }

    @Override
    public BoundingBox3dc boundingBox() {
        return globalBounds;
    }

    @Override
    public void onRemove() {
        super.onRemove();
    }

    @Override
    public boolean isRemoved() {
        return super.isRemoved();
    }

    @Override
    public void markRemoved() {
        super.markRemoved();
    }

    @Override
    public void setUniqueId(UUID uniqueId) {

    }

    @Override
    public @Nullable String getName() {
        return ship.getSlug();
    }

    @Override
    public void tick() {

    }

    @Override
    public void setName(@Nullable String name) {

    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public ClientLevel getLevel() {
        return super.getLevel();
    }
}
