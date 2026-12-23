package net.novatores.ohmega.common.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.common.command.node.base.AbstractHelpCommand;

import java.util.ArrayList;

public final class HelpCommand extends AbstractHelpCommand {
    public static final String ROOT_FEEDBACK = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).feedback(FEEDBACK_KEY);

    public static void define(CommandBuildContext context, LiteralArgumentBuilder<CommandSourceStack> builder, ArrayList<Pair<String, String>> helpNodes) {
        define(builder, ROOT_FEEDBACK, helpNodes, Commands::literal, source -> source::sendSuccess);
    }
}
