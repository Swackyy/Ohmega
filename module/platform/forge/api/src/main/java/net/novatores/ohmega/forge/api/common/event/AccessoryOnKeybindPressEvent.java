package net.novatores.ohmega.forge.api.common.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.event.MutableEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onKeybindPress(ItemStack, Player)}
 */
public final class AccessoryOnKeybindPressEvent extends MutableEvent implements Cancellable {
    public static final @NonNull CancellableEventBus<@NonNull AccessoryOnKeybindPressEvent> BUS = CancellableEventBus.create(
            AccessoryOnKeybindPressEvent.class);

    public final @NonNull ItemStack stack;
    public final @NonNull Player player;
    public boolean shouldNotifyServer = false;

    @ApiStatus.Internal
    public AccessoryOnKeybindPressEvent(@NonNull ItemStack stack, @NonNull Player player) {
        this.stack = stack;
        this.player = player;
    }
}
