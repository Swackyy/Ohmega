package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}
 */
public sealed interface AccessoryTickEvent {
    /**
     * Invoked just after each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}
     * @param stack the {@link ItemStack} of the worn accessory
     * @param entity the {@link LivingEntity} wearing the accessory
     */
    record Post(@NonNull ItemStack stack, @NonNull LivingEntity entity) implements AccessoryTickEvent, RecordEvent {
        public static final @NonNull EventBus<@NonNull Post> BUS = EventBus.create(Post.class);

        @ApiStatus.Internal
        public Post {}
    }

    /**
     * Invoked just before each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}, and allows cancelling
     * @param stack the {@link ItemStack} of the worn accessory
     * @param entity the {@link LivingEntity} wearing the accessory
     */
    record Pre(@NonNull ItemStack stack, @NonNull LivingEntity entity) implements AccessoryTickEvent, RecordEvent, Cancellable {
        public static final @NonNull CancellableEventBus<@NonNull Pre> BUS = CancellableEventBus.create(Pre.class);

        @ApiStatus.Internal
        public Pre {}
    }
}
