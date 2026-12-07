package com.tbsmenu.neoforge.mixin;

import com.tbsmenu.neoforge.TbsMenuNeoForge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    @Unique
    private ResourceLocation tbsmenu$currentBackground;

    protected TitleScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void tbsmenu$onInit(CallbackInfo ci) {
        this.tbsmenu$currentBackground = TbsMenuNeoForge.pickRandomMenuTexture();
        if (this.tbsmenu$currentBackground != null) {
            for (var child : this.children()) {
                if (child instanceof AbstractWidget widget && widget.getWidth() >= 90) {
                    widget.setX(24);
                }
            }
        }
    }

    @Inject(method = "renderPanorama", at = @At("HEAD"), cancellable = true)
    private void tbsmenu$renderRandomArt(GuiGraphics guiGraphics, float partialTick, CallbackInfo ci) {
        if (this.tbsmenu$currentBackground != null) {
            guiGraphics.blit(
                    this.tbsmenu$currentBackground,
                    0, 0,
                    0.0F, 0.0F,
                    this.width, this.height,
                    this.width, this.height
            );
            ci.cancel();
        }
    }
}
