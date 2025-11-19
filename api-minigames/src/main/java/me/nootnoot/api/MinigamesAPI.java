package me.nootnoot.api;

import me.nootnoot.api.entities.*;
import me.nootnoot.api.managers.*;
import org.bukkit.*;
import org.bukkit.entity.*;


/**
 *
 * <h2>Basic Example</h2>
 *
 * <pre>{@code
 *
 * // 1. Create an arena
 * Arena arena = MinigamesAPI.createArena("spleef1", lobbyLocation);
 *
 * // 2. Add game spawn points
 * MinigamesAPI.addSpawn("spleef1", spawn1);
 * MinigamesAPI.addSpawn("spleef1", spawn2);
 *
 * // 3. Register a minigame implementation
 * MinigamesAPI.createMinigame("spleef", new SpleefGame(arena));
 *
 * // 4. Join players
 * MinigamesAPI.join("spleef", playerA);
 * MinigamesAPI.join("spleef", playerB);
 *
 * // 5. Start the game
 * MinigamesAPI.start("spleef");
 *
 * // 6. End the game
 * MinigamesAPI.end("spleef");
 *
 * }</pre>
 */
public final class MinigamesAPI {


    public static Arena createArena(String id, Location lobbySpawn) {
        Arena arena = new Arena(id, lobbySpawn);
        ArenaManager.register(arena);
        return arena;
    }

    public static Arena getArena(String id) {
        return ArenaManager.get(id);
    }

    public static Minigame createMinigame(String id, Minigame game) {
        MinigameManager.register(id, game);
        return game;
    }

    public static Minigame getMinigame(String id) {
        return MinigameManager.get(id);
    }

    public static void join(String gameId, Player player) {
        Minigame game = getMinigame(gameId);
        if (game != null) game.join(player);
    }

    public static void leave(String gameId, Player player) {
        Minigame game = getMinigame(gameId);
        if (game != null) game.leave(player);
    }

    public static void start(String gameId) {
        Minigame game = getMinigame(gameId);
        if (game != null) game.start();
    }

    public static void end(String gameId) {
        Minigame game = getMinigame(gameId);
        if (game != null) game.end();
    }

    public static void restart(String gameId) {
        Minigame game = getMinigame(gameId);
        if (game != null) game.end();
    }

    public static void addSpawn(String arenaId, Location loc) {
        Arena arena = getArena(arenaId);
        if (arena != null) arena.addSpawn(loc);
    }

    public static boolean arenaExists(String id) {
        return ArenaManager.all().containsKey(id);
    }

    public static boolean gameExists(String id) {
        return MinigameManager.all().containsKey(id);
    }
}