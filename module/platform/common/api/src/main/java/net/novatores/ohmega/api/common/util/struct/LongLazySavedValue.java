package net.novatores.ohmega.api.common.util.struct;

import it.unimi.dsi.fastutil.longs.LongBooleanBiConsumer;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.LongSupplier;

/**
 * Non-(un)boxing long implementation of {@link AbstractLazySavedValue}
 */
public final class LongLazySavedValue extends AbstractLazySavedValue<@NonNull Long> {
    private final @Nullable LongSupplier getter;
    private final @Nullable LongBooleanBiConsumer setter;

    private long value;

    /**
     * Construct a new {@link LongLazySavedValue}
     * @param getter the initial value supplier
     * @param setter the serialisation value acceptor
     */
    public LongLazySavedValue(@Nullable LongSupplier getter, @Nullable LongBooleanBiConsumer setter) {
        this.getter = getter;
        this.setter = setter;
    }

    /**
     * Construct a new variable-value {@link LongLazySavedValue}
     * @param value the initial value to set as
     * @return newly constructed instance
     */
    public static @NonNull LongLazySavedValue constant(long value) {
        LongLazySavedValue instance = new LongLazySavedValue(null, null);
        instance.value = value;

        return instance;
    }

    @Deprecated
    @Override
    public @NonNull Long getObject() {
        return get();
    }

    @Deprecated
    @Override
    public void setObject(@Nullable Long value) {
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
    public long get() {
        if (!initialised) {
            initialised = true;

            if (getter != null) {
                value = getter.getAsLong();
            }
        }

        return value;
    }

    /**
     * Sets a value but strictly does not call the serialiser, non-boxed
     * @param value the new value to set to
     */
    public void set(long value) {
        initialised = true;
        this.value = value;
    }

    /**
     * Refreshes the cached value with the {@link #getter} if non-null
     */
    public void pull() {
        if (getter != null) {
            value = getter.getAsLong();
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
