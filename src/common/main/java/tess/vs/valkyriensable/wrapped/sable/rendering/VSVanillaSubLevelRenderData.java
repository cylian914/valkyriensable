package tess.vs.valkyriensable.wrapped.sable.rendering;

import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.render.vanilla.VanillaChunkedSubLevelRenderData;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.chunk.RenderRegionCache;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.core.SectionPos;
import org.joml.Matrix4f;

public class VSVanillaSubLevelRenderData extends VanillaChunkedSubLevelRenderData {
    public VSVanillaSubLevelRenderData(ClientSubLevel subLevel) {
        super(subLevel, Minecraft.getInstance().levelRenderer.getSectionRenderDispatcher());
    }

    public void setAllRenderSections(ObjectList<SectionRenderDispatcher.RenderSection> chunks) {
        this.allRenderSections = chunks;
    }

    @Override
    public void resize() {
    }

    @Override
    public void rebuild() {
    }

    @Override
    public void compileSections(PrioritizeChunkUpdates chunkUpdates, RenderRegionCache renderRegionCache, Camera camera) {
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
        return null;
    }

    @Override
    public void setDirty(int x, int y, int z, boolean playerChanged) {

    }
}
