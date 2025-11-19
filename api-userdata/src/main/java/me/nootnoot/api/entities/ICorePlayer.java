package me.nootnoot.api.entities;

import lombok.*;

import java.util.*;

@Getter
@AllArgsConstructor
public abstract class ICorePlayer<T> {
    private final UUID player;
    private final long coins;

    public abstract boolean hasPermission(String permission);
    public abstract T getPlayerObject();
}
