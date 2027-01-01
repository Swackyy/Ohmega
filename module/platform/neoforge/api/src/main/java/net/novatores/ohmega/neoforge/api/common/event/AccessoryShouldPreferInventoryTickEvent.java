package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#shouldPreferInventoryTick(ItemStack)}
 */
public final class AccessoryShouldPreferInventoryTickEvent extends Event {
    public final @NonNull ItemStack stack;
    public boolean returnValue;

    @ApiStatus.Internal
    public AccessoryShouldPreferInventoryTickEvent(@NonNull ItemStack stack, boolean original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
