package me.nootnoot.plugin.redis.handlers;

import me.nootnoot.entities.*;

public class HelloWorldHandler extends PubSubHandler {
    public HelloWorldHandler() {
        super("hello_world");
    }

    @Override
    public void handle(String jsonString) {
        System.out.println("hey there");
    }
}
