package net.novatores.ohmega.client.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.item.ItemArgument;
import net.novatores.ohmega.api.common.command.CommonCommandHelper;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.common.command.node.base.AbstractItemCommand;

public final class ItemClientCommand extends AbstractItemCommand {
    public static <T extends SharedSuggestionProvider> void define(
            CommandBuildContext context, LiteralArgumentBuilder<T> builder, CommonCommandHelper<T> helper) {
        builder
                .then(helper.literal(ELEMENT_TYPE)
                        .then(helper.argument(ARGUMENT_ITEM, ItemArgument.item(context))
                                .executes(helper.executor(ItemClientCommand::type))));
    }

    private static int type(CommandContext<?> context, ICommonCommandSource source) {
        return AbstractItemCommand.type(context, source);
    }
}
