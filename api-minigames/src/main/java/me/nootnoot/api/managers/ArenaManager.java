package me.nootnoot.api.managers;

import me.nootnoot.api.entities.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ArenaManager {

    private static final Map<String, Arena> arenas = new ConcurrentHashMap<>();

    private ArenaManager() {}

    public static void register(Arena arena) {
        arenas.put(arena.id(), arena);
    }

    public static Arena get(String id) {
        return arenas.get(id);
    }

    public static Map<String, Arena> all() {
        return arenas;
    }
}
