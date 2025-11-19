package me.nootnoot.impl;

import com.velocitypowered.api.proxy.*;
import me.nootnoot.api.entities.*;
import me.nootnoot.entities.*;
import me.nootnoot.utils.*;
import net.kyori.adventure.text.*;
import net.kyori.adventure.title.*;

public class Titles implements ITitles<Player> {


    @Override
    public void sendTitle(ICorePlayer<Player> player, String title) {
        player.getPlayerObject().sendTitlePart(TitlePart.TITLE, Component.text(title));
    }

    @Override
    public void sendTitle(ICorePlayer<Player> player, String title, String subTitle) {
        player.getPlayerObject().sendTitlePart(TitlePart.TITLE, Component.text(title));
        player.getPlayerObject().sendTitlePart(TitlePart.SUBTITLE, Component.text(subTitle));
    }

    @Override
    public void sendTitle(ICorePlayer<Player> player, String title, int fadeIn, int fadeOut, int stay) {
        player.getPlayerObject().sendTitlePart(TitlePart.TITLE, Component.text(title));
    }

    @Override
    public void sendTitle(ICorePlayer<Player> player, String title, String subTitle, int fadeIn, int fadeOut, int stay) {
        player.getPlayerObject().sendTitlePart(TitlePart.TITLE, Component.text(title));
        player.getPlayerObject().sendTitlePart(TitlePart.SUBTITLE, Component.text(subTitle));
    }

    @Override
    public void sendActionbar(ICorePlayer<Player> player, String actionBar) {
        player.getPlayerObject().sendActionBar(Component.text(actionBar));
    }
}
