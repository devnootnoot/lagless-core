package me.nootnoot.plugin.impl;

import me.nootnoot.scheduler.*;
import org.bukkit.plugin.java.*;
import org.bukkit.scheduler.*;

public class Scheduler implements IScheduler<BukkitTask> {

    private final JavaPlugin plugin;

    public Scheduler(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public BukkitTask run(Runnable run) {
        return new BukkitRunnable() {
            @Override
            public void run() {
                run.run();
            }
        }.runTask(plugin);
    }

    @Override
    public BukkitTask runLater(Runnable run, long delay) {
        return new BukkitRunnable() {
            @Override
            public void run() {
                run.run();
            }
        }.runTaskLater(plugin, delay);
    }

    @Override
    public BukkitTask runTimer(Runnable run, long delay, long timer) {
        return new BukkitRunnable() {
            @Override
            public void run() {
                run.run();
            }
        }.runTaskTimer(plugin, delay, timer);
    }
}
