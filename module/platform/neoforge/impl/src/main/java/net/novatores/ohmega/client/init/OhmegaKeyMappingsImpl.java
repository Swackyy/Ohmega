package net.novatores.ohmega.client.init;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaKeyMappingsImpl implements OhmegaKeyMappings.Service {
    @Override
    public @NonNull KeyMapping createMapping(@NonNull String name, int key) {
        return new OhmegaKeyMapping(name, key);
    }

    @Override
    public boolean isInstance(@NonNull KeyMapping other) {
        return other instanceof OhmegaKeyMapping;
    }

    private static class OhmegaKeyMapping extends KeyMapping {
        public OhmegaKeyMapping(String name, int key) {
            super(name, KeyConflictContext.IN_GAME, InputConstants.Type.KEYSYM, key, OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS);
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
