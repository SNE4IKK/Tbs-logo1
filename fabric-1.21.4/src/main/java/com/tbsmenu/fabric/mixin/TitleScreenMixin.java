package com.tbsmenu.fabric.mixin;

import com.tbsmenu.fabric.TbsMenuFabricClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    @Unique
    private Identifier tbsmenu$currentBackground;

    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void tbsmenu$onInit(CallbackInfo ci) {
        this.tbsmenu$currentBackground = TbsMenuFabricClient.pickRandomMenuTexture();
        if (this.tbsmenu$currentBackground != null) {
            for (var child : this.children()) {
                if (child instanceof ClickableWidget widget && widget.getWidth() >= 90) {
                    widget.setX(24);
                }
            }
        }
    }

    @Inject(method = "renderPanoramaBackground", at = @At("HEAD"), cancellable = true)
    private void tbsmenu$renderRandomArt(DrawContext context, float delta, CallbackInfo ci) {
        if (this.tbsmenu$currentBackground != null) {
            context.drawTexture(
                    RenderLayer::getGuiTextured,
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
