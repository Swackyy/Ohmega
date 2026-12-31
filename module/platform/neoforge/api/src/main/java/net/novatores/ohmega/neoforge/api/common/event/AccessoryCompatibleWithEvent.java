package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#compatibleWith(ItemStack, ItemStack)}
 */
public final class AccessoryCompatibleWithEvent extends Event {
    public final @NonNull ItemStack stack;
    public final @NonNull ItemStack other;
    public boolean returnValue;

    @ApiStatus.Internal
    public AccessoryCompatibleWithEvent(@NonNull ItemStack stack, @NonNull ItemStack other, boolean original) {
        this.stack = stack;
        this.other = other;
        this.returnValue = original;
    }
}
