package net.novatores.ohmega.neoforge.common.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.novatores.ohmega.api.common.util.struct.BooleanLazySavedValue;
import net.novatores.ohmega.api.common.util.struct.IntLazySavedValue;
import net.novatores.ohmega.api.common.util.struct.LazySavedValue;

public class OhmegaConfigImpl {
    protected static BooleanLazySavedValue wrap(ModConfigSpec.BooleanValue nativeValue) {
        return new BooleanLazySavedValue(nativeValue::get, (value, last) -> {
            nativeValue.set(value);

            if (last) {
                nativeValue.save();
            }
        });
    }

    protected static IntLazySavedValue wrap(ModConfigSpec.IntValue nativeValue) {
        return new IntLazySavedValue(nativeValue::get, (value, last) -> {
            nativeValue.set(value);

            if (last) {
                nativeValue.save();
            }
        });
    }

    protected static <T> LazySavedValue<T> wrap(ModConfigSpec.ConfigValue<T> nativeValue) {
        return new LazySavedValue<>(nativeValue, (value, last) -> {
            nativeValue.set(value);

            if (last) {
                nativeValue.save();
            }
        });
    }
}
