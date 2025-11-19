package me.nootnoot.managers;

import lombok.*;
import me.nootnoot.entities.*;
import redis.clients.jedis.*;

import java.util.concurrent.*;
import java.util.function.*;

public class RedisManager {

    @Getter
    private static JedisPool pool;
    private static final ExecutorService async = Executors.newCachedThreadPool();
    private static final ExecutorService subscriberPool = Executors.newSingleThreadExecutor();

    private RedisManager() {}

    public static void init(String host, int port, String password) {
        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxTotal(32);
        config.setMaxIdle(16);
        config.setMinIdle(4);
        pool = password == null || password.isEmpty()
                ? new JedisPool(config, host, port)
                : new JedisPool(config, host, port, 2000, password);
    }

    public static String get(String key) {
        try (Jedis jedis = pool.getResource()) {
            return jedis.get(key);
        }
    }

    public static void set(String key, String value) {
        try (Jedis jedis = pool.getResource()) {
            jedis.set(key, value);
        }
    }

    public static void del(String key) {
        try (Jedis jedis = pool.getResource()) {
            jedis.del(key);
        }
    }

    public static void setEx(String key, int seconds, String value) {
        try (Jedis jedis = pool.getResource()) {
            jedis.setex(key, seconds, value);
        }
    }

    public static boolean exists(String key) {
        try (Jedis jedis = pool.getResource()) {
            return jedis.exists(key);
        }
    }

    public static void async(Runnable task) {
        async.submit(task);
    }

    public static void publish(String channel, String message) {
        try (Jedis jedis = pool.getResource()) {
            jedis.publish(channel, message);
        }
    }

    public static void subscribe(String channel, CoreSub sub) {
        subscriberPool.submit(() -> {
            try (Jedis jedis = pool.getResource()) {
                jedis.subscribe(new JedisPubSub() {
                    @Override
                    public void onMessage(String channel, String message) {
                        sub.handle(message);
                    }
                }, channel);
            }
        });
    }

    public static void close() {
        pool.close();
        async.shutdownNow();
        subscriberPool.shutdownNow();
    }

}
