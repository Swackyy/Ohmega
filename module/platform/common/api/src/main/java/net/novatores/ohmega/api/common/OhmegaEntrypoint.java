package net.novatores.ohmega.api.common;

import net.novatores.ohmega.api.common.util.LogicalSide;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom entrypoints should be annotated with this class where custom metadata entrypoint specification is not supported by your target mod-loader.
 * Any classes annotated with this should implement {@link IOhmegaEntrypoint}
 * @apiNote If you are targeting Ohmega as a required dependency, you should not be using this
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface OhmegaEntrypoint {
    /**
     * Determines the logical side of this entrypoint.
     * If it does not match for the runtime's side, {@link IOhmegaEntrypoint#invoke()} will not be called
     * @return the logical side that this entrypoint should be executed on
     */
    LogicalSide value();
}
