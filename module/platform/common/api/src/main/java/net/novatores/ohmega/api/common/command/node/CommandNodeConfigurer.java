package net.novatores.ohmega.api.common.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.novatores.ohmega.api.client.command.OhmegaClientCommandNodes;
import net.novatores.ohmega.api.common.command.CommonCommandHelper;
import net.novatores.ohmega.api.common.command.OhmegaCommandNodes;
import org.jspecify.annotations.NonNull;

/**
 * Represents an extra node to add to the {@code /ohmega} command.
 * Use {@link OhmegaCommandNodes} and {@link OhmegaClientCommandNodes} to register your command nodes
 */
public final class CommandNodeConfigurer {
    private CommandNodeConfigurer() {}

    @FunctionalInterface
    public interface Common {
        <T extends SharedSuggestionProvider> void define(
                @NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<T> builder, @NonNull CommonCommandHelper<T> helper);
    }

    @FunctionalInterface
    public interface Server {
        void define(@NonNull CommandBuildContext context, @NonNull LiteralArgumentBuilder<CommandSourceStack> builder);
    }
}
