package net.novatores.ohmega.forge.client.renderer.duck;

import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.forge.client.renderer.RenderStateDataKey;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface LivingEntityRenderStateExtension {
    default <T> @Nullable T ohmega$getData(@NonNull RenderStateDataKey<T> key) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }

    default <T> void ohmega$setData(@NonNull RenderStateDataKey<T> key, @NonNull T value) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }
}
