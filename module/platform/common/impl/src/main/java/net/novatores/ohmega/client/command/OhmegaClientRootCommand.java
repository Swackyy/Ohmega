package net.novatores.ohmega.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.novatores.ohmega.api.client.command.OhmegaClientCommandNodes;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.command.OhmegaCommandNodes;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class OhmegaClientRootCommand {
    public static <T extends SharedSuggestionProvider> void register(
            CommandDispatcher<T> dispatcher, CommandBuildContext context, ICommonCommandSource.Factory<T> sourceFactory) {
        LiteralArgumentBuilder<T> builder = LiteralArgumentBuilder.literal(Ohmega.MODID + 'c');

        OhmegaClientCommandNodes.registerNodes(context, builder, sourceFactory);
        OhmegaCommandNodes.registerCommonNodes(context, builder, sourceFactory);
        dispatcher.register(builder);
    }
}
