package net.novatores.ohmega.api.common.command;

import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;

/**
 * Utility to capture a reference to a command source's {@code sendFailure} function
 */
@FunctionalInterface
public interface CommandFailureReference {
    void sendFailure(@NonNull Component message);
}
