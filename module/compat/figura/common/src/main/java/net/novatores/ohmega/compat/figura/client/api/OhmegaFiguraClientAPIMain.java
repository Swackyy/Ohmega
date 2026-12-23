package net.novatores.ohmega.compat.figura.client.api;

import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.compat.figura.client.api.accessorytype.FiguraAccessoryType;
import net.novatores.ohmega.compat.figura.client.api.dataattachment.FiguraAccessoryData;
import net.novatores.ohmega.compat.figura.client.api.dataattachment.FiguraAccessoryDataEntry;
import net.novatores.ohmega.compat.figura.client.api.event.OhmegaFiguraClientEventsAPI;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.entries.FiguraAPI;
import org.figuramc.figura.entries.annotations.FiguraAPIPlugin;
import org.figuramc.figura.lua.LuaNotNil;
import org.figuramc.figura.lua.LuaWhitelist;
import org.figuramc.figura.lua.api.entity.LivingEntityAPI;
import org.figuramc.figura.lua.docs.LuaMethodDoc;
import org.figuramc.figura.lua.docs.LuaMethodOverload;
import org.figuramc.figura.lua.docs.LuaTypeDoc;

import java.util.Collection;
import java.util.List;

@FiguraAPIPlugin
@LuaWhitelist
@LuaTypeDoc(
        name = "OhmegaAPI",
        value = Ohmega.MODID)
public final class OhmegaFiguraClientAPIMain implements FiguraAPI {
    @Override
    public String toString() {
        return "OhmegaAPI";
    }

    @Override
    public FiguraAPI build(Avatar avatar) {
        return this;
    }

    @Override
    public String getName() {
        return Ohmega.MODID;
    }

    @Override
    public Collection<Class<?>> getWhitelistedClasses() {
        return List.of(
                OhmegaFiguraClientAPIMain.class,
                FiguraAccessoryType.class,
                FiguraAccessoryData.class,
                OhmegaFiguraClientEventsAPI.class,
                FiguraAccessoryDataEntry.class);
    }

    @Override
    public Collection<Class<?>> getDocsClasses() {
        return List.of(
                OhmegaFiguraClientAPIMain.class,
                FiguraAccessoryType.class,
                FiguraAccessoryData.class,
                OhmegaFiguraClientEventsAPI.class,
                FiguraAccessoryDataEntry.class);
    }

    @LuaWhitelist
    @LuaMethodDoc(
            overloads = @LuaMethodOverload(
                    argumentTypes = LivingEntityAPI.class,
                    argumentNames = "entity"),
            value = "get_data")
    public static FiguraAccessoryData getData(@LuaNotNil LivingEntityAPI<?> entity) {
        return new FiguraAccessoryData(OhmegaDataAttachments.getData(entity.getEntity()));
    }
}
