package dev.sprintbridge.mixin;

import dev.sprintbridge.client.ServerJoinGuard;
import dev.sprintbridge.client.ServerPolicy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiConnecting.class)
public abstract class ConnectingMixin implements ServerPolicy.GuardedConnection {
    @Shadow @Final private GuiScreen previousGuiScreen;

    @Inject(method = "connect", at = @At("HEAD"), cancellable = true)
    private void st$guard(String ip, int port, CallbackInfo ci) {
        Object data = Minecraft.getMinecraft().getCurrentServerData();
        if (ServerJoinGuard.deny(this, previousGuiScreen, ip)
                || data != null && ServerJoinGuard.deny(this, previousGuiScreen, data)) ci.cancel();
    }
}
