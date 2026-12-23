package net.novatores.ohmega.common.advancement.duck;

import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

public interface DisplayInfoExtension {
    default void ohmega$setAdvancementId(@NonNull Identifier id) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }
}
