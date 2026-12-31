package net.novatores.ohmega.api.client.accessorytype;

import net.minecraft.client.KeyMapping;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import org.jetbrains.annotations.ApiStatus;

/**
 * An extension for {@link KeyMapping}s that apply only to accessory slot mappings, used to hold the corresponding slot index
 * @apiNote Keeping a cached reference to this is not recommended, as the entire accessory slot key-mapping list is rebuilt when changes are made
 */
@ApiStatus.NonExtendable
public class AccessorySlotKeyMapping extends KeyMapping {
    private final int index;

    @ApiStatus.Internal
    public AccessorySlotKeyMapping(String name, int keysym, int index) {
        super(name, keysym, OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS);

        this.index = index;
    }

    /**
     * Retrieve the slot index corresponding to this mapping
     * @return the corresponding index for the slot for which this mapping represents being bound
     */
    public int getIndex() {
        return index;
    }
}
