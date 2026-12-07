package com.tbsmenu.neoforge;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Mod(value = TbsMenuNeoForge.MOD_ID, dist = Dist.CLIENT)
public class TbsMenuNeoForge {
    public static final String MOD_ID = "tbsmenu";
    public static final Random RANDOM = new Random();
    public static final ResourceLocation[] LOGO_FRAMES = new ResourceLocation[9];

    static {
        for (int i = 0; i < 9; i++) {
            LOGO_FRAMES[i] = ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/logo/logo_" + i + ".png");
        }
    }

    public static ResourceLocation pickRandomMenuTexture() {
        Minecraft client = Minecraft.getInstance();
        List<ResourceLocation> textures = new ArrayList<>();
        client.getResourceManager().listResources("textures/menu", id ->
                id.getNamespace().equals(MOD_ID) && id.getPath().endsWith(".png")
        ).keySet().forEach(textures::add);

        if (textures.isEmpty()) return null;
        return textures.get(RANDOM.nextInt(textures.size()));
    }
}
