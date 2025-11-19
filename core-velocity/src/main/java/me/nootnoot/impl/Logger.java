package me.nootnoot.impl;

import me.nootnoot.*;
import me.nootnoot.logging.*;

import java.util.logging.*;

public class Logger implements ILogger {

    private final PluginBootstrap plugin;

    public Logger(PluginBootstrap plugin) {
        this.plugin = plugin;
    }

    @Override
    public void print(String msg) {
        plugin.getDefaultLogger().log(Level.ALL, msg);
    }

    @Override
    public void warn(String msg) {
        plugin.getDefaultLogger().warning(msg);
    }

    @Override
    public void error(String msg) {
        plugin.getDefaultLogger().severe(msg);
    }
}
