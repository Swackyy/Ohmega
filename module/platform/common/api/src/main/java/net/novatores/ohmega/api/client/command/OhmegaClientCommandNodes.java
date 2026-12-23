package net.novatores.ohmega.api.client.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommonCommandHelper;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.command.OhmegaCommandNodes;
import net.novatores.ohmega.api.common.command.node.CommandNodeConfigurer;
import net.novatores.ohmega.api.common.util.CommonService;
import org.jetbrains.annotations.ApiStatus;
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

    private OhmegaClientCommandNodes() {}

    @ApiStatus.Internal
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

    @ApiStatus.Internal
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

        private Builder(@NonNull String namespace) {
            this.namespace = namespace;
        }

        /**
         * Registers a client command node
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

    @ApiStatus.Internal
    @FunctionalInterface
    public interface HelpNodeConfigurer {
        @ApiStatus.Internal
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
