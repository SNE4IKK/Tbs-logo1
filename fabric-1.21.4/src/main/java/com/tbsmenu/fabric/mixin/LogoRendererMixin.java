package com.tbsmenu.fabric.mixin;

import com.tbsmenu.fabric.TbsMenuFabricClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.LogoRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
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

    @Inject(method = "draw(Lnet/minecraft/client/gui/DrawContext;IFI)V", at = @At("HEAD"), cancellable = true)
    private void tbsmenu$drawGlitchLogo(DrawContext context, int screenWidth, float alpha, int y, CallbackInfo ci) {
        long now = System.currentTimeMillis();
        if (now >= this.tbsmenu$nextSwitchMs) {
            // 80% времени держим обычный кадр 0, 20% — резкий глитч-перескок на кадры 1..8
            if (TbsMenuFabricClient.RANDOM.nextFloat() < 0.22f) {
                this.tbsmenu$currentFrame = 1 + TbsMenuFabricClient.RANDOM.nextInt(8);
                this.tbsmenu$nextSwitchMs = now + 45 + TbsMenuFabricClient.RANDOM.nextInt(80);
            } else {
                this.tbsmenu$currentFrame = 0;
                this.tbsmenu$nextSwitchMs = now + 400 + TbsMenuFabricClient.RANDOM.nextInt(1400);
            }
        }

        Identifier frameTex = TbsMenuFabricClient.LOGO_FRAMES[this.tbsmenu$currentFrame];
        int drawW = 256;
        int drawH = 42;
        int drawX = screenWidth / 2 - drawW / 2;
        int color = ColorHelper.getWhite(alpha);

        context.drawTexture(
                RenderLayer::getGuiTextured,
                frameTex,
                drawX, y,
                0.0F, 0.0F,
                drawW, drawH,
                drawW, drawH,
                color
        );
        ci.cancel();
    }
}
