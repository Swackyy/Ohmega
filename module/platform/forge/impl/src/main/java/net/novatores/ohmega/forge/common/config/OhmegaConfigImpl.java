package net.novatores.ohmega.forge.common.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.novatores.ohmega.api.common.util.struct.BooleanLazySavedValue;
import net.novatores.ohmega.api.common.util.struct.IntLazySavedValue;
import net.novatores.ohmega.api.common.util.struct.LazySavedValue;

@SuppressWarnings("unused")
public class OhmegaConfigImpl {
    protected static BooleanLazySavedValue wrap(ForgeConfigSpec.BooleanValue nativeValue) {
        return new BooleanLazySavedValue(nativeValue::get, (value, last) -> {
            nativeValue.set(value);

            if (last) {
                nativeValue.save();
            }
        });
    }

    protected static IntLazySavedValue wrap(ForgeConfigSpec.IntValue nativeValue) {
        return new IntLazySavedValue(nativeValue::get, (value, last) -> {
            nativeValue.set(value);

            if (last) {
                nativeValue.save();
            }
        });
    }

    protected static <T> LazySavedValue<T> wrap(ForgeConfigSpec.ConfigValue<T> nativeValue) {
        return new LazySavedValue<>(nativeValue, (value, last) -> {
            nativeValue.set(value);

            if (last) {
                nativeValue.save();
            }
        });
    }
}
