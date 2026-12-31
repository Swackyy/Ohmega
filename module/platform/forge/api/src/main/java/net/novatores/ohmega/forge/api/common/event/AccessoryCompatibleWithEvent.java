package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#compatibleWith(ItemStack, ItemStack)}
 */
public final class AccessoryCompatibleWithEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryCompatibleWithEvent> BUS = EventBus.create(AccessoryCompatibleWithEvent.class);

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
