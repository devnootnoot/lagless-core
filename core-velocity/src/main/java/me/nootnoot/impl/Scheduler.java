package me.nootnoot.impl;

import com.velocitypowered.api.scheduler.*;
import me.nootnoot.*;
import me.nootnoot.scheduler.*;

import java.util.concurrent.*;

public class Scheduler implements IScheduler<ScheduledTask> {

    private final PluginBootstrap plugin;

    public Scheduler(PluginBootstrap plugin) {
        this.plugin = plugin;
    }

    @Override
    public ScheduledTask run(Runnable run) {
        return plugin.getServer().getScheduler().buildTask(plugin, run).schedule();
    }

    @Override
    public ScheduledTask runLater(Runnable run, long delay) {
        return plugin.getServer().getScheduler().buildTask(plugin, run).delay(delay * 50, TimeUnit.MILLISECONDS).schedule();
    }

    @Override
    public ScheduledTask runTimer(Runnable run, long delay, long timer) {
        return plugin.getServer().getScheduler().buildTask(plugin, run)
                .delay(delay * 50, TimeUnit.MILLISECONDS)
                .repeat(timer * 50, TimeUnit.MILLISECONDS).schedule();
    }
}
