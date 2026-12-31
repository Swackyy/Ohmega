package net.novatores.ohmega.fabric.common.init;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaDataComponentsImpl implements OhmegaDataComponents.Service {
    private static final DataComponentType<ItemAttributeModifiers> ACCESSORY_ACTIVE_MODIFIERS = register(ACCESSORY_ACTIVE_MODIFIERS_KEY, OhmegaDataComponents.createItemAttributeModifiers());
    private static final DataComponentType<Boolean> ACTIVE = register(ACTIVE_KEY, OhmegaDataComponents.createActive());
    private static final DataComponentType<Integer> SLOT_INDEX = register(SLOT_INDEX_KEY, OhmegaDataComponents.createSlotIndex());
    private static final DataComponentType<ItemAttributeModifiers> SLOT_ACTIVE_MODIFIERS = register(SLOT_ACTIVE_MODIFIERS_KEY, OhmegaDataComponents.createItemAttributeModifiers());

    private static <T> DataComponentType<T> register(String id, DataComponentType<T> type) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Ohmega.id(id), type);
    }

    @Override
    public @NonNull DataComponentType<@NonNull ItemAttributeModifiers> getAccessoryActiveModifiers() {
        return ACCESSORY_ACTIVE_MODIFIERS;
    }

    @Override
    public @NonNull DataComponentType<@NonNull Boolean> getActive() {
        return ACTIVE;
    }

    @Override
    public @NonNull DataComponentType<@NonNull Integer> getSlotIndex() {
        return SLOT_INDEX;
    }

    @Override
    public @NonNull DataComponentType<@NonNull ItemAttributeModifiers> getSlotActiveModifiers() {
        return SLOT_ACTIVE_MODIFIERS;
    }
}
