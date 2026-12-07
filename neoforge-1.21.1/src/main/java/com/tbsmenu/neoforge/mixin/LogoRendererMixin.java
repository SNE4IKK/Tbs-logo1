package com.tbsmenu.neoforge.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.tbsmenu.neoforge.TbsMenuNeoForge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LogoRenderer.class)
public class LogoRendererMixin {

    @Unique
    private int tbsmenu$currentFrame = 0;
    @Unique
    private long tbsmenu$nextSwitchMs = 0L;

    @Inject(method = "renderLogo(Lnet/minecraft/client/gui/GuiGraphics;IFI)V", at = @At("HEAD"), cancellable = true)
    private void tbsmenu$drawGlitchLogo(GuiGraphics guiGraphics, int screenWidth, float transparency, int height, CallbackInfo ci) {
        long now = System.currentTimeMillis();
        if (now >= this.tbsmenu$nextSwitchMs) {
            if (TbsMenuNeoForge.RANDOM.nextFloat() < 0.22f) {
                this.tbsmenu$currentFrame = 1 + TbsMenuNeoForge.RANDOM.nextInt(8);
                this.tbsmenu$nextSwitchMs = now + 45 + TbsMenuNeoForge.RANDOM.nextInt(80);
            } else {
                this.tbsmenu$currentFrame = 0;
                this.tbsmenu$nextSwitchMs = now + 400 + TbsMenuNeoForge.RANDOM.nextInt(1400);
            }
        }

        ResourceLocation frameTex = TbsMenuNeoForge.LOGO_FRAMES[this.tbsmenu$currentFrame];
        int drawW = 256;
        int drawH = 42;
        int drawX = screenWidth / 2 - drawW / 2;

        RenderSystem.enableBlend();
        guiGraphics.setColor(1.0F, 1.0F, 1.0F, transparency);
        guiGraphics.blit(frameTex, drawX, height, 0.0F, 0.0F, drawW, drawH, drawW, drawH);
        guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        ci.cancel();
    }
}
