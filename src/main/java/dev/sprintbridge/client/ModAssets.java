package dev.sprintbridge.client;

import dev.sprintbridge.mixin.MinecraftAccessor;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Collections;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;

/** Serves this mod's assets straight from its jar. */
final class ModAssets implements IResourcePack {
    static void register() {
        Minecraft mc=Minecraft.getMinecraft();
        ((MinecraftAccessor) mc).st$resourcePacks().add(new ModAssets());
        mc.refreshResources();
    }
    private static String path(ResourceLocation id) {
        return "/assets/"+id.getResourceDomain()+"/"+id.getResourcePath();
    }
    @Override public InputStream getInputStream(ResourceLocation id) { return ModAssets.class.getResourceAsStream(path(id)); }
    @Override public boolean resourceExists(ResourceLocation id) { return ModAssets.class.getResource(path(id)) != null; }
    @Override public Set<String> getResourceDomains() { return Collections.singleton("sprintbridge"); }
    @Override public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer serializer, String section) { return null; }
    @Override public BufferedImage getPackImage() { return null; }
    @Override public String getPackName() { return "Speed Telly"; }
}
