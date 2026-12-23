package net.novatores.ohmega.api.client.screen;

import net.novatores.ohmega.api.common.util.struct.IntLazySavedValue;
import org.jspecify.annotations.NonNull;

/**
 * Represents a general position with mutable {@code x} and {@code y} component,
 * held in the form of {@link IntLazySavedValue}s to allow for serialisation
 * @param x {@link IntLazySavedValue} instance for the x-coordinate
 * @param y {@link IntLazySavedValue} instance for the y-coordinate
 */
public record LazyPosition(@NonNull IntLazySavedValue x, @NonNull IntLazySavedValue y) {
    /**
     * Constructs a new {@link LazyPosition} with non-serialisable {@code x} and {@code y} values
     * @param x initial x value
     * @param y initial y value
     */
    public LazyPosition(int x, int y) {
        this(IntLazySavedValue.of(x), IntLazySavedValue.of(y));
    }

    /**
     * Sets the {@code x} and {@code y} values to new values
     * @param x new {@code x} value
     * @param y new {@code y} value
     */
    public void set(int x, int y) {
        this.x.set(x);
        this.y.set(y);
    }

    /**
     * Check if both the {@link #x} and {@link #y} can be serialised
     * @return {@code true} if both the values are serialisable, {@code false} otherwise
     */
    public boolean isSerialisable() {
        return x.isSerialisable() && y.isSerialisable();
    }
}
