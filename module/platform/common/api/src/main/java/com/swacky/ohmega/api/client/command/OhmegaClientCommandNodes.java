package com.swacky.ohmega.api.client.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.swacky.ohmega.api.client.OhmegaClient;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.command.CommonCommandHelper;
import com.swacky.ohmega.api.common.command.ICommonCommandSource;
import com.swacky.ohmega.api.common.command.OhmegaCommandNodes;
import com.swacky.ohmega.api.common.command.node.CommandNodeConfigurer;
import com.swacky.ohmega.api.util.CommonService;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Class for registering {@code /ohmegac} command nodes, available on the client
 * @apiNote Custom commands should most likely only be used if you are creating an addon for the mod itself, or if you are me :p
 */
public final class OhmegaClientCommandNodes {
    private static final @NonNull Service IMPL = OhmegaClient.loadService(Service.class);
    private static final @NonNull ArrayList<@NonNull Builder> BUILDERS = new ArrayList<>();
    private static final @NonNull ArrayList<@NonNull Pair<@NonNull String, @Nullable String>> HELP_NODES = new ArrayList<>();

    public static void bootstrap() {}

    public static @NonNull String getHelpCommandFeedbackKey() {
        return IMPL.getHelpCommandFeedbackKey();
    }

    /**
     * Constructs a new builder to add nodes upon
     * @param namespace usually your mod ID
     * @return the newly created {@link OhmegaCommandNodes.Builder} instance
     */
    public static Builder of(@NonNull String namespace) {
        return new Builder(namespace);
    }

    /**
     * Used to register client (and common, on client-side) command nodes, called internally, do not call this
     * @param context build context supplied by command registration
     * @param root the root {@code /ohmegac} literal to build on
     */
    public static <T extends SharedSuggestionProvider> void registerNodes(
            @NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<T> root, ICommonCommandSource.@NonNull Factory<T> sourceFactory) {
        CommonCommandHelper<T> helper = new CommonCommandHelper<>(sourceFactory);

        for (Builder builder : BUILDERS) {
            for (Map.Entry<@Nullable String, CommandNodeConfigurer.@NonNull Common> entry : builder.nodes.entrySet()) {
                String nodeKey = entry.getKey();
                LiteralArgumentBuilder<T> node;

                if (nodeKey == null) {
                    node = root;
                } else {
                    node = LiteralArgumentBuilder.literal(nodeKey);
                }

                entry.getValue().define(context, node, helper);

                if (nodeKey != null) {
                    root.then(node);
                }
            }
        }

        String nodeKey = "help";

        HELP_NODES.add(Pair.of(Ohmega.MODID, nodeKey));

        LiteralArgumentBuilder<T> helpNode = LiteralArgumentBuilder.literal(nodeKey);

        IMPL.getHelpCommandNodeConfigurer().define(context, helpNode, helper, HELP_NODES);
        root.then(helpNode);
    }

    /**
     * Builder class to hold a string namespace along with all nodes registered to it
     */
    public static final class Builder {
        private final @NonNull IdentityHashMap<@Nullable String, CommandNodeConfigurer.@NonNull Common> nodes = new IdentityHashMap<>();
        private final @NonNull String namespace;

        private boolean built = false;

        /**
         * Constructs a new builder with the provided namespace, called internally
         * @param namespace usually your mod ID
         */
        private Builder(@NonNull String namespace) {
            this.namespace = namespace;
        }

        /**
         * Register a client command node
         * @param key the root element key that immediately follows {@code /ohmegac}
         * @param configurer a function reference to define the command node, see {@link CommandNodeConfigurer.Common}
         * @return {@code true} if registered successfully, {@code false} otherwise
         * @apiNote If you are wishing to register a common command node,
         * you must call this and also {@link OhmegaCommandNodes.Builder#common(String, CommandNodeConfigurer.Common, boolean)}
         * in a suitable location within your project with the same command
         */
        public Builder client(@Nullable String key, CommandNodeConfigurer.@NonNull Common configurer, boolean hasHelpNode) {
            if (!built) {
                if (!nodes.containsKey(key)) {
                    nodes.put(key, configurer);
                }

                if (hasHelpNode) {
                    HELP_NODES.add(Pair.of(namespace, key));
                }

                return this;
            }

            throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_BUILDER_BUILT);
        }

        /**
         * Locks the builder and registers it, should always be called after adding all of your nodes
         */
        public void buildAndRegister() {
            built = true;

            BUILDERS.add(this);
        }
    }

    public interface HelpNodeConfigurer {
        <T extends SharedSuggestionProvider> void define(
                @NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<T> builder, @NonNull CommonCommandHelper<T> helper,
                @NonNull ArrayList<@NonNull Pair<@NonNull String, @Nullable String>> helpNodes);
    }

    @CommonService
    public interface Service {
        @NonNull String getHelpCommandFeedbackKey();

        @NonNull HelpNodeConfigurer getHelpCommandNodeConfigurer();
    }
}
