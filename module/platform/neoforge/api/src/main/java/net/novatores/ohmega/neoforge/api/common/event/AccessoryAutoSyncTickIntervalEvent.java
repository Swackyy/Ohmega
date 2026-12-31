package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#autoSyncTickInterval(ItemStack)}
 */
public final class AccessoryAutoSyncTickIntervalEvent extends Event {
    public final @NonNull ItemStack stack;
    public byte returnValue;

    @ApiStatus.Internal
    public AccessoryAutoSyncTickIntervalEvent(@NonNull ItemStack stack, byte original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
