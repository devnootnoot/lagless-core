package me.nootnoot.plugin.impl;

import me.nootnoot.api.entities.*;
import me.nootnoot.entities.*;
import me.nootnoot.plugin.*;
import org.bukkit.*;
import org.bukkit.entity.*;

import java.util.*;

public class CorePlayer extends ICorePlayer<Player> {
    private Player cache;

    public CorePlayer(UUID player, long coins) {
        super(player, coins);
    }

    @Override
    public boolean hasPermission(String permission) {
        return getPlayerObject().hasPermission(permission);
    }

    @Override
    public Player getPlayerObject() {
        if (cache == null) {
            cache = Bukkit.getPlayer(getPlayer());
        }
        return cache;
    }
}
