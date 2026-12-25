package net.novatores.ohmega.api.client.screen;

import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Do not use if your target menu implements {@link IAccessoryScreen} directly
 * <p>
 * A utility class for {@link IAccessoryScreen}s that are implemented via mixins.
 * This adds default dummy method bodies that throw immediately on calling to provide more explanatory exceptions
 */
public interface IMixinAccessoryScreen extends IAccessoryScreen {
    @Override
    @Nullable
    default WrappedAccessoryScreenExtension<?> getAccessoryExtension() {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }

    @Override
    default void setAccessoryExtension(@NonNull WrappedAccessoryScreenExtension<?> extension) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }

    @Override
    default @NonNull LazyPosition getAccessoryExtensionPosition() {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }

    @Override
    default @Nullable LazyPosition getAccessoryExtensionToggleButtonPosition(@NonNull ButtonStyle style) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }
}
