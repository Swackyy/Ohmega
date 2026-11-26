package com.swacky.ohmega.client.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.swacky.ohmega.api.common.command.CommonCommandHelper;
import com.swacky.ohmega.api.common.command.ICommonCommandSource;
import com.swacky.ohmega.common.command.node.base.AbstractItemCommand;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.item.ItemArgument;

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
