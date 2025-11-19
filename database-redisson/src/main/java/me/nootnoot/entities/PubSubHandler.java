package me.nootnoot.entities;

import lombok.*;

@AllArgsConstructor
@Getter
public abstract class PubSubHandler {

    private final String key;

    public abstract void handle(String jsonString);
}
