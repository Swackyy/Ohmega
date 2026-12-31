package net.novatores.ohmega.neoforge.common.init;

import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypeArgument;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypePredicateArgument;

public final class OhmegaArgumentTypes {
    public static void register(IEventBus bus) {
        DeferredRegister<ArgumentTypeInfo<?, ?>> ARGUMENTS = DeferredRegister.create(Registries.COMMAND_ARGUMENT_TYPE, Ohmega.MODID);

        ARGUMENTS.register(AccessoryTypeArgument.KEY, () ->
                ArgumentTypeInfos.registerByClass(AccessoryTypeArgument.class, AccessoryTypeArgument.SERIALISER));
        ARGUMENTS.register(AccessoryTypePredicateArgument.KEY, () ->
                ArgumentTypeInfos.registerByClass(AccessoryTypePredicateArgument.class, AccessoryTypePredicateArgument.SERIALISER));

        ARGUMENTS.register(bus);
    }
}
