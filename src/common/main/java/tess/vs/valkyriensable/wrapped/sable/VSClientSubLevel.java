package tess.vs.valkyriensable.wrapped.sable;

import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.BoundingBox3dc;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.render.SubLevelRenderData;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.world.level.ChunkPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.valkyrienskies.core.api.event.RegisteredListener;
import org.valkyrienskies.core.api.ships.ClientShip;
import org.valkyrienskies.mod.common.IShipObjectWorldClientProvider;
import org.valkyrienskies.mod.common.hooks.VSGameEvents;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.plot.VSClientSubLevelPlot;
import tess.vs.valkyriensable.wrapped.sable.rendering.VSVanillaSubLevelRenderData;

import java.util.UUID;

public class VSClientSubLevel extends ClientSubLevel implements ActuallyShip, WrappedSublevel {
    public long shipid;
    public UUID shipUUID;
    public VSVanillaSubLevelRenderData renderData;

    static {
        VSGameEvents.INSTANCE.getRenderShip().on(VSClientSubLevel::onRender);
    }

    public static void onRender(VSGameEvents.ShipRenderEvent e, RegisteredListener reg) {
        VSClientSubLevel sb = (VSClientSubLevel) e.getRenderer().level.getWrappedSublevel(e.getShip());
        if (sb == null)
            return;
        sb.getRenderData().setAllRenderSections((ObjectList<SectionRenderDispatcher.RenderSection>) e.getChunks());
    }

    public VSClientSubLevel(ClientLevel level, ClientShip ship) {
        this(level, ship.getId(), ship.getChunkClaim().getXStart(), ship.getChunkClaim().getZStart());
    }

    public VSClientSubLevel(ClientLevel level, long shipid, int chunkX, int chunkZ) {
        this(level, shipid, chunkX, chunkZ, SubLevelContainer.getContainer(level));
    }

    public VSClientSubLevel(ClientLevel level, long shipid, int x, int z, SubLevelContainer c) {
        this(level, shipid, (x >> c.getLogPlotSize()), (z >> c.getLogPlotSize()),
                Pose3dUtil.newShipPose(level, shipid));
    }

    public VSClientSubLevel(ClientLevel level, long shipid, int plotX, int plotZ, Pose3d pose3d) {
        super(level, plotX, plotZ, pose3d);
        this.shipid = shipid;
        this.shipUUID = new UUID(shipid, -1);
        Pose3dUtil.setShip(this.renderPose, Pose3dUtil.shipGetterFromId(level, shipid));
        Pose3dUtil.setUseRenderTransform(this.renderPose);
    }

    public void allocateInSublevelContainer() {
        ChunkPos plotPos = this.getPlot().plotPos;
        SubLevelContainer.getContainer(getLevel()).allocateSubLevel(this.shipUUID, this.getPlot().plotPos.x, plotPos.z, this.logicalPose());
    }

    @Override
    public ClientShip getShip() {
        return ((IShipObjectWorldClientProvider) getLevel()).getShipObjectWorld().getAllShips().getById(shipid);
    }

    @Override
    public long getShipId() {
        return shipid;
    }

    @Override
    public Pose3dc renderPose(float pt) {
        return super.renderPose(pt);
    }

    @Override
    public VSVanillaSubLevelRenderData getRenderData() {
        if (renderData == null) {
            renderData = new VSVanillaSubLevelRenderData(this);
        }
        //updateBoundingBox();
        return renderData;
    }

    @Override
    public void updateRenderData() {
        renderData.resize();
    }

    @Override
    public void onPlotBoundsChanged() {

    }

    @Override
    public @NotNull UUID getUniqueId() {
        return shipUUID;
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
        ClientShip ship = getShip();
        if (ship == null)
            return null;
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
