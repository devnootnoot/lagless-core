package me.nootnoot.api;

import me.nootnoot.entities.*;
import me.nootnoot.managers.*;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

public class UserdataAPI {

    private final static BlockingQueue<Runnable> queue = new LinkedBlockingQueue<>();
    private final static Thread worker;

    static {
        worker = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    queue.take().run();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "USER_DATA_API");
        worker.setDaemon(true);
        worker.start();
    }


    public static void load(UUID player) {
        // broad example, make up your own data, probably convert it to a JSON object
        submit(()->{
            String data = RedisManager.get(player.toString());
            if (data == null) {
                DocumentWrapper wrapper = MongoManager.load("user_data", player.toString());
                RedisManager.set(player.toString(), String.valueOf(wrapper.getLong("coins")));
            }
        });
    }

    public static void save(UUID player, long coins) {
        DocumentWrapper wrapper = new DocumentWrapper();
        wrapper.append("coins", coins);
        submit(()->{
            MongoManager.save("user_data", player.toString(), wrapper);
        });
    }

    private static void submit(Runnable runnable) {
        queue.add(runnable);
    }



}
