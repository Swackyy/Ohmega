package net.novatores.ohmega.forge.api.client.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
 */
public sealed interface ScreenExtensionExtractEvent {
    /**
     * Invoked just after each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}
     * @param extension current (wrapped) accessory screen extension
     * @param gui bundled graphics extractor instance
     * @param mx mouse x
     * @param my mouse y
     * @param partialTicks I do not know the origin of this parameter, what it means nor what it may be useful for
     */
    record Post(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) implements
            ScreenExtensionExtractEvent, RecordEvent {
        public static final @NonNull EventBus<@NonNull Post> BUS = EventBus.create(Post.class);

        @ApiStatus.Internal
        public Post {}
    }

    /**
     * Invoked just before each call to {@link AccessoryScreenExtension#extractRenderState(GuiGraphicsExtractor, int, int, float)}, and allows cancelling
     * @param extension current (wrapped) accessory screen extension
     * @param gui bundled graphics extractor instance
     * @param mx mouse x
     * @param my mouse y
     * @param partialTicks I do not know the origin of this parameter, what it means nor what it may be useful for
     */
    record Pre(@NonNull WrappedAccessoryScreenExtension<?> extension, @NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) implements
            ScreenExtensionExtractEvent, RecordEvent, Cancellable {
        public static final @NonNull CancellableEventBus<@NonNull Pre> BUS = CancellableEventBus.create(Pre.class);

        @ApiStatus.Internal
        public Pre {}
    }
}
