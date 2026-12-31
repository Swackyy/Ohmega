package net.novatores.ohmega.compat.figura.client.api.event;

import com.mojang.datafixers.util.Pair;
import net.novatores.ohmega.api.common.Ohmega;
import org.figuramc.figura.lua.LuaWhitelist;
import org.figuramc.figura.lua.api.event.LuaEvent;
import org.figuramc.figura.lua.docs.LuaFieldDoc;
import org.figuramc.figura.lua.docs.LuaTypeDoc;
import org.luaj.vm2.Varargs;

import java.util.Collection;
import java.util.List;

// todo: make sure all of these are up to date, in the right order, names match with annotation, etc.
@LuaWhitelist
@LuaTypeDoc(
        name = "OhmegaEventsAPI",
        value = "ohmega.events")
public final class OhmegaFiguraClientEventsAPI {
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_layer_submit")
    public static final LuaEvent ACCESSORY_LAYER_SUBMIT = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_renderer_submit_post")
    public static final LuaEvent ACCESSORY_RENDERER_SUBMIT_POST = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_renderer_submit_pre")
    public static final LuaEvent ACCESSORY_RENDERER_SUBMIT_PRE = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_on_equip")
    public static final LuaEvent ACCESSORY_ON_EQUIP = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_tick_post")
    public static final LuaEvent ACCESSORY_TICK_POST = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_tick_pre")
    public static final LuaEvent ACCESSORY_TICK_PRE = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_on_unequip")
    public static final LuaEvent ACCESSORY_ON_UNEQUIP = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_on_keybind_press")
    public static final LuaEvent ACCESSORY_ON_KEYBIND_PRESS = new LuaEvent();
    @LuaWhitelist
    @LuaFieldDoc("events.ohmega.accessory_on_keybind_release")
    public static final LuaEvent ACCESSORY_ON_KEYBIND_RELEASE = new LuaEvent();

    public static void clear() {
        ACCESSORY_LAYER_SUBMIT.clear();
        ACCESSORY_RENDERER_SUBMIT_POST.clear();
        ACCESSORY_RENDERER_SUBMIT_PRE.clear();
        ACCESSORY_ON_EQUIP.clear();
        ACCESSORY_TICK_POST.clear();
        ACCESSORY_TICK_PRE.clear();
        ACCESSORY_ON_UNEQUIP.clear();
        ACCESSORY_ON_KEYBIND_PRESS.clear();
        ACCESSORY_ON_KEYBIND_RELEASE.clear();
    }

    public static String getID() {
        return Ohmega.MODID;
    }

    public static Collection<Pair<String, LuaEvent>> getEvents() {
        return List.of(
                Pair.of("ACCESSORY_LAYER_SUBMIT", ACCESSORY_LAYER_SUBMIT),
                Pair.of("ACCESSORY_RENDERER_SUBMIT_POST", ACCESSORY_RENDERER_SUBMIT_POST),
                Pair.of("ACCESSORY_RENDERER_SUBMIT_PRE", ACCESSORY_RENDERER_SUBMIT_PRE),
                Pair.of("ACCESSORY_ON_EQUIP", ACCESSORY_ON_EQUIP),
                Pair.of("ACCESSORY_TICK_POST", ACCESSORY_TICK_POST),
                Pair.of("ACCESSORY_TICK_PRE", ACCESSORY_TICK_PRE),
                Pair.of("ACCESSORY_ON_UNEQUIP", ACCESSORY_ON_UNEQUIP),
                Pair.of("ACCESSORY_ON_KEYBIND_PRESS", ACCESSORY_ON_KEYBIND_PRESS),
                Pair.of("ACCESSORY_ON_KEYBIND_RELEASE", ACCESSORY_ON_KEYBIND_RELEASE));
    }

    public static boolean isCancelled(Varargs args) {
        if (args != null) {
            for (int i = 1; i <= args.narg(); i++) {
                if (args.arg(i).isboolean() && args.arg(i).checkboolean()) {
                    return true;
                }
            }

        }

        return false;
    }
}
