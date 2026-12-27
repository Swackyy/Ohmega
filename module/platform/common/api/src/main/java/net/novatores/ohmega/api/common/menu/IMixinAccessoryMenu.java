package net.novatores.ohmega.api.common.menu;

import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Do not use if your target menu implements {@link IAccessoryMenu} directly
 * <p>
 * A utility class for {@link IAccessoryMenu}s that are implemented via mixins.
 * This adds default dummy method bodies that throw immediately on calling to provide more explanatory exceptions
 */
public interface IMixinAccessoryMenu extends IAccessoryMenu {
    @Override
    @Nullable
    default WrappedAccessoryMenuExtension<?> getAccessoryExtension() {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }

    @Override
    default void setAccessoryExtension(@NonNull WrappedAccessoryMenuExtension<?> extension) {
        throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK);
    }
}
