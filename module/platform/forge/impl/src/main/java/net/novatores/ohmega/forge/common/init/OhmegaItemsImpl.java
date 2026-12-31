package net.novatores.ohmega.forge.common.init;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.init.OhmegaItemKeys;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.common.item.AngelRing;
import org.jspecify.annotations.NonNull;

import java.util.function.Function;
import java.util.function.Supplier;

public final class OhmegaItemsImpl implements OhmegaItems.Service {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Ohmega.MODID);

    private static final RegistryObject<Item> ANGEL_RING = register(OhmegaItemKeys.ANGEL_RING, AngelRing::new, OhmegaItems::getAngelRingProperties);

    private static <T extends Item> RegistryObject<T> register(ResourceKey<Item> key, Function<Item.Properties, T> function,
                                                               Supplier<Item.Properties> supplier) {
        return ITEMS.register(key.identifier().getPath(), () -> function.apply(supplier.get().setId(key)));
    }

    public static void register(BusGroup group) {
        ITEMS.register(group);
    }

    @Override
    public @NonNull Item getAngelRing() {
        return ANGEL_RING.get();
    }
}
