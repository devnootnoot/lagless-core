package me.nootnoot.plugin;

import lombok.*;
import me.nootnoot.managers.*;
import me.nootnoot.plugin.impl.*;
import me.nootnoot.plugin.redis.*;
import me.nootnoot.plugin.registry.*;
import me.nootnoot.plugin.utils.gui.*;
import org.bukkit.plugin.java.*;

@Getter
public class PluginBootstrap extends JavaPlugin {

    @Getter
    private static PluginBootstrap instance;

    private Initializer initializer;

    private GuiManager guiManager;

    private Titles titles;
    private Logger customLogger;

    private Scheduler scheduler;

    @Override
    public void onEnable() {
        instance = this;

        getConfig().options().copyDefaults();
        saveDefaultConfig();

        initializer = new Initializer(this, "me.nootnoot.plugin");

        this.customLogger = new Logger(this);
        this.scheduler = new Scheduler(this);
        this.titles = new Titles();

        guiManager = new GuiManager();

        // init the redis system with configurable values
        RedisManager.init("", 0000, "");
        RedisManager.subscribe("hello_world", new ExamplePubSub());
        MongoManager.init("", "");
    }

    @Override
    public void onDisable() {
        if (initializer != null) {
            initializer.clear();
        }
    }



}
