package me.nootnoot.api.managers;

import me.nootnoot.api.entities.*;

import java.util.*;
import java.util.concurrent.*;

public final class MinigameManager {

    private static final Map<String, Minigame> games = new ConcurrentHashMap<>();

    private MinigameManager() {}

    public static void register(String id, Minigame game) {
        games.put(id, game);
    }

    public static Minigame get(String id) {
        return games.get(id);
    }

    public static Map<String, Minigame> all() {
        return games;
    }
}