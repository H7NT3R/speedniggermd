package dev.sprintbridge.mixin;

import dev.sprintbridge.client.Hooks;
import dev.sprintbridge.client.ServerJoinGuard;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "startGame", at = @At("RETURN"))
    private void st$init(CallbackInfo ci) { Hooks.init(); }

    @Inject(method = "runTick", at = @At("HEAD"))
    private void st$tickStart(CallbackInfo ci) { Hooks.tickStart(); }

    @Inject(method = "runTick", at = @At("RETURN"))
    private void st$tickEnd(CallbackInfo ci) { Hooks.tickEnd(); }

    @Inject(method = "dispatchKeypresses", at = @At("HEAD"))
    private void st$key(CallbackInfo ci) { Hooks.key(); }

    @ModifyVariable(method = "displayGuiScreen", at = @At("HEAD"), argsOnly = true)
    private GuiScreen st$rejection(GuiScreen screen) { return ServerJoinGuard.replace(screen); }
}
