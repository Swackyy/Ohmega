package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}
 */
public final class AccessoryTickEvent {
    /**
     * Invoked just after each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}
     */
    @FunctionalInterface
    public interface Post {
        @NonNull Event<@NonNull Post> EVENT = EventFactory.createArrayBacked(Post.class,
                listeners -> (stack, entity) -> {
                    for (@NonNull Post listener : listeners) {
                        listener.process(stack, entity);
                    }
                }
        );

        /**
         * Event callback
         * @param stack the {@link ItemStack} of the worn accessory
         * @param entity the {@link LivingEntity} wearing the accessory
         */
        void process(@NonNull ItemStack stack, @NonNull LivingEntity entity);
    }

    /**
     * Invoked just before each call to {@link IAccessory#accessoryTick(ItemStack, LivingEntity)}, and allows cancelling
     */
    @FunctionalInterface
    public interface Pre {
        @NonNull Event<@NonNull Pre> EVENT = EventFactory.createArrayBacked(Pre.class,
            listeners -> (stack, entity) -> {
                for (@NonNull Pre listener : listeners) {
                    if (listener.process(stack, entity)) {
                        return true;
                    }
                }

                return false;
            }
        );

        /**
         * Event callback
         * @param stack the {@link ItemStack} of the worn accessory
         * @param entity the {@link LivingEntity} wearing the accessory
         * @return {@code true} if the original accessory's {@link IAccessory#accessoryTick(ItemStack, LivingEntity)} should not be called,
         * {@code true} to allow it to continue normally
         */
        boolean process(@NonNull ItemStack stack, @NonNull LivingEntity entity);
    }
}
