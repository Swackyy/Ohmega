package net.novatores.ohmega.fabric.common.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.novatores.ohmega.api.common.init.OhmegaItemKeys;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.common.item.AngelRing;
import org.jspecify.annotations.NonNull;

import java.util.function.Function;

@SuppressWarnings("unused")
public final class OhmegaItemsImpl implements OhmegaItems.Service {
    private static final Item ANGEL_RING = register(OhmegaItemKeys.ANGEL_RING, AngelRing::new, OhmegaItems.getAngelRingProperties());

    private static <T extends Item> T register(ResourceKey<Item> key, Function<Item.Properties, T> function, Item.Properties props) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                key,
                function.apply(props.setId(key)));
    }

    @Override
    public @NonNull Item getAngelRing() {
        return ANGEL_RING;
    }
}
