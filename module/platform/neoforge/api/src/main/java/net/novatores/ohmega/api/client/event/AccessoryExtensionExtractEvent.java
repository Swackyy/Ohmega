package net.novatores.ohmega.api.client.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;

/**
 * This event is posted for every ticking accessory in the accessory inventory.
 * <p>
 * Cancelling only has effect when used in {@link Pre}, stopping the ticking of the item
 */
public abstract sealed class AccessoryExtensionExtractEvent extends Event {
    public final WrappedAccessoryScreenExtension<?> extension;
    public final GuiGraphicsExtractor gui;

    public AccessoryExtensionExtractEvent(WrappedAccessoryScreenExtension<?> extension, GuiGraphicsExtractor gui) {
        this.extension = extension;
        this.gui = gui;
    }

    public static final class Post extends AccessoryExtensionExtractEvent {
        public Post(WrappedAccessoryScreenExtension<?> extension, GuiGraphicsExtractor gui) {
            super(extension, gui);
        }
    }

    public static final class Pre extends AccessoryExtensionExtractEvent implements ICancellableEvent {
        public Pre(WrappedAccessoryScreenExtension<?> extension, GuiGraphicsExtractor gui) {
            super(extension, gui);
        }
    }
}
