package me.nootnoot.entities;

public abstract class IStorageWrapper<T> {

    public void save(T type) {

    }

    public T get(String key, Object value) {
        return null;
    }

    public void remove(T type) {

    }

    public T getAll(Object value) {
        return null;
    }

}
