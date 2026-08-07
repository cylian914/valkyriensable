package tess.vs.valkyriensable.wrapped.sable.rendering;

import com.bawnorton.mixinsquared.reflection.FieldReference;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.render.vanilla.VanillaChunkedSubLevelRenderData;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.ViewArea;
import net.minecraft.client.renderer.chunk.RenderRegionCache;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3i;
import org.valkyrienskies.core.api.ships.ClientShip;
import tess.vs.valkyriensable.mixins.mixin.sable.AccesorVanillaChunkedSubLevelRenderData;
import tess.vs.valkyriensable.wrapped.VS.ActuallyShip;

import java.util.*;

public class VSVanillaSubLevelRenderData extends VanillaChunkedSubLevelRenderData {
    public static FieldReference<Long2ObjectMap<SectionRenderDispatcher.RenderSection[]>> getShipRenderViewArea = new FieldReference<>(ViewArea.class, "vs$shipRenderChunks");
    public static FieldReference<WeakHashMap<ClientShip, ObjectArrayList<SectionRenderDispatcher.RenderSection>>> vs$shipRenderChunks = new FieldReference<>(LevelRenderer.class, "vs$shipRenderChunks");

    public VSVanillaSubLevelRenderData(ClientSubLevel subLevel) {
        super(subLevel, Minecraft.getInstance().levelRenderer.getSectionRenderDispatcher());
    }

    @Override
    public void resize() {
        final Vector3i minChunkPos = new Vector3i(Mth.floor(getSubLevel().boundingBox().minX()) >> 4,
                Mth.floor(getSubLevel().boundingBox().minY()) >> 4, Mth.floor(getSubLevel().boundingBox().minZ()) >> 4);
        final Vector3i maxChunkPos = new Vector3i(Mth.floor(getSubLevel().boundingBox().maxX()) >> 4,
                Mth.floor(getSubLevel().boundingBox().maxY()) >> 4, Mth.floor(getSubLevel().boundingBox().maxZ()) >> 4);

        ((AccesorVanillaChunkedSubLevelRenderData)this).getSize().set(maxChunkPos.x() - minChunkPos.x() + 1, maxChunkPos.y() - minChunkPos.y() + 1, maxChunkPos.z() - minChunkPos.z() + 1);
        ((AccesorVanillaChunkedSubLevelRenderData)this).getChunkOrigin().set(minChunkPos);
        ((AccesorVanillaChunkedSubLevelRenderData)this).getOrigin().set(minChunkPos.x() << 4, minChunkPos.y() << 4, minChunkPos.z() << 4);

        ObjectList<SectionRenderDispatcher.RenderSection> renderSections = super.allRenderSections();
        renderSections.clear();
        Map<ClientShip, ObjectArrayList<SectionRenderDispatcher.RenderSection>> shipRenderChunks = vs$shipRenderChunks.get(
                Minecraft.getInstance().levelRenderer);
        if (vs$shipRenderChunks == null)
            return;
        renderSections.addAll(shipRenderChunks.get(((ActuallyShip)getSubLevel()).getShip()));
    }

    @Override
    public void rebuild() {

    }

    @Override
    public void compileSections(PrioritizeChunkUpdates chunkUpdates, RenderRegionCache renderRegionCache, Camera camera) {

    }

    @Override
    public ObjectList<SectionRenderDispatcher.RenderSection> allRenderSections() {
        resize();
        return super.allRenderSections();
    }

    @Override
    public void renderChunkedSubLevel(RenderType layer, ShaderInstance shader, Matrix4f modelView, double camX, double camY, double camZ) {
        super.renderChunkedSubLevel(layer, shader, modelView, camX, camY, camZ);
    }

    @Override
    public void close() {

    }

    @Override
    public SectionRenderDispatcher.RenderSection getRenderSection(SectionPos sectionPos) {
        return super.getRenderSection(sectionPos);
    }
}
