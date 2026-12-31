package net.novatores.ohmega.forge.common.init;

import net.minecraft.commands.synchronization.ArgumentTypeInfo;
import net.minecraft.commands.synchronization.ArgumentTypeInfos;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypeArgument;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypePredicateArgument;

public final class OhmegaArgumentTypes {
    public static void register(BusGroup group) {
        DeferredRegister<ArgumentTypeInfo<?, ?>> ARGUMENTS = DeferredRegister.create(ForgeRegistries.COMMAND_ARGUMENT_TYPES, Ohmega.MODID);

        ARGUMENTS.register(AccessoryTypeArgument.KEY, () ->
                ArgumentTypeInfos.registerByClass(AccessoryTypeArgument.class, AccessoryTypeArgument.SERIALISER));
        ARGUMENTS.register(AccessoryTypePredicateArgument.KEY, () ->
                ArgumentTypeInfos.registerByClass(AccessoryTypePredicateArgument.class, AccessoryTypePredicateArgument.SERIALISER));

        ARGUMENTS.register(group);
    }
}
