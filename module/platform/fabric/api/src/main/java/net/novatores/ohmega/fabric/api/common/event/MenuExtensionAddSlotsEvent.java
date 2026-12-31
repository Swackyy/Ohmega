package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
 */
public final class MenuExtensionAddSlotsEvent {
    /**
     * Invoked just after each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
     */
    @FunctionalInterface
    public interface Post {
        @NonNull Event<@NonNull Post> EVENT = EventFactory.createArrayBacked(Post.class,
                listeners -> (extension, adder, data) -> {
                    for (@NonNull Post listener : listeners) {
                        listener.process(extension, adder, data);
                    }
                }
        );

        /**
         * Event callback
         * @param extension current (wrapped) accessory menu extension
         * @param adder a function reference to {@link AbstractContainerMenu#addSlot(Slot)} with some behaviour automatically handled
         * @param data the {@link AccessoryData} attached to the {@link Player} opening the menu
         */
        void process(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder, @NonNull AccessoryData data);
    }

    /**
     * Invoked just before each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}, and allows cancelling
     */
    @FunctionalInterface
    public interface Pre {
        @NonNull Event<@NonNull Pre> EVENT = EventFactory.createArrayBacked(Pre.class,
            listeners -> (extension, adder, data) -> {
                for (@NonNull Pre listener : listeners) {
                    if (listener.process(extension, adder, data)) {
                        return true;
                    }
                }

                return false;
            }
        );

        /**
         * Event callback
         * @param extension current (wrapped) accessory menu extension
         * @param adder a function reference to {@link AbstractContainerMenu#addSlot(Slot)} with some behaviour automatically handled
         * @param data the {@link AccessoryData} attached to the {@link Player} opening the menu
         * @return {@code true} if the original extension's {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
         * should not be called, {@code true} to allow it to continue normally
         */
        boolean process(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder, @NonNull AccessoryData data);
    }
}
