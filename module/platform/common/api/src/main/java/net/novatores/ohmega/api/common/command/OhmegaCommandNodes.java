package net.novatores.ohmega.api.common.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.command.OhmegaClientCommandNodes;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.node.CommandNodeConfigurer;
import net.novatores.ohmega.api.common.util.CommonService;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Class for registering {@code /ohmega} command nodes, available on both client and server
 * @apiNote Custom commands should most likely only be used if you are creating an addon for the mod itself, or if you are me :p
 */
public final class OhmegaCommandNodes {
    private static final @NonNull Service IMPL = OhmegaClient.loadService(Service.class);
    private static final @NonNull ArrayList<@NonNull Builder> BUILDERS = new ArrayList<>();
    private static final @NonNull ArrayList<@NonNull Pair<@NonNull String, @Nullable String>> HELP_NODES = new ArrayList<>();

    private OhmegaCommandNodes() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    public static @NonNull String getHelpCommandFeedbackKey() {
        return IMPL.getHelpCommandFeedbackKey();
    }

    /**
     * Constructs a new builder to add nodes upon
     * @param namespace usually your mod ID
     * @return the newly created {@link Builder} instance
     */
    public static Builder of(@NonNull String namespace) {
        return new Builder(namespace);
    }

    @ApiStatus.Internal
    public static <T extends SharedSuggestionProvider> void registerCommonNodes(
            @NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<T> root, ICommonCommandSource.@NonNull Factory<T> sourceFactory) {
        CommonCommandHelper<T> helper = new CommonCommandHelper<>(sourceFactory);

        for (Builder builder : BUILDERS) {
            for (Map.Entry<@Nullable String, CommandNodeConfigurer.@NonNull Common> entry : builder.commonNodes.entrySet()) {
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
    }

    @ApiStatus.Internal
    public static void registerServerNodes(@NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<CommandSourceStack> root) {
        for (Builder builder : BUILDERS) {
            for (Map.Entry<@Nullable String, CommandNodeConfigurer.@NonNull Server> entry : builder.serverNodes.entrySet()) {
                String nodeKey = entry.getKey();
                LiteralArgumentBuilder<CommandSourceStack> node;

                if (nodeKey == null) {
                    node = root;
                } else {
                    node = LiteralArgumentBuilder.literal(nodeKey);
                }

                entry.getValue().define(context, node);

                if (nodeKey != null) {
                    root.then(node);
                }
            }
        }

        String nodeKey = "help";

        HELP_NODES.add(Pair.of(Ohmega.MODID, nodeKey));

        LiteralArgumentBuilder<CommandSourceStack> helpNode = Commands.literal(nodeKey);

        IMPL.getHelpCommandNodeConfigurer().define(context, helpNode, HELP_NODES);
        root.then(helpNode);
    }

    /**
     * Builder class to hold a string namespace along with all nodes registered to it
     */
    public static final class Builder {
        private final @NonNull IdentityHashMap<@Nullable String, CommandNodeConfigurer.@NonNull Common> commonNodes = new IdentityHashMap<>();
        private final @NonNull IdentityHashMap<@Nullable String, CommandNodeConfigurer.@NonNull Server> serverNodes = new IdentityHashMap<>();
        private final @NonNull String namespace;

        private boolean built = false;

        private Builder(@NonNull String namespace) {
            this.namespace = namespace;
        }

        /**
         * Registers a common command node
         * @param key the root element key that immediately follows {@code /ohmega}
         * @param configurer a function reference to define the command node, see {@link CommandNodeConfigurer.Common}
         * @return {@code true} if registered successfully, {@code false} otherwise
         * @apiNote
         * <ul>
         *     <li>
         *         This only registers the common node on the {@code /ohmega} command so it can be run on the server.
         *         You should additionally call {@link OhmegaClientCommandNodes.Builder#client(String, CommandNodeConfigurer.Common, boolean)}
         *         in a suitable location within your project with the same command
         *     </li>
         *     <li>
         *         Using a {@code null} key is not recommended and should only be done if you have good reason.
         *         If two commands are registered with the same key, including {@code null}, the last invocation will take priority
         *     </li>
         * </ul>
         */
        public Builder common(@Nullable String key, CommandNodeConfigurer.@NonNull Common configurer, boolean hasHelpNode) {
            if (!built) {
                if (!commonNodes.containsKey(key)) {
                    commonNodes.put(key, configurer);
                }

                if (hasHelpNode && key != null) {
                    HELP_NODES.add(Pair.of(namespace, key));
                }

                return this;
            }

            throw new IllegalStateException(Ohmega.EXCEPTION_MESSAGE_BUILDER_BUILT);
        }

        /**
         * Registers a server-only command node
         * @param key the root element key that immediately follows {@code /ohmega}
         * @param configurer a function reference to define the command node, see {@link CommandNodeConfigurer.Server}
         * @return {@code true} if registered successfully, {@code false} otherwise
         * @apiNote Using a {@code null} key is not recommended and should only be done if you have good reason.
         * If two commands are registered with the same key, including {@code null}, the last invocation will take priority
         */
        public Builder server(@Nullable String key, CommandNodeConfigurer.@NonNull Server configurer, boolean hasHelpNode) {
            if (!built) {
                if (!serverNodes.containsKey(key)) {
                    serverNodes.put(key, configurer);
                }

                if (hasHelpNode && key != null) {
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

    @FunctionalInterface
    public interface HelpNodeConfigurer {
        void define(
                @NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<CommandSourceStack> builder,
                @NonNull ArrayList<@NonNull Pair<@NonNull String, @Nullable String>> helpNodes);
    }

    @CommonService
    public interface Service {
        @NonNull String getHelpCommandFeedbackKey();

        @NonNull HelpNodeConfigurer getHelpCommandNodeConfigurer();
    }
}
