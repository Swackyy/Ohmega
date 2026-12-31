package net.novatores.ohmega.fabric.client.init;

import net.novatores.ohmega.api.client.accessorytype.AccessorySlotKeyMapping;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaKeyMappingsImpl implements OhmegaKeyMappings.Service {
    @Override
    public @NonNull AccessorySlotKeyMapping createSlotMapping(@NonNull String name, int key, int index) {
        return new AccessorySlotKeyMapping(name, key, index);
    }
}
