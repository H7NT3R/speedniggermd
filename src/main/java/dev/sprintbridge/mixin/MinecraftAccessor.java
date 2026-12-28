package dev.sprintbridge.mixin;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourcePack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface MinecraftAccessor {
    @Invoker("rightClickMouse")
    void st$rightClick();

    @Accessor("defaultResourcePacks")
    List<IResourcePack> st$resourcePacks();
}
