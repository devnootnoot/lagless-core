package me.nootnoot.utils;

import me.nootnoot.api.entities.*;

public interface ITitles<T> {
    void sendTitle(ICorePlayer<T> player, String title);
    void sendTitle(ICorePlayer<T> player, String title, String subTitle);
    void sendTitle(ICorePlayer<T> player, String title, int fadeIn, int fadeOut, int stay);
    void sendTitle(ICorePlayer<T> player, String title, String subTitle, int fadeIn, int fadeOut, int stay);
    void sendActionbar(ICorePlayer<T> player, String actionBar);
}
