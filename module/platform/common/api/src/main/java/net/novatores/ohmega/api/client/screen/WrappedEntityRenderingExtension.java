package net.novatores.ohmega.api.client.screen;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * An immutable decorator class for {@link AccessoryScreenExtension} that wraps (selected) functions with corresponding event invocations.
 * Every entity rendering extension will be wrapped with this class
 * @apiNote To make an entity rendering screen extension,
 * extend from {@link IEntityRenderingExtension} instead on your {@link AccessoryScreenExtension} class.
 * <p>
 * If you are using this class directly for whatever reason,
 * you should most likely be checking the result of {@link #isEntityRendering()} before calling any other methods
 */
public final class WrappedEntityRenderingExtension implements IEntityRenderingExtension {
    private final @Nullable IEntityRenderingExtension inner;

    WrappedEntityRenderingExtension(@NonNull AccessoryScreenExtension<?> extension) {
        if (extension instanceof IEntityRenderingExtension entityRenderingExtension) {
            this.inner = entityRenderingExtension;
        } else {
            this.inner = null;
        }
    }

    @Override
    public boolean isEntityFlipped() {
        return unwrapOrThrow().isEntityFlipped();
    }

    @Override
    public void setFlipEntity(boolean value) {
        unwrapOrThrow().setFlipEntity(value);
    }

    /**
     * Retrieve the internally wrapped raw {@link IEntityRenderingExtension} instance stored within this wrapper
     * @return the wrapped (nullable) {@link IEntityRenderingExtension} instance stored within this class
     * @apiNote Do not use this unless you have good reason
     */
    public @Nullable IEntityRenderingExtension unwrap() {
        return inner;
    }

    /**
     * Retrieve the internally wrapped raw {@link IEntityRenderingExtension} instance stored within this wrapper
     * @return {@code null} if the wrapped base extension implements {@link IEntityRenderingExtension}, otherwise,
     * the wrapped {@link IEntityRenderingExtension} instance stored within this class
     * @apiNote Do not use this unless you have good reason
     */
    public @NonNull IEntityRenderingExtension unwrapOrThrow() {
        if (inner != null) {
            return inner;
        }

        throw new NullPointerException("Entity rendering extension should not be null");
    }

    /**
     * Checks if the wrapped accessory screen extension is an instance of {@link IEntityRenderingExtension}
     * @return {@code true} if the wrapped base class is an instance of {@link IEntityRenderingExtension}, {@code false} otherwise
     * @apiNote This is here as to discourage the general use of {@link #unwrap()}
     */
    public boolean isEntityRendering() {
        return inner != null;
    }
}
