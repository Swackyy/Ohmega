package net.novatores.ohmega.api.common.accessorytype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.network.VarInt;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.Ohmega;

import java.util.ArrayList;
import java.util.Set;

/**
 * Data holder object for the advancement rewards (in the form of additional accessory slots) to grant when completing a given advancement
 */
public final class AdvancementSlotRewards {
    public static final AdvancementSlotRewards EMPTY = new Builder().build();
    public static final Codec<AdvancementSlotRewards> CODEC = Codec.list(Entry.CODEC).xmap(
            entries -> {
                AdvancementSlotRewards rewards = new AdvancementSlotRewards(entries.size());

                for (Entry entry : entries) {
                    rewards.map.put(entry.key, entry.value);
                }

                return rewards;
            }, rewards -> {
                ArrayList<Entry> entries = new ArrayList<>();

                for (Object2IntMap.Entry<Identifier> entry : rewards.map.object2IntEntrySet()) {
                    entries.add(new Entry(entry.getKey(), entry.getIntValue()));
                }

                return entries;
            });

    public static final StreamCodec<ByteBuf, AdvancementSlotRewards> STREAM_CODEC = StreamCodec.of(
            (buf, rewards) -> {
                VarInt.write(buf, rewards.size());

                for (Object2IntMap.Entry<Identifier> entry : rewards.map.object2IntEntrySet()) {
                    Identifier.STREAM_CODEC.encode(buf, entry.getKey());
                    VarInt.write(buf, entry.getIntValue());
                }
            }, buf -> {
                int size = VarInt.read(buf);
                AdvancementSlotRewards rewards = new AdvancementSlotRewards(size);

                for (int i = 0; i < size; i++) {
                    rewards.map.put(Identifier.STREAM_CODEC.decode(buf), VarInt.read(buf));
                }

                return rewards;
            });

    private final Object2IntOpenHashMap<Identifier> map;

    private AdvancementSlotRewards(Object2IntOpenHashMap<Identifier> map) {
        this.map = map;
    }

    private AdvancementSlotRewards(int size) {
        this(new Object2IntOpenHashMap<>(size));
    }

    /**
     * Retrieve the size of the internal map without performing additional operations
     * @return the result of {@link Object2IntOpenHashMap#size()}
     */
    public int size() {
        return map.size();
    }

    /**
     * Retrieve the entries held within the internal map
     * @return a {@link Set} view of the internal map's entries
     */
    public Object2IntMap.FastEntrySet<Identifier> entrySet() {
        return map.object2IntEntrySet();
    }

    private record Entry(Identifier key, int value) {
        private static final Codec<Entry> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                Identifier.CODEC.fieldOf("id").forGetter(Entry::key),
                Codec.INT.fieldOf("amount").forGetter(Entry::value)
        ).apply(builder, Entry::new));
    }

    public static final class Builder {
        private final Object2IntOpenHashMap<Identifier> map = new Object2IntOpenHashMap<>();

        private boolean built = false;

        /**
         * Adds a slot reward entry, granting {@code amount} of slots when completing advancement with ID {@code advancementId}
         * @param advancementId the advancement of which to grant the reward when attained
         * @param amount the number of slots to grant
         * @return this builder instance
         */
        public Builder put(Identifier advancementId, int amount) {
            if (!built) {
                map.put(advancementId, amount);
                return this;
            }

            throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_BUILDER_BUILT);
        }

        /**
         * Locks the builder and constructs it into a completed {@link AdvancementSlotRewards} instance
         * @return the built {@link AdvancementSlotRewards} instance
         */
        public AdvancementSlotRewards build() {
            built = true;

            return new AdvancementSlotRewards(map);
        }
    }
}
