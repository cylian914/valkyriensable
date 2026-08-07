package tess.vs.valkyriensable.mixins.mixin.sable;

import dev.ryanhcode.sable.sublevel.render.vanilla.VanillaChunkedSubLevelRenderData;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = VanillaChunkedSubLevelRenderData.class, remap = false)
public interface AccesorVanillaChunkedSubLevelRenderData {

    @Accessor("allRenderSections")
    void setAllRenderSections(ObjectList<SectionRenderDispatcher.RenderSection> allRenderSections);

    @Accessor("size")
    Vector3i getSize();
    @Accessor("chunkOrigin")
    Vector3i getChunkOrigin();
    @Accessor("origin")
    Vector3d getOrigin();
}
