package me.nootnoot.api.entities;

import org.bukkit.*;

import java.util.*;

public class Arena {

    private final String id;
    private final Location lobbySpawn;
    private final List<Location> gameSpawns = new ArrayList<>();

    public Arena(String id, Location lobbySpawn) {
        this.id = id;
        this.lobbySpawn = lobbySpawn;
    }

    public String id() {
        return id;
    }

    public Location lobbySpawn() {
        return lobbySpawn;
    }

    public List<Location> gameSpawns() {
        return gameSpawns;
    }

    public void addSpawn(Location loc) {
        gameSpawns.add(loc);
    }
}