package me.nootnoot.managers;

import me.nootnoot.entities.*;

import java.util.*;
import java.util.concurrent.*;

// this will fetch sorted sets based on information provided (it'll be very generic)
public class LeaderboardManager {

    private static final Map<String, Leaderboard> boards = new ConcurrentHashMap<>();

    private LeaderboardManager() {
    }

    public static Leaderboard get(String key) {
        return boards.computeIfAbsent(key, Leaderboard::new);
    }

    public static boolean exists(String key) {
        return boards.containsKey(key);
    }

    public static void remove(String key) {
        boards.remove(key);
    }

    public static Map<String, Leaderboard> all() {
        return boards;
    }

    public static void clear() {
        boards.clear();
    }


    // examples
    public static Leaderboard getCoins() {
        return get("leaderboard:coins");
    }

    public static Leaderboard getKills() {
        return get("leaderboard:kills");
    }

    public static Leaderboard getPlaytime() {
        return get("leaderboard:playtime");
    }



}
