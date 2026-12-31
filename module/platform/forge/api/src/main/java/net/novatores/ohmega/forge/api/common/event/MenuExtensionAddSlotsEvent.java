package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
 */
public sealed interface MenuExtensionAddSlotsEvent {
    /**
     * Invoked just after each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}
     * @param extension current (wrapped) accessory menu extension
     * @param adder a function reference to {@link AbstractContainerMenu#addSlot(Slot)} with some behaviour automatically handled
     * @param data the {@link AccessoryData} attached to the {@link Player} opening the menu
     */
    record Post(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder, @NonNull AccessoryData data) implements
            MenuExtensionAddSlotsEvent, RecordEvent {
        public static final @NonNull EventBus<@NonNull Post> BUS = EventBus.create(Post.class);

        @ApiStatus.Internal
        public Post {}
    }

    /**
     * Invoked just before each call to {@link AccessoryMenuExtension#addSlots(AccessoryMenuExtension.SlotAdder, AccessoryData)}, and allows cancelling
     * @param extension current (wrapped) accessory menu extension
     * @param adder a function reference to {@link AbstractContainerMenu#addSlot(Slot)} with some behaviour automatically handled
     * @param data the {@link AccessoryData} attached to the {@link Player} opening the menu
     */
    record Pre(@NonNull WrappedAccessoryMenuExtension<?> extension, AccessoryMenuExtension.@NonNull SlotAdder adder, @NonNull AccessoryData data) implements
            MenuExtensionAddSlotsEvent, RecordEvent, Cancellable {
        public static final @NonNull CancellableEventBus<@NonNull Pre> BUS = CancellableEventBus.create(Pre.class);

        @ApiStatus.Internal
        public Pre {}
    }
}
