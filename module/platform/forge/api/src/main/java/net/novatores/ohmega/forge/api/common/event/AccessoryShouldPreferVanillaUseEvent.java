package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#shouldPreferVanillaUse(ItemStack)}
 */
public final class AccessoryShouldPreferVanillaUseEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryShouldPreferVanillaUseEvent> BUS = EventBus.create(AccessoryShouldPreferVanillaUseEvent.class);

    public final @NonNull ItemStack stack;
    public boolean returnValue;

    @ApiStatus.Internal
    public AccessoryShouldPreferVanillaUseEvent(@NonNull ItemStack stack, boolean original) {
        this.stack = stack;
        this.returnValue = original;
    }
}
