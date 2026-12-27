package net.novatores.ohmega.api.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.novatores.ohmega.api.common.Ohmega;

public final class OhmegaItemKeys {
    public static final ResourceKey<Item> ANGEL_RING = ResourceKey.create(Registries.ITEM, Ohmega.id("angel_ring"));
}
