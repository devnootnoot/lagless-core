package me.nootnoot.plugin.impl;

import me.nootnoot.api.entities.*;
import me.nootnoot.entities.*;
import me.nootnoot.utils.*;
import org.bukkit.entity.*;

public class Titles implements ITitles<Player> {


    @Override
    public void sendTitle(ICorePlayer<Player> player, String title) {
        player.getPlayerObject().sendTitle(title, null);
    }

    @Override
    public void sendTitle(ICorePlayer<Player> player, String title, String subTitle) {
        player.getPlayerObject().sendTitle(title, subTitle);
    }

    @Override
    public void sendTitle(ICorePlayer<Player> player, String title, int fadeIn, int fadeOut, int stay) {
        player.getPlayerObject().sendTitle(title, null, fadeIn, stay, fadeOut);
    }

    @Override
    public void sendTitle(ICorePlayer<Player> player, String title, String subTitle, int fadeIn, int fadeOut, int stay) {
        player.getPlayerObject().sendTitle(title, subTitle, fadeIn, stay, fadeOut);
    }

    @Override
    public void sendActionbar(ICorePlayer<Player> player, String actionBar) {
        player.getPlayerObject().sendActionBar(actionBar);
    }
}
