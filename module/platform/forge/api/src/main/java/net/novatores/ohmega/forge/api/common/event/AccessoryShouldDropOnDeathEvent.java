package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#shouldDropOnDeath(ItemStack, LivingEntity)}
 */
public final class AccessoryShouldDropOnDeathEvent extends MutableEvent {
    public static final @NonNull EventBus<@NonNull AccessoryShouldDropOnDeathEvent> BUS = EventBus.create(AccessoryShouldDropOnDeathEvent.class);

    public final @NonNull ItemStack stack;
    public final @NonNull LivingEntity entity;
    public boolean returnValue;

    @ApiStatus.Internal
    public AccessoryShouldDropOnDeathEvent(@NonNull ItemStack stack, @NonNull LivingEntity entity, boolean original) {
        this.stack = stack;
        this.entity = entity;
        this.returnValue = original;
    }
}
