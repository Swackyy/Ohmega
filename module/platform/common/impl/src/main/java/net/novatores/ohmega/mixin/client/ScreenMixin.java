package net.novatores.ohmega.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.IAccessoryScreen;
import net.novatores.ohmega.api.client.screen.IEmbeddingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
abstract class ScreenMixin extends AbstractContainerEventHandler implements Renderable {
    // todo: reevaluate this being a screen mixin and not in the abstractcontainerscreen one
    @Inject(
            method = "extractRenderStateWithTooltipAndSubtitles",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;nextStratum()V",
                    ordinal = 1))
    private void extractRenderStateWithTooltipAndSubtitles(GuiGraphicsExtractor gui, int mx, int my, float partialTicks, CallbackInfo ci) {
        if (AccessoryScreens.getEffectiveScreen() instanceof IAccessoryScreen accessoryScreen && accessoryScreen.isAccessoryExtensionVisible()) {
            accessoryScreen.getAccessoryExtensionOrThrow().extractExtension(gui);
        }
    }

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
