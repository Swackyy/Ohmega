package com.swacky.ohmega.client.command.node;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.swacky.ohmega.api.common.command.CommonCommandHelper;
import com.swacky.ohmega.api.common.command.ICommonCommandSource;
import com.swacky.ohmega.common.command.node.base.AbstractDebugCommand;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;

public final class DebugClientCommand extends AbstractDebugCommand {
    public static <T extends SharedSuggestionProvider> void define(
            CommandBuildContext context, LiteralArgumentBuilder<T> builder, CommonCommandHelper<T> helper) {
        builder
                .then(helper.literal(ELEMENT_DATA)
                        .executes(helper.executor(DebugClientCommand::data))
                        .then(helper.argument(ARGUMENT_INDEX, IntegerArgumentType.integer(0))
                                .executes(helper.executor(DebugClientCommand::dataWithIndex))));
    }

    private static int data(ICommonCommandSource source) throws CommandSyntaxException {
        return doData(source, source.getPlayer(), -1, false);
    }

    private static int dataWithIndex(CommandContext<?> context, ICommonCommandSource source) throws CommandSyntaxException {
        int index = IntegerArgumentType.getInteger(context, ARGUMENT_INDEX);

        return doData(source, source.getPlayer(), index, false);
    }
}
