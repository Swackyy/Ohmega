package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}
 */
public abstract sealed class AccessoryTickEvent extends Event {
    public final @NonNull ItemStack stack;
    public final @NonNull LivingEntity entity;

    @ApiStatus.Internal
    public AccessoryTickEvent(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        this.entity = entity;
        this.stack = stack;
    }

    /**
     * Invoked just after each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}
     */
    public static final class Post extends AccessoryTickEvent {
        @ApiStatus.Internal
        public Post(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
            super(stack, entity);
        }
    }

    /**
     * Invoked just before each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}, and allows cancelling
     */
    public static final class Pre extends AccessoryTickEvent implements ICancellableEvent {
        @ApiStatus.Internal
        public Pre(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
            super(stack, entity);
        }
    }
}
