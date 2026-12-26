package net.novatores.ohmega.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.novatores.ohmega.api.client.screen.IEmbeddingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
abstract class ScreenMixin extends AbstractContainerEventHandler implements Renderable {
    @Inject(
            method = "extractTransparentBackground",
            at = @At(
                    value = "HEAD"),
            cancellable = true)
    private void extractTransparentBackground(GuiGraphicsExtractor gui, CallbackInfo ci) {
        if (Minecraft.getInstance().gui.screen() instanceof IEmbeddingScreen embeddingScreen && !embeddingScreen.allowDimBackground()) {
            ci.cancel();
        }
    }
}
