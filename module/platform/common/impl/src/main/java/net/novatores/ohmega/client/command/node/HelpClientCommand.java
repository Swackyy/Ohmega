package net.novatores.ohmega.client.command.node;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandKeyBuilder;
import net.novatores.ohmega.api.common.command.CommonCommandHelper;
import net.novatores.ohmega.common.command.node.base.AbstractHelpCommand;

import java.util.ArrayList;

public final class HelpClientCommand extends AbstractHelpCommand {
    public static final String ROOT_FEEDBACK = CommandKeyBuilder.clientCommand(Ohmega.MODID, ELEMENT_ROOT).feedback(FEEDBACK_KEY);

    public static <T extends SharedSuggestionProvider> void define(
            CommandBuildContext context, LiteralArgumentBuilder<T> builder, CommonCommandHelper<T> helper, ArrayList<Pair<String, String>> helpNodes) {
        define(builder, ROOT_FEEDBACK, helpNodes, helper::literal, source -> helper.sourceFactory().construct(source));
    }
}
