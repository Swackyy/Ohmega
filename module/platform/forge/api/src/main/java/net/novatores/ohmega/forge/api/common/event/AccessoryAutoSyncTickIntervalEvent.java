package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#autoSyncTickInterval(ItemStack)}
 */
public final class AccessoryAutoSyncTickIntervalEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryAutoSyncTickIntervalEvent> BUS = EventBus.create(AccessoryAutoSyncTickIntervalEvent.class);

    public final @NonNull ItemStack stack;
    public byte returnValue;

    @ApiStatus.Internal
    public AccessoryAutoSyncTickIntervalEvent(@NonNull ItemStack stack, byte original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
