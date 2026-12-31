package net.novatores.ohmega.neoforge.api.common.event;

import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
 */
public abstract sealed class MenuExtensionAddSlotsEvent extends Event {
    public final @NonNull WrappedAccessoryMenuExtension<?> extension;
    public final AccessoryMenuExtension.@NonNull SlotAdder adder;
    public final @NonNull AccessoryData data;

    @ApiStatus.Internal
    public MenuExtensionAddSlotsEvent(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder,
                                      @NonNull AccessoryData data) {
        this.extension = extension;
        this.adder = adder;
        this.data = data;
    }

    /**
     * Invoked just after each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
     */
    public static final class Post extends MenuExtensionAddSlotsEvent {
        @ApiStatus.Internal
        public Post(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder, @NonNull AccessoryData data) {
            super(extension, adder, data);
        }
    }

    /**
     * Invoked just before each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}, and allows cancelling
     */
    public static final class Pre extends MenuExtensionAddSlotsEvent implements ICancellableEvent {
        @ApiStatus.Internal
        public Pre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder, @NonNull AccessoryData data) {
            super(extension, adder, data);
        }
    }
}
