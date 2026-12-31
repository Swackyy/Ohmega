package net.novatores.ohmega.fabric.common.init;

import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.advancement.trigger.AccessoryChangeTrigger;
import net.novatores.ohmega.api.common.init.OhmegaCriteriaTriggers;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaCriteriaTriggersImpl implements OhmegaCriteriaTriggers.Service {
    private static final AccessoryChangeTrigger ACCESSORY_CHANGE = register(ACCESSORY_CHANGE_KEY, AccessoryChangeTrigger.INSTANCE);

    private static <T extends CriterionTrigger<?>> T register(String id, T trigger) {
        return Registry.register(BuiltInRegistries.TRIGGER_TYPES, Ohmega.id(id), trigger);
    }

    @Override
    public @NonNull AccessoryChangeTrigger getAccessoryChange() {
        return ACCESSORY_CHANGE;
    }
}
