package net.novatores.ohmega.api.common.util.struct;

import it.unimi.dsi.fastutil.doubles.DoubleBooleanBiConsumer;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.DoubleSupplier;

/**
 * Non-(un)boxing double implementation of {@link AbstractLazySavedValue}
 */
public final class DoubleLazySavedValue extends AbstractLazySavedValue<@NonNull Double> {
    private final @Nullable DoubleSupplier getter;
    private final @Nullable DoubleBooleanBiConsumer setter;

    private double value;

    /**
     * Construct a new {@link DoubleLazySavedValue}
     * @param getter the initial value supplier
     * @param setter the serialisation value acceptor
     */
    public DoubleLazySavedValue(@Nullable DoubleSupplier getter, @Nullable DoubleBooleanBiConsumer setter) {
        this.getter = getter;
        this.setter = setter;
    }

    /**
     * Construct a new variable-value {@link DoubleLazySavedValue}
     * @param value the initial value to set as
     * @return newly constructed instance
     */
    public static @NonNull DoubleLazySavedValue of(double value) {
        DoubleLazySavedValue instance = new DoubleLazySavedValue(null, null);
        instance.value = value;

        return instance;
    }

    @Deprecated
    @Override
    public @NonNull Double getObject() {
        return get();
    }

    @Deprecated
    @Override
    public void setObject(@Nullable Double value) {
        if (value != null) {
            set(value);
        }
    }

    @Override
    public boolean isSerialisable() {
        return setter != null;
    }

    /**
     * Lazily get the stored value, non-boxed
     * @return the current value if it has already been fetched, else calls the {@link #getter} to initialise to the stored or default value
     */
    public double get() {
        if (!initialised) {
            initialised = true;

            if (getter != null) {
                value = getter.getAsDouble();
            }
        }

        return value;
    }

    /**
     * Sets a value but strictly does not call the serialiser, non-boxed
     * @param value the new value to set to
     */
    public void set(double value) {
        initialised = true;
        this.value = value;
    }

    /**
     * Refreshes the cached value with the {@link #getter} if non-null
     */
    public void pull() {
        if (getter != null) {
            value = getter.getAsDouble();
        }
    }

    /**
     * Calls the serialiser with the currently stored value in memory
     * @param last {@code true} if this is the expected last invocation of this function, {@code false} if not.
     *                         Allows for better optimisation and avoids unwanted {@link #pull()} calls
     */
    public void serialise(boolean last) {
        if (setter != null) {
            setter.accept(value, last);
        }
    }
}
