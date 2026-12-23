package net.novatores.ohmega.common.command.node.base;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.novatores.ohmega.api.common.command.CommandSuccessReference;

import java.util.ArrayList;
import java.util.function.Function;

public abstract class AbstractHelpCommand {
    public static final String ELEMENT_ROOT = "help";

    protected static final String FEEDBACK_KEY = "dynamic";

    protected static <T extends SharedSuggestionProvider> void define(
            LiteralArgumentBuilder<T> builder, String feedbackKey, ArrayList<Pair<String, String>> helpNodes,
            Function<String, LiteralArgumentBuilder<T>> literalFactory, Function<T, CommandSuccessReference> successReferenceFactory) {
        for (Pair<String, String> pair : helpNodes) {
            String nodeKey = pair.second();

            builder
                    .then(literalFactory.apply(nodeKey)
                            .executes(context -> help(successReferenceFactory.apply(context.getSource()), feedbackKey, pair.first(), nodeKey)));
        }
    }

    private static int help(CommandSuccessReference successReference, String feedbackKey, String namespace, String nodeKey) {
        successReference.sendSuccess(() -> Component.translatable(feedbackKey + '.' + namespace + '.' + nodeKey), false);
        return Command.SINGLE_SUCCESS;
    }
}
