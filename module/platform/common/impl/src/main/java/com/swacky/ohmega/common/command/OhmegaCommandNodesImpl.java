package com.swacky.ohmega.common.command;

import com.swacky.ohmega.api.common.command.OhmegaCommandNodes;
import com.swacky.ohmega.common.command.node.HelpCommand;
import org.jspecify.annotations.NonNull;

public final class OhmegaCommandNodesImpl implements OhmegaCommandNodes.Service {
    @Override
    public @NonNull String getHelpCommandFeedbackKey() {
        return HelpCommand.ROOT_FEEDBACK;
    }

    @Override
    public OhmegaCommandNodes.@NonNull HelpNodeConfigurer getHelpCommandNodeConfigurer() {
        return HelpCommand::define;
    }
}
