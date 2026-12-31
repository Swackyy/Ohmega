package net.novatores.ohmega.neoforge.client.init;

import net.minecraft.network.chat.Component;
import net.novatores.ohmega.api.client.accessorytype.AccessorySlotKeyMapping;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaKeyMappingsImpl implements OhmegaKeyMappings.Service {
    @Override
    public @NonNull AccessorySlotKeyMapping createSlotMapping(@NonNull String name, int key, int index) {
        return new NeoForge_AccessorySlotKeyMapping(name, key, index);
    }

    private static class NeoForge_AccessorySlotKeyMapping extends AccessorySlotKeyMapping {
        public NeoForge_AccessorySlotKeyMapping(String name, int keysym, int index) {
            super(name, keysym, index);
        }

        @Override
        public @NonNull Component getDisplayName() {
            String key = this.getName();
            int index = key.lastIndexOf('_');

            return Component.translatable(
                    "key." + Ohmega.MODID + ".accessory_type",
                    Component.translatable(key.substring(0, index).replace("key", Ohmega.MODID + ".accessory_type")),
                    Integer.parseInt(key.substring(index + 1)) + 1);
        }
    }
}
