package net.novatores.ohmega.compat.jei.common;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.compat.util.exclusionzone.ExclusionZoneProvider;
import org.jspecify.annotations.NonNull;

import java.util.List;

@JeiPlugin
public final class OhmegaJeiMain implements IModPlugin {
    @Override
    public @NonNull Identifier getPluginUid() {
        return Ohmega.id("jei");
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration register) {
        register.addGenericGuiContainerHandler(AbstractContainerScreen.class, new IGuiContainerHandler<>() {
            @Override
            public @NonNull List<Rect2i> getGuiExtraAreas(@NonNull AbstractContainerScreen<?> screen) {
                return ExclusionZoneProvider.getExclusionZones(screen);
            }
        });
    }
}
