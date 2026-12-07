package com.tbsmenu.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TbsMenuFabricClient implements ClientModInitializer {
    public static final String MOD_ID = "tbsmenu";
    public static final Random RANDOM = new Random();
    public static final Identifier[] LOGO_FRAMES = new Identifier[9];

    static {
        for (int i = 0; i < 9; i++) {
            LOGO_FRAMES[i] = Identifier.of(MOD_ID, "textures/logo/logo_" + i + ".png");
        }
    }

    @Override
    public void onInitializeClient() {}

    public static Identifier pickRandomMenuTexture() {
        MinecraftClient client = MinecraftClient.getInstance();
        List<Identifier> textures = new ArrayList<>();
        client.getResourceManager().findResources("textures/menu", id ->
                id.getNamespace().equals(MOD_ID) && id.getPath().endsWith(".png")
        ).keySet().forEach(textures::add);

        if (textures.isEmpty()) return null;
        return textures.get(RANDOM.nextInt(textures.size()));
    }
}
