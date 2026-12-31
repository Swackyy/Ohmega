package net.novatores.ohmega.fabric.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onKeybindRelease(ItemStack, Player)}
 */
@FunctionalInterface
public interface AccessoryOnKeybindReleaseEvent {
    @NonNull Event<@NonNull AccessoryOnKeybindReleaseEvent> EVENT = EventFactory.createArrayBacked(AccessoryOnKeybindReleaseEvent.class,
        listeners -> (player, stack) -> {
            boolean shouldNotifyServer = false;

            for (@NonNull AccessoryOnKeybindReleaseEvent listener : listeners) {
                BooleanBooleanPair pair = listener.process(player, stack);

                if (pair.firstBoolean()) {
                    return pair;
                }

                if (pair.secondBoolean()) {
                    shouldNotifyServer = true;
                }
            }

            return BooleanBooleanPair.of(false, shouldNotifyServer);
        }
    );

    /**
     * Event callback
     * @param stack the {@link ItemStack} instance of this accessory in the slot corresponding to the released key-bind
     * @param player the {@link Player} wearing the accessory
     * @return a boolean pair, of which elements correspond with:
     * <ul>
     *     <li>
     *         first: {@code true} for cancelling the event, {@code false} to let it continue
     *     </li>
     *     <li>
     *         second: If cancelled, {@code true} to synchronise this with the server and other clients, {@code false} otherwise.
     *         This will be {@code true} if <strong>any</strong> listener decides to synchronise, not just the last one to be processed
     *     </li>
     * </ul>
     */
    @NonNull BooleanBooleanPair process(@NonNull ItemStack stack, @NonNull Player player);
}
