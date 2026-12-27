package net.novatores.ohmega.api.common.item;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

/**
 * Context for when an accessory is equipped or un-equipped, provided for certain methods and events.
 * @apiNote A boolean {@link #isMutateSafe()} is provided to state whether it is generally considered safe to either cancel,
 * or heavily modify changes occurring with the provided context. The value of this does not technically change anything internally
 */
public enum AccessoryContext implements StringRepresentable {
    ADVANCEMENT("advancement", true),
    ATTACH("attach", false),
    COMMAND("command", true),
    CONFIG("config", true),
    DEATH("death", false),
    DISPENSE("dispense", true),
    RESIZE("resize", false),
    USE_HELD("use_held", true),
    SLOT("slot", false),
    SYNC("sync", false),
    UNKNOWN("unknown", false);

    private static final AccessoryContext[] VALUES = values();

    public static final @NonNull Codec<AccessoryContext> CODEC = StringRepresentable.fromEnum(() -> VALUES);

    public static final @NonNull StreamCodec<ByteBuf, AccessoryContext> STREAM_CODEC = ByteBufCodecs.idMapper(
            ordinal -> VALUES[ordinal],
            AccessoryContext::ordinal);

    private final @NonNull String name;
    private final boolean mutateSafe;

    AccessoryContext(@NonNull String name, boolean mutateSafe) {
        this.name = name;
        this.mutateSafe = mutateSafe;
    }

    @Override
    public @NonNull String getSerializedName() {
        return name;
    }

    /**
     * Whether modification of changes with this context is safe
     * @return {@code true} if modifying changes with this context is probably safe, {@code false} otherwise
     */
    public boolean isMutateSafe() {
        return mutateSafe;
    }
}
