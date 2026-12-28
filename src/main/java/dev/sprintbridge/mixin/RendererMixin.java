package dev.sprintbridge.mixin;

import dev.sprintbridge.client.Hooks;
import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class RendererMixin {
    @Inject(method = "updateCameraAndRender", at = @At("HEAD"))
    private void st$frame(float partialTicks, long nanoTime, CallbackInfo ci) { Hooks.frame(partialTicks); }
}
