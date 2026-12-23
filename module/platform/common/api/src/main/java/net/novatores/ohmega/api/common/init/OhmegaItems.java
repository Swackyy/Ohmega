package net.novatores.ohmega.api.common.init;

import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Holds Ohmega's registered items
 */
public final class OhmegaItems {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaItems() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Retrieve the bundled example/test angel ring accessory item
     * @return the singleton item instance for the bundled angel ring accessory
     */
    public static Item getAngelRing() {
        return IMPL.getAngelRing();
    }

    @ApiStatus.Internal
    public static Item.Properties getAngelRingProperties() {
        return new Item.Properties()
                .component(OhmegaDataComponents.getAccessoryActiveModifiers(), ItemAttributeModifiers.builder()
                        .add(Attributes.MAX_HEALTH, new AttributeModifier(
                                Ohmega.id(Ohmega.id(Service.ANGEL_RING_KEY).toLanguageKey() + ".effect.health_boost"),
                                4,
                                AttributeModifier.Operation.ADD_VALUE
                        ), EquipmentSlotGroup.ANY)
                        .build())
                .attributes(ItemAttributeModifiers.builder()
                        .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(
                                Ohmega.id(Ohmega.id(Service.ANGEL_RING_KEY).toLanguageKey() + ".effect.strength"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ), EquipmentSlotGroup.ANY)
                        .build())
                .stacksTo(1);
    }

    @LoaderService
    public interface Service {
        String ANGEL_RING_KEY = "angel_ring";

        Item getAngelRing();
    }
}
