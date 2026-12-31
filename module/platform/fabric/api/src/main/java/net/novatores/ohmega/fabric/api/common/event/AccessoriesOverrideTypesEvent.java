package net.novatores.ohmega.fabric.api.common.event;

import it.unimi.dsi.fastutil.booleans.BooleanObjectPair;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.Item;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import org.jspecify.annotations.NonNull;

import java.util.Map;

/**
 * Event that allows manipulating the effective accessory types for items by overriding them
 */
@FunctionalInterface
public interface AccessoriesOverrideTypesEvent {
    @NonNull Event<@NonNull AccessoriesOverrideTypesEvent> EVENT = EventFactory.createArrayBacked(AccessoriesOverrideTypesEvent.class,
        listeners -> map -> {
            for (@NonNull AccessoriesOverrideTypesEvent listener : listeners) {
                listener.process(map);
            }
        }
    );

    /**
     * Event callback
     * @param map a map of {@link Item}s to their overrides.
     *            The boolean part of the pairing represents a hard/soft state of overriding, corresponding to this behaviour:
     *            <ul>
     *                <li>
     *                    {@code true}: the type will always be overridden
     *                </li>
     *                <li>
     *                    {@code false}: the type will only be overridden given that the {@link Item} key is not already associated with an accessory type
     *                </li>
     *            </ul>
     */
    void process(@NonNull Map<@NonNull Item, @NonNull BooleanObjectPair<@NonNull AccessoryType>> map);
}
