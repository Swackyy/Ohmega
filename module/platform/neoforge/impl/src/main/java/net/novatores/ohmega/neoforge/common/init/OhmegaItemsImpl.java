package net.novatores.ohmega.neoforge.common.init;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.init.OhmegaItemKeys;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.common.item.AngelRing;
import org.jspecify.annotations.NonNull;

import java.util.function.Function;
import java.util.function.Supplier;

public final class OhmegaItemsImpl implements OhmegaItems.Service {
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Ohmega.MODID);

    private static final DeferredItem<@NonNull Item> ANGEL_RING = register(OhmegaItemKeys.ANGEL_RING, AngelRing::new, OhmegaItems::getAngelRingProperties);

    private static <T extends Item> DeferredItem<T> register(ResourceKey<Item> key, Function<Item.Properties, T> function,
                                                             Supplier<Item.Properties> supplier) {
        return ITEMS.registerItem(key.identifier().getPath(), function, supplier);
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }

    @Override
    public @NonNull Item getAngelRing() {
        return ANGEL_RING.value();
    }
}
