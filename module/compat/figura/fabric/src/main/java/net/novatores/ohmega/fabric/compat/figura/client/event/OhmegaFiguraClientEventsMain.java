package net.novatores.ohmega.fabric.compat.figura.client.event;

import com.mojang.datafixers.util.Pair;
import net.novatores.ohmega.compat.figura.client.api.event.OhmegaFiguraClientEventsAPI;
import org.figuramc.figura.entries.FiguraEvent;
import org.figuramc.figura.lua.LuaWhitelist;
import org.figuramc.figura.lua.api.event.LuaEvent;

import java.util.Collection;

@LuaWhitelist
public final class OhmegaFiguraClientEventsMain implements FiguraEvent {
    @Override
    public String getID() {
        return OhmegaFiguraClientEventsAPI.getID();
    }

    @Override
    public Collection<Pair<String, LuaEvent>> getEvents() {
        OhmegaFiguraClientEventsAPI.clear();
        return OhmegaFiguraClientEventsAPI.getEvents();
    }
}
