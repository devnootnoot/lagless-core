package me.nootnoot.plugin.redis;

import me.nootnoot.entities.*;
import me.nootnoot.plugin.redis.handlers.*;

public class ExamplePubSub extends CoreSub {
    private final HelloWorldHandler helloWorldHandler = new HelloWorldHandler();

    @Override
    public void handle(String message) {
        helloWorldHandler.handle(message);
    }
}
