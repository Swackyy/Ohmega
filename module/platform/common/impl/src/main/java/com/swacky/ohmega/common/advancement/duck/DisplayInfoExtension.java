package com.swacky.ohmega.common.advancement.duck;

import com.swacky.ohmega.api.common.Ohmega;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public interface DisplayInfoExtension {
    default void ohmega$setAdvancementId(@NonNull Identifier id) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }
}
