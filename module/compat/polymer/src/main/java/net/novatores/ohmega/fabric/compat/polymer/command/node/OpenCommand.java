
package net.novatores.ohmega.fabric.compat.polymer.command.node;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.novatores.ohmega.fabric.compat.polymer.AccessorySGui;

public final class OpenCommand {
    public static final String ELEMENT_ROOT = "open";

    public static void define(CommandBuildContext context, LiteralArgumentBuilder<CommandSourceStack> builder) {
        builder.executes(OpenCommand::open);
    }

    private static int open(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack source = context.getSource();

        if (source.isPlayer()) {
            AccessorySGui.open(source.getPlayer());
        }

        return Command.SINGLE_SUCCESS;
    }
}
