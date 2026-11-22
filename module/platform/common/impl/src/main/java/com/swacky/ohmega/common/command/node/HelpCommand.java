package com.swacky.ohmega.common.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.command.CommandKeyBuilder;
import com.swacky.ohmega.common.command.node.base.AbstractHelpCommand;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

import java.util.ArrayList;

public final class HelpCommand extends AbstractHelpCommand {
    public static final String ROOT_FEEDBACK = CommandKeyBuilder.command(Ohmega.MODID, ELEMENT_ROOT).feedback(FEEDBACK_KEY);

    public static void define(CommandBuildContext context, LiteralArgumentBuilder<CommandSourceStack> builder, ArrayList<Pair<String, String>> helpNodes) {
        define(builder, ROOT_FEEDBACK, helpNodes, Commands::literal, source -> source::sendSuccess);
    }
}
