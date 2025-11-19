package me.nootnoot.managers;

import com.velocitypowered.api.plugin.*;
import com.velocitypowered.api.proxy.*;
import lombok.*;
import me.nootnoot.*;

public class PlayerManager {

    @Getter
    private boolean maintenance = false;

    public void enableMaintenance() {
        maintenance = true;
    }

    public void disableMaintenance() {
        maintenance = false;
    }

    public void transfer(Player p, String server){
        p.createConnectionRequest(PluginBootstrap.getInstance().getServer().getServer(server).orElse(null)).connect();
    }

}
