package me.nootnoot.plugin.listeners;

import me.nootnoot.plugin.registry.*;
import org.bukkit.event.*;
import org.bukkit.event.player.*;

@Registry(type = RegistryType.LISTENER)
public class ExampleListener implements Listener {

    @EventHandler
    public void join(PlayerJoinEvent e){
        e.getPlayer().sendMessage("Hello World");
    }
}
