package net.novatores.ohmega.api.common.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Mostly internal class to handle the sending of Ohmega-specific packets from server to client
 */
public final class OhmegaNetworking {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaNetworking() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Sends a packet from server to client
     * @param packet the packet to send
     * @apiNote There is no guarantee that this will work for non-Ohmega packets, use the correct sending utilities instead
     */
    public static void sendS2C(ServerPlayer receiver, CustomPacketPayload packet) {
        IMPL.sendS2C(receiver, packet);
    }

    @LoaderService
    public interface Service {
        void sendS2C(@NonNull ServerPlayer receiver, @NonNull CustomPacketPayload packet);
    }
}
