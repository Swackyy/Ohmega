package net.novatores.ohmega.api.common.menu;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.network.packet.c2s.SetExtensionVisiblePacket;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

/**
 * A way to add extra slots and functionality to the default inventory.
 * This does not override any vanilla behaviour such as inventory slots, it is purely an extension
 * @apiNote This is effectively a client class, and so you shouldn't assume behaviour will be replicated on the logical server.
 * The only reason this is in the {@code common} package is because Ohmega defines one singular server implementation for internal use
 */
public abstract class AccessoryMenuExtension {
    private final @NonNull AbstractContainerMenu menu;
    private final @NonNull IAccessoryMenu accessoryMenu;
    private final @NonNull Player player;

    private @Nullable ArrayList<@NonNull AccessorySlot> slots = null;
    private boolean visible = false;

    /**
     * Constructs an accessory menu extension
     * @param menu parent menu
     * @param player owning {@link Player}
     */
    public AccessoryMenuExtension(@NonNull AbstractContainerMenu menu, @NonNull Player player) {
        this.menu = menu;
        this.accessoryMenu = (IAccessoryMenu) menu;
        this.player = player;
    }

    /**
     * Retrieve the actual {@link AbstractContainerMenu} instance which is also {@link #getAccessoryMenu()}
     * @return container menu bound to the extension interface holding this extension
     */
    public final @NonNull AbstractContainerMenu getMenu() {
        return menu;
    }

    /**
     * Retrieve the {@link IAccessoryMenu} which holds this as the active accessory menu extension
     * @return accessory menu interface holding this extension
     */
    public final @NonNull IAccessoryMenu getAccessoryMenu() {
        return accessoryMenu;
    }

    /**
     * Retrieve the owner of this accessory extension's parent inventory
     * @return owner of the menu linked to the accessory extension
     */
    public final @NonNull Player getPlayer() {
        return player;
    }

    /**
     * Get a list of the accessory slots added to the extension's parent menu.
     * This is stored as to eliminate the need for looping through all the slots just to perform operations on our custom ones
     * @return a list of strictly {@link AccessorySlot}s added with the accessory extension
     * @apiNote You are probably intending to call {@link IAccessoryMenu#getSlots()}
     */
    public final @Nullable ArrayList<@NonNull AccessorySlot> getSlots() {
        return slots;
    }

    /**
     * Initially sets the list for added slots in the accessory extension.
     * This is called internally and should most likely not be replicated
     * @param slots added slots
     */
    public final void setSlots(@NonNull ArrayList<@NonNull AccessorySlot> slots) {
        this.slots = slots;
    }

    /**
     * Determines whether the extension should be shown
     * @return {@code true} if the accessory extension should be shown, {@code false} otherwise
     * @apiNote You are probably intending to call {@link IAccessoryMenu#isAccessoryExtensionVisible()}
     */
    public boolean isVisible() {
        return visible;
    }

    /**
     * Set the visibility of the extension
     * @param value {@code true} to make the extension visible, {@code false} to hide it
     * @apiNote You are probably intending to call {@link IAccessoryMenu#setAccessoryExtensionVisible(boolean)}
     */
    public void setVisible(boolean value) {
        visible = value;

        if (player.level().isClientSide()) {
            OhmegaClientNetworking.sendC2S(new SetExtensionVisiblePacket(value));
        }
    }

    /**
     * Creates an {@link AccessorySlot} to place in the accessory extension
     * @apiNote Due to constraints in how I designed this (on purpose) this will only show changes when on the client, hence,
     * custom slots may only be defined on the client. This behaviour has already been documented in {@link AccessorySlot}
     * @param index the slot index, relative to the accessory extension
     * @param x (initial) x-coordinate of the slot
     * @param y (initial) y-coordinate of the slot
     * @return the default implementation of the accessory slot, change at your will,
     * but know that custom slots will only apply on the client (see above)
     */
    public @NonNull AccessorySlot createSlot(int index, int x, int y) {
        return new AccessorySlot(player, index, x, y);
    }

    /**
     * Add slots to the accessory inventory, these will be displayed in the extension pop-up.
     * You should ensure that you add the correct amount of slots ({@code AccessoryHelper.getSlotTypes().size()})
     * <p>
     * This is called for menu construction (usually) and for every slot change.
     * This includes simple slot accessory type changes, as there is no guarantee that the added slots will be the same
     * @param adder a function reference to {@link AbstractContainerMenu#addSlot(Slot)} with some behaviour automatically handled
     * @param data the {@link AccessoryData} attached to the {@link Player} opening this menu
     * @apiNote This is only called on the logical client, whilst the server specific behaviour is handled internally by Ohmega
     */
    public abstract void addSlots(@NonNull SlotAdder adder, @NonNull AccessoryData data);

    /**
     * A simple interface to add slots to the extension, where other operations have been abstracted away to be handled internally
     */
    public interface SlotAdder {
        /**
         * Adds a slot to the accessory extension, with position relative to the extension itself
         * @param index slot index to add
         * @param x x-coordinate relative to the accessory extension
         * @param y y-coordinate relative to the accessory extension
         * @return the newly added {@link AccessorySlot}
         */
        AccessorySlot add(int index, int x, int y);
    }

    @FunctionalInterface
    public interface Factory<T extends AccessoryMenuExtension> {
        @NonNull T construct(@NonNull AbstractContainerMenu menu, @NonNull Player player);
    }
}
