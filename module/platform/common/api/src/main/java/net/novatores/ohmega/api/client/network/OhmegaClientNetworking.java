package net.novatores.ohmega.api.client.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.common.util.LoaderService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Mostly internal class to handle the sending of Ohmega-specific packets from client to server
 */
public final class OhmegaClientNetworking {
    private static final @NonNull Service IMPL = OhmegaClient.loadService(Service.class);

    private OhmegaClientNetworking() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Sends a packet from client to server
     * @param packet the packet to send
     * @apiNote There is no guarantee that this will work for non-Ohmega packets, use the correct sending utilities instead
     */
    public static void sendC2S(CustomPacketPayload packet) {
        IMPL.sendC2S(packet);
    }

    @LoaderService
    public interface Service {
        void sendC2S(@NonNull CustomPacketPayload packet);
    }
}
