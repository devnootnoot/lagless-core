package me.nootnoot.entities;

import me.nootnoot.managers.*;
import redis.clients.jedis.*;
import redis.clients.jedis.resps.*;

import java.util.*;

public final class Leaderboard {

    private final String key;

    public Leaderboard(String key) {
        this.key = key;
    }

    public void setScore(String member, double score) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            jedis.zadd(key, score, member);
        }
    }

    public void increment(String member, double amount) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            jedis.zincrby(key, amount, member);
        }
    }

    public Double getScore(String member) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            return jedis.zscore(key, member);
        }
    }

    public Long getRank(String member) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            return jedis.zrevrank(key, member);
        }
    }

    public List<LeaderboardEntry> top(int limit) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            List<Tuple> set = jedis.zrevrangeWithScores(key, 0, limit - 1);
            return wrap(set);
        }
    }

    public List<LeaderboardEntry> bottom(int limit) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            List<Tuple> set = jedis.zrangeWithScores(key, 0, limit - 1);
            return wrap(set);
        }
    }

    public List<LeaderboardEntry> page(int page, int size) {
        int start = page * size;
        int end = start + size - 1;
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            List<Tuple> set = jedis.zrevrangeWithScores(key, start, end);
            return wrap(set);
        }
    }

    public List<LeaderboardEntry> around(String member, int radius) {
        Long rank = getRank(member);
        if (rank == null) return new ArrayList<>();

        long start = Math.max(rank - radius, 0);
        long end = rank + radius;

        try (Jedis jedis = RedisManager.getPool().getResource()) {
            List<Tuple> set = jedis.zrevrangeWithScores(key, start, end);
            return wrap(set);
        }
    }

    public void remove(String member) {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            jedis.zrem(key, member);
        }
    }

    public long size() {
        try (Jedis jedis = RedisManager.getPool().getResource()) {
            return jedis.zcard(key);
        }
    }

    private List<LeaderboardEntry> wrap(List<Tuple> set) {
        List<LeaderboardEntry> list = new ArrayList<>();
        for (Tuple t : set) list.add(new LeaderboardEntry(t.getElement(), t.getScore()));
        return list;
    }

    public record LeaderboardEntry(String member, double score) {
    }

}