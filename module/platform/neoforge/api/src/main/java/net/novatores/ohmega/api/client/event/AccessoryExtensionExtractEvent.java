package net.novatores.ohmega.api.client.event;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;

/**
 * This event is posted for every ticking accessory in the accessory inventory.
 * <p>
 * Cancelling only has effect when used in {@link Pre}, stopping the ticking of the item
 */
public abstract sealed class AccessoryExtensionExtractEvent extends Event {
    public final GuiGraphicsExtractor gui;
    public final AccessoryScreenExtension<?> extension;

    public AccessoryExtensionExtractEvent(GuiGraphicsExtractor gui, AccessoryScreenExtension<?> extension) {
        this.gui = gui;
        this.extension = extension;
    }

    public static final class Post extends AccessoryExtensionExtractEvent {
        public Post(GuiGraphicsExtractor gui, AccessoryScreenExtension<?> extension) {
            super(gui, extension);
        }
    }

    public static final class Pre extends AccessoryExtensionExtractEvent implements ICancellableEvent {
        public Pre(GuiGraphicsExtractor gui, AccessoryScreenExtension<?> extension) {
            super(gui, extension);
        }
    }
}
