package dev.sprintbridge.mixin;

import dev.sprintbridge.client.Hooks;
import net.minecraft.client.entity.EntityPlayerSP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPlayerSP.class)
public class PlayerMixin {
    @Inject(method = "onUpdate", at = @At("HEAD"))
    private void st$before(CallbackInfo ci) { Hooks.beforeMovement(this); }
}
