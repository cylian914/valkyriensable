package tess.vs.valkyriensable.wrapped.sable;

import com.bawnorton.mixinsquared.reflection.FieldReference;
import dev.ryanhcode.sable.api.physics.force.ForceGroup;
import dev.ryanhcode.sable.api.physics.force.QueuedForceGroup;
import dev.ryanhcode.sable.api.physics.handle.RigidBodyHandle;
import dev.ryanhcode.sable.api.physics.mass.MassData;
import dev.ryanhcode.sable.api.physics.mass.MassTracker;
import dev.ryanhcode.sable.api.physics.mass.MergedMassTracker;
import dev.ryanhcode.sable.api.sublevel.SubLevelContainer;
import dev.ryanhcode.sable.companion.math.*;
import dev.ryanhcode.sable.physics.ReactionWheelManager;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysics;
import dev.ryanhcode.sable.physics.config.dimension_physics.DimensionPhysicsData;
import dev.ryanhcode.sable.physics.floating_block.FloatingBlockController;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.plot.LevelPlot;
import dev.ryanhcode.sable.sublevel.plot.ServerLevelPlot;
import dev.ryanhcode.sable.sublevel.plot.heat.SubLevelHeatMapManager;
import dev.ryanhcode.sable.sublevel.storage.holding.GlobalSavedSubLevelPointer;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import foundry.veil.api.network.VeilPacketManager;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.primitives.AABBdc;
import org.valkyrienskies.core.api.ships.LoadedServerShip;
import org.valkyrienskies.core.api.ships.ServerShip;
import org.valkyrienskies.core.api.ships.Ship;
import org.valkyrienskies.core.api.ships.properties.ChunkClaim;
import org.valkyrienskies.core.impl.game.ships.ShipData;
import org.valkyrienskies.mod.api.ValkyrienSkies;
import org.valkyrienskies.mod.common.IShipObjectWorldProvider;
import org.valkyrienskies.mod.common.IShipObjectWorldServerProvider;
import org.valkyrienskies.mod.common.assembly.AssemblyUtil;
import org.valkyrienskies.mod.common.assembly.ShipAssembler;
import tess.vs.valkyriensable.util.FakeObjectOpenHashSet;
import tess.vs.valkyriensable.util.type.ShadowBoundingBox3d;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;
import tess.vs.valkyriensable.wrapped.sable.plot.VSServerSubLevelPlot;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class VSServerSubLevel extends ServerSubLevel implements ActuallyShip, WrappedSublevel {
    public final long shipId;
    public UUID shipUUID;

    public VSServerSubLevel(ServerLevel level, ServerShip ship) {
        this(level, ship.getId(), ship.getChunkClaim().getXStart(), ship.getChunkClaim().getZStart());
    }

    public VSServerSubLevel(ServerLevel level, long shipid, int chunkX, int chunkZ) {
        this(level, shipid, chunkX, chunkZ, SubLevelContainer.getContainer(level));
    }

    public VSServerSubLevel(ServerLevel level, long shipid, int x, int z, SubLevelContainer c) {
        this(level, shipid, (x >> c.getLogPlotSize()), (z >> c.getLogPlotSize()),
                Pose3dUtil.newShipPose(level, shipid));
    }

    public VSServerSubLevel(ServerLevel level, long shipid, int plotX, int plotZ, Pose3d pose3d) {
        super(level, plotX, plotZ, pose3d);
        this.shipId = shipid;
        this.shipUUID = new UUID(shipid, -1);
        getPlot().afterInit();
        buildMassTracker();
        getUserDataTagOrCreate().putBoolean("vs", true);
    }

    public void allocateInSublevelContainer() {
        ChunkPos plotPos = this.getPlot().plotPos;
        SubLevelContainer.getContainer(getLevel()).allocateSubLevel(this.shipUUID, this.getPlot().plotPos.x, plotPos.z, this.logicalPose());
    }

    @Override
    public ServerShip getShip() {
        return ((IShipObjectWorldServerProvider) getLevel()).getShipObjectWorld().getAllShips().getById(shipId);
    }

    @Override
    public long getShipId() {
        return shipId;
    }

    @Override
    public void updateLastPose() {
        super.updateLastPose();
    }

    //TODO AccessWiden it
    private static FieldReference<BoundingBox3d> globalBoundsFieldRef = new FieldReference(SubLevel.class, "globalBounds");
    @Override
    public void updateBoundingBox() {
        ServerShip ship = getShip();
        if (getShip() == null)
            return;
        globalBoundsFieldRef.set(this, new ShadowBoundingBox3d(ship.getWorldAABB()));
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
        //getLevel().getServer().isShutdown();
        super.onRemove();
        ServerShip ship = getShip();
        if (ship == null)
            return;
        ((IShipObjectWorldServerProvider)getLevel()).getShipObjectWorld().deleteShip(ship);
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
        return shipUUID;
    }

    @Override
    public @Nullable String getName() {
        ServerShip ship = getShip();
        if (ship == null)
            return null;
        return ship.getSlug();
    }


    FakeObjectOpenHashSet<UUID> fakePlayerTracking = new FakeObjectOpenHashSet<>();
    @Override
    public Collection<UUID> getTrackingPlayers() {
        return fakePlayerTracking;
    }

    @Override
    public VeilPacketManager.PacketSink playerSink() {
        return packet -> {};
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
        ServerShip ship = getShip();
        if (ship == null)
            return;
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

    public CompoundTag getUserDataTagOrCreate() {
        CompoundTag t = getUserDataTag();
        if (t == null) {
            t = new CompoundTag();
            setUserDataTag(t);
        }
        return t;
    }

    @Override
    public @Nullable CompoundTag getUserDataTag() {
        return super.getUserDataTag();
    }

    @Override
    public void setUserDataTag(CompoundTag userDataTag) {
        userDataTag.putBoolean("vs", true);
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
        return sableForce * (60 * (vsMass / (sableMass)));
    }

    public Vector3d sableToVSForces(Vector3d sableForce) {
        return this.sableToVSForces(sableForce, sableForce);
    }

    public Vector3d sableToVSForces(Vector3dc sableForce, Vector3d dest) {
        ServerShip s = getShip();
        double vsMass = s.getInertiaData().getMass();
        double sableMass = getMassTracker().getMass();
        return sableForce.mul(60 * (vsMass / (sableMass)), dest);
        // vf = vs * (v / (s * 1000))
    }
}
