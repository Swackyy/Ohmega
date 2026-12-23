package net.novatores.ohmega.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.IAccessoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RecipeBookComponent.class)
abstract class RecipeBookComponentMixin implements GuiEventListener, Renderable, NarratableEntry {
    @ModifyReturnValue(
            method = "updateScreenPosition",
            at = @At(
                    value = "RETURN"))
    private int updateScreenPosition(int original) {
        if (OhmegaClientConfig.getData().compatibilityMode().get()) {
            Screen screen = AccessoryScreens.getEffectiveScreen();

            if (screen instanceof IAccessoryScreen accessoryScreen) {
                AccessoryScreenExtension<?> extension = accessoryScreen.getAccessoryExtension();

                if (extension != null && accessoryScreen.isAccessoryExtensionVisible()) {
                    return original + extension.getExtraWidth() / 2;
                }
            }
        }

        return original;
    }
}
