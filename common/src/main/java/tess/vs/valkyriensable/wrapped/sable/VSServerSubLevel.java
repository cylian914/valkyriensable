package tess.vs.valkyriensable.wrapped.sable;

import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.physics.mass.MassData;
import dev.ryanhcode.sable.api.physics.mass.MassTracker;
import dev.ryanhcode.sable.api.physics.mass.MergedMassTracker;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.BoundingBox3dc;
import dev.ryanhcode.sable.companion.math.BoundingBox3i;
import dev.ryanhcode.sable.companion.math.Pose3d;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import dev.ryanhcode.sable.physics.ReactionWheelManager;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysics;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.physics.floating_block.FloatingBlockController;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot;
import dev.ryanhcode.sable.sublevel.plot.heat.SubLevelHeatMapManager;
import dev.ryanhcode.sable.sublevel.storage.holding.GlobalSavedSubLevelPointer;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.plot.VSServerSubLevelPlot;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class VSServerSubLevel extends ServerSubLevel implements ActuallyShip {
    public ServerShip ship;

    public VSServerSubLevel(ServerLevel level, ServerShip ship) {
        super(level, Integer.MIN_VALUE, Integer.MIN_VALUE, Pose3dUtil.newShipPose(ship));
        this.ship = ship;
        getPlot().afterInit();
    }

    @Override
    public ServerShip getShip() {
        return ship;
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
        return super.boundingBox();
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
    public @NotNull UUID getUniqueId() {
        return new UUID(ship.getId(), -1);
    }

    @Override
    public @Nullable String getName() {
        return ship.getSlug();
    }

    @Override
    public Collection<UUID> getTrackingPlayers() {
        return List.of();
    }

    @Override
    public VeilPacketManager.PacketSink playerSink() {
        return super.playerSink();
    }

    @Override
    public Pose3d lastNetworkedPose() {
        return super.lastNetworkedPose();
    }

    @Override
    public BoundingBox3i lastNetworkedBoundingBox() {
        return super.lastNetworkedBoundingBox();
    }

    @Override
    public int getRuntimeId() {
        return super.getRuntimeId();
    }

    @Override
    protected LevelPlot createPlot(SubLevelContainer plotContainer, int plotX, int plotY, int logPlotSize) {
        return new VSServerSubLevelPlot(plotContainer, plotX, plotY, this);
    }

    @Override
    public void onPlotBoundsChanged() {

    }

    @Override
    public void tick() {

    }

    @Override
    public boolean getLastNetworkedStopped() {
        return super.getLastNetworkedStopped();
    }

    @Override
    public void setLastNetworkedStopped(boolean stopped) {
        super.setLastNetworkedStopped(stopped);
    }

    @Override
    public void updateMergedMassData(float partialPhysicsTick) {
        super.updateMergedMassData(partialPhysicsTick);
    }

    @Override
    public void prePhysicsTickBegin() {
        super.prePhysicsTickBegin();
    }

    @Override
    public void applyQueuedForces(SubLevelPhysicsSystem physicsSystem, RigidBodyHandle handle, double timeStep) {
        super.applyQueuedForces(physicsSystem, handle, timeStep);
    }

    @Override
    public void prePhysicsTick(SubLevelPhysicsSystem physicsSystem, RigidBodyHandle handle, double timeStep) {
        super.prePhysicsTick(physicsSystem, handle, timeStep);
    }

    @Override
    public QueuedForceGroup getOrCreateQueuedForceGroup(ForceGroup forceGroup) {
        return super.getOrCreateQueuedForceGroup(forceGroup);
    }

    @Override
    public void deleteAllEntities() {
        super.deleteAllEntities();
    }

    @Override
    public void setName(@Nullable String name) {
        if (name != null)
            ship.setSlug(name);
    }

    @Override
    public SubLevelHeatMapManager getHeatMapManager() {
        return super.getHeatMapManager();
    }

    @Override
    public FloatingBlockController getFloatingBlockController() {
        return super.getFloatingBlockController();
    }

    @Override
    public ReactionWheelManager getReactionWheelManager() {
        return super.getReactionWheelManager();
    }

    @Override
    public void setSplitFrom(ServerSubLevel containingSubLevel, Pose3d originalPose) {
        super.setSplitFrom(containingSubLevel, originalPose);
    }

    @Override
    public @Nullable UUID getSplitFromSubLevel() {
        return super.getSplitFromSubLevel();
    }

    @Override
    public @Nullable Pose3d getSplitFromPose() {
        return super.getSplitFromPose();
    }

    @Override
    public void clearSplitFrom() {
        super.clearSplitFrom();
    }

    @Override
    public ServerLevel getLevel() {
        return super.getLevel();
    }

    @Override
    public VSServerSubLevelPlot getPlot() {
        return (VSServerSubLevelPlot)super.getPlot();
    }

    @Override
    public MassData getMassTracker() {
        if (super.getMassTracker() == null) {
            buildMassTracker();
        }
        return super.getMassTracker();
    }

    @Override
    public void buildMassTracker() {
        this.getPlot().updateBoundingBox();
        super.buildMassTracker();
        ((MergedMassTracker)this.getMassTracker()).update(1f);
    }

    @Override
    public MassTracker getSelfMassTracker() {
        getMassTracker();
        return super.getSelfMassTracker();
    }

    @Override
    public GlobalSavedSubLevelPointer getLastSerializationPointer() {
        return null;
    }

    @Override
    public void setLastSerializationPointer(GlobalSavedSubLevelPointer lastSerializationPointer) {

    }

    @Override
    public void enableIndividualQueuedForcesTracking(boolean enable) {
        super.enableIndividualQueuedForcesTracking(enable);
    }

    @Override
    public boolean isTrackingIndividualQueuedForces() {
        return super.isTrackingIndividualQueuedForces();
    }

    @Override
    public @Nullable Object2ObjectMap<ForceGroup, QueuedForceGroup> getQueuedForceGroups() {
        return super.getQueuedForceGroups();
    }

    @Override
    public @Nullable CompoundTag getUserDataTag() {
        return super.getUserDataTag();
    }

    @Override
    public void setUserDataTag(CompoundTag userDataTag) {
        super.setUserDataTag(userDataTag);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public double sableToVSForces(double sableForce) {
        ServerShip s = getShip();
        double vsMass = s.getInertiaData().getMass();
        double sableMass = getMassTracker().getMass();
        //TODO account for time?
        return (sableForce / sableMass) * vsMass;
    }

    public Vector3d sableToVSForces(Vector3d sableForce) {
        return this.sableToVSForces(sableForce, sableForce);
    }

    public Vector3d sableToVSForces(Vector3dc sableForce, Vector3d dest) {
        ServerShip s = getShip();
        double vsMass = s.getInertiaData().getMass();
        double sableMass = getMassTracker().getMass();
        return sableForce.div(sableMass, dest).mul(vsMass)
                .mul(1, 10 / DimensionPhysicsData.getGravity(getLevel()).y, 1)
                .mul((double) 60 /40);
    }
}
