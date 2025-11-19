package me.nootnoot.entities;

import java.util.*;

public final class DocumentWrapper {

    private final Map<String, Object> data = new HashMap<>();

    public DocumentWrapper append(String key, Object value) {
        data.put(key, value);
        return this;
    }

    public Object get(String key) {
        return data.get(key);
    }

    public String getString(String key) {
        return (String) data.get(key);
    }

    public Integer getInt(String key) {
        Object o = data.get(key);
        return o instanceof Number ? ((Number) o).intValue() : null;
    }

    public Long getLong(String key) {
        Object o = data.get(key);
        return o instanceof Number ? ((Number) o).longValue() : null;
    }

    public Double getDouble(String key) {
        Object o = data.get(key);
        return o instanceof Number ? ((Number) o).doubleValue() : null;
    }

    public Boolean getBoolean(String key) {
        Object o = data.get(key);
        return o instanceof Boolean ? (Boolean) o : null;
    }

    public boolean contains(String key) {
        return data.containsKey(key);
    }

    public Map<String, Object> raw() {
        return data;
    }
}