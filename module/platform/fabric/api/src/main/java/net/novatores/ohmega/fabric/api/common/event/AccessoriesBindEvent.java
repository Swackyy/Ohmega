package net.novatores.ohmega.fabric.api.common.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.IAccessory;
import org.jspecify.annotations.NonNull;

/**
 * Even though accessory binding can be done at any point through {@link Accessories#bind(Item, IAccessory)},
 * an event is provided here which is guaranteed to be fired very late in initialisation, including after registration.
 * @apiNote Specifically, this event is fired at the tail of:
 * <ul>
 *     <li>{@link Minecraft#Minecraft(GameConfig)}</li>
 *     <li>{@link MinecraftServer#runServer()}</li>
 * </ul>
 */
@FunctionalInterface
public interface AccessoriesBindEvent {
    @NonNull Event<@NonNull AccessoriesBindEvent> EVENT = EventFactory.createArrayBacked(AccessoriesBindEvent.class,
        listeners -> () -> {
            for (@NonNull AccessoriesBindEvent listener : listeners) {
                listener.process();
            }
        }
    );

    /**
     * Event callback
     */
    void process();
}
