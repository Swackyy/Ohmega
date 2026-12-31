package net.novatores.ohmega.neoforge.api.client.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
 */
public abstract sealed class ScreenExtensionExtractEvent extends Event {
    public final @NonNull WrappedAccessoryScreenExtension<?> extension;
    public final @NonNull GuiGraphicsExtractor gui;
    public final int mx;
    public final int my;
    public final float partialTicks;

    @ApiStatus.Internal
    public ScreenExtensionExtractEvent(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my,
                                       float partialTicks) {
        this.extension = extension;
        this.gui = gui;
        this.mx = mx;
        this.my = my;
        this.partialTicks = partialTicks;
    }

    /**
     * Invoked just after each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
     */
    public static final class Post extends ScreenExtensionExtractEvent {
        @ApiStatus.Internal
        public Post(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
            super(extension, gui, mx, my, partialTicks);
        }
    }

    /**
     * Invoked just before each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}, and allows cancelling
     */
    public static final class Pre extends ScreenExtensionExtractEvent implements ICancellableEvent {
        @ApiStatus.Internal
        public Pre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
            super(extension, gui, mx, my, partialTicks);
        }
    }
}
