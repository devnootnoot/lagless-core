package me.nootnoot.api.entities;

import org.bukkit.entity.*;

import java.util.*;

public abstract class Minigame {

    protected final Set<Player> players = new HashSet<>();
    protected GameState state = GameState.LOBBY;
    protected Arena arena;
    protected MinigameScoreboard scoreboard;

    public Minigame(Arena arena) {
        this.arena = arena;
    }

    public GameState state() {
        return state;
    }

    public Set<Player> players() {
        return players;
    }

    public void join(Player p) {
        if (state != GameState.LOBBY) return;
        players.add(p);
        p.teleport(arena.lobbySpawn());
        onJoin(p);
        updateScoreboard();
    }

    public void leave(Player p) {
        players.remove(p);
        onLeave(p);
        updateScoreboard();
    }

    public void start() {
        if (state != GameState.LOBBY) return;
        state = GameState.STARTING;
        onStartCountdown();
        startGame();
    }

    private void startGame() {
        state = GameState.INGAME;
        onStart();
        int i = 0;
        for (Player p : players) {
            p.teleport(arena.gameSpawns().get(i % arena.gameSpawns().size()));
            i++;
        }
        updateScoreboard();
    }

    public void end() {
        if (state != GameState.INGAME) return;
        state = GameState.ENDING;
        onEnd();
        restart();
    }

    private void restart() {
        state = GameState.RESTARTING;
        onRestart();
        players.clear();
        state = GameState.LOBBY;
    }

    public abstract void onJoin(Player p);
    public abstract void onLeave(Player p);
    public abstract void onStartCountdown();
    public abstract void onStart();
    public abstract void onEnd();
    public abstract void onRestart();
    public abstract void updateScoreboard();
}
