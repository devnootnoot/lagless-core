package me.nootnoot.impl;

import com.velocitypowered.api.proxy.*;
import me.nootnoot.*;
import me.nootnoot.api.entities.*;
import me.nootnoot.entities.*;

import java.util.*;

public class CorePlayer extends ICorePlayer<Player> {
    private Player cache;
    public CorePlayer(UUID player, long coins) {
        super(player, coins);
    }

    @Override
    public boolean hasPermission(String permission) {
        return false;
    }

    @Override
    public Player getPlayerObject() {
        if (cache == null) {
            cache = PluginBootstrap.getInstance().getServer().getPlayer(getPlayer()).orElse(null);
        }
        return cache;
    }
}
