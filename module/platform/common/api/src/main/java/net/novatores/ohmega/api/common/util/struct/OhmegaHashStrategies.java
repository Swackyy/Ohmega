package net.novatores.ohmega.api.common.util.struct;

import it.unimi.dsi.fastutil.Hash;

public final class OhmegaHashStrategies {
    private static final Hash.Strategy<Object> IDENTITY = new Hash.Strategy<>() {
        @Override
        public int hashCode(Object object) {
            return System.identityHashCode(object);
        }

        @Override
        public boolean equals(Object a, Object b) {
            return a == b;
        }
    };

    @SuppressWarnings("unchecked")
    public static <T> Hash.Strategy<T> identity() {
        return (Hash.Strategy<T>) IDENTITY;
    }
}
