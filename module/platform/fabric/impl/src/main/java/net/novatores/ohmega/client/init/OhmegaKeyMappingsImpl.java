package net.novatores.ohmega.client.init;

import net.minecraft.client.KeyMapping;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;

@SuppressWarnings("unused")
public final class OhmegaKeyMappingsImpl implements OhmegaKeyMappings.Service {
    @Override
    public KeyMapping createMapping(String name, int key) {
        return new OhmegaKeyMapping(name, key);
    }

    @Override
    public boolean isInstance(KeyMapping other) {
        return other instanceof OhmegaKeyMapping;
    }

    private static class OhmegaKeyMapping extends KeyMapping {
        public OhmegaKeyMapping(String name, int key) {
            super(name, key, OhmegaKeyMappings.CATEGORY_ACCESSORY_TYPES);
        }
    }
}
