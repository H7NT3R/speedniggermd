package dev.sprintbridge.mixin;

import dev.sprintbridge.client.Hooks;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiControls.class)
public abstract class ControlsMixin extends GuiScreen {
    @Inject(method = "initGui", at = @At("RETURN"))
    private void st$button(CallbackInfo ci) { this.buttonList.add(Hooks.menuButton()); }

    @Inject(method = "actionPerformed", at = @At("HEAD"), cancellable = true)
    private void st$open(GuiButton button, CallbackInfo ci) {
        if (button.id == 1628) { Hooks.openSettings(this); ci.cancel(); }
    }
}
