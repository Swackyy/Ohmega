package com.swacky.ohmega.client.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.command.CommandKeyBuilder;
import com.swacky.ohmega.api.common.command.CommonCommandHelper;
import com.swacky.ohmega.common.command.node.base.AbstractHelpCommand;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;

import java.util.ArrayList;

public final class HelpClientCommand extends AbstractHelpCommand {
    public static final String ROOT_FEEDBACK = CommandKeyBuilder.clientCommand(Ohmega.MODID, ELEMENT_ROOT).feedback(FEEDBACK_KEY);

    public static <T extends SharedSuggestionProvider> void define(
            CommandBuildContext context, LiteralArgumentBuilder<T> builder, CommonCommandHelper<T> helper, ArrayList<Pair<String, String>> helpNodes) {
        define(builder, ROOT_FEEDBACK, helpNodes, helper::literal, source -> helper.sourceFactory().construct(source));
    }
}
