package net.novatores.ohmega.neoforge.api.common.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked for each call to {@link IAccessory#onKeybindRelease(ItemStack, Player)}
 */
public final class AccessoryOnKeybindReleaseEvent extends Event implements ICancellableEvent {
    public final @NonNull ItemStack stack;
    public final @NonNull Player player;
    public boolean shouldNotifyServer = false;

    @ApiStatus.Internal
    public AccessoryOnKeybindReleaseEvent(@NonNull ItemStack stack, @NonNull Player player) {
        this.stack = stack;
        this.player = player;
    }
}
