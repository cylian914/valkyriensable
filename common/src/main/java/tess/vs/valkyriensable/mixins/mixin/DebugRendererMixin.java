package tess.vs.valkyriensable.mixins.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugRenderer.class)
public class DebugRendererMixin {
    @Shadow @Final public DebugRenderer.SimpleDebugRenderer neighborsUpdateRenderer;

    @Inject(at = @At("TAIL"), method = "render")
    private void addRender(PoseStack poseStack, MultiBufferSource.BufferSource bufferSource, double camX, double camY, double camZ, CallbackInfo ci) {
        if (neighborsUpdateRenderer != null)
            neighborsUpdateRenderer.render(poseStack, bufferSource, camX, camY, camZ);
    }
}
