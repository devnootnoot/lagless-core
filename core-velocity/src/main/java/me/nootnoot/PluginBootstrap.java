package me.nootnoot;

import com.google.inject.*;
import com.velocitypowered.api.command.*;
import com.velocitypowered.api.event.*;
import com.velocitypowered.api.event.player.*;
import com.velocitypowered.api.event.proxy.*;
import com.velocitypowered.api.plugin.*;
import com.velocitypowered.api.plugin.annotation.*;
import com.velocitypowered.api.proxy.*;
import lombok.*;
import me.nootnoot.commands.*;
import me.nootnoot.impl.*;
import me.nootnoot.managers.*;
import me.nootnoot.utils.*;
import net.kyori.adventure.text.*;

import java.nio.file.*;

@Plugin(
        id = "corevelocity",
        name = "LaglessVelocityPlugin",
        version = "1",
        description = "The lagless velocity plugin",
        url = "https://avalondev.net",
        authors = {"nootnoot"}
)
@Getter
public class PluginBootstrap {

    private final ProxyServer server;
    private final Path dataDirectory;
    private final Titles titles;
    private final Logger logger;
    private final Scheduler scheduler;
    private final PlayerManager playerManager;

    @Getter
    private static PluginBootstrap instance;

    @Getter
    private final java.util.logging.Logger defaultLogger;

    @Inject
    public PluginBootstrap(ProxyServer server, java.util.logging.Logger defaultLogger, @DataDirectory Path dataDirectory) {
        instance = this;
        this.defaultLogger = defaultLogger;
        this.dataDirectory = dataDirectory;

        this.server = server;
        this.logger = new Logger(this);
        this.scheduler = new Scheduler(this);
        this.titles = new Titles();

        playerManager = new PlayerManager();

        // init the redis system with configurable values
        RedisManager.init("", 0000, "");
        MongoManager.init("", "");
    }

    @Subscribe
    public void onStartup(ProxyInitializeEvent e){

        CommandManager manager = server.getCommandManager();
        CommandMeta meta = manager.metaBuilder("hello")
                        .plugin(this).build();
        server.getCommandManager().register(meta, new HiCommand());
    }

    @Subscribe
    public void onJoin(PlayerChooseInitialServerEvent e){
        if (playerManager.isMaintenance()) {
            e.getPlayer().disconnect(Component.text("The server is currently undergoing maintenance!"));
        }
    }
}
