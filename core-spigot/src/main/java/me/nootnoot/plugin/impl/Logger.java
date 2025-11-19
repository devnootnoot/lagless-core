package me.nootnoot.plugin.impl;

import me.nootnoot.logging.*;
import org.bukkit.plugin.java.*;

import java.util.logging.*;

public class Logger implements ILogger {
    private final JavaPlugin plugin;

    public Logger(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void print(String msg) {
        plugin.getLogger().log(Level.ALL, msg);
    }

    @Override
    public void warn(String msg) {
        plugin.getLogger().warning(msg);
    }

    @Override
    public void error(String msg) {
        plugin.getLogger().severe(msg);
    }
}
