package me.nootnoot.eventbus;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;


/**
 * A simple and lightweight EventBus implementation, easy to use for internal events.
 *
 * <p><strong>Example usage:</strong></p>
 *
 * <pre>{@code
 * public class UserLoginEvent {
 *     public final String username;
 *
 *     public UserLoginEvent(String username) {
 *         this.username = username;
 *     }
 * }
 *
 * EventBus bus = new EventBus();
 *
 * bus.subscribe(UserLoginEvent.class, event -> {
 *     System.out.println("User logged in: " + event.username);
 * });
 *
 * bus.publish(new UserLoginEvent("Notch"));
 * }</pre>
 */
public class EventBus {
    private final Map<Class<?>, List<Consumer<?>>> listeners = new ConcurrentHashMap<>();

    public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
        listeners.computeIfAbsent(eventType, k -> Collections.synchronizedList(new ArrayList<>()))
                .add(listener);
    }

    @SuppressWarnings("unchecked")
    public <T> void publish(T event) {
        List<Consumer<?>> list = listeners.get(event.getClass());
        if (list == null) return;

        Consumer<T>[] copy = list.toArray(new Consumer[0]);
        for (Consumer<T> listener : copy) {
            listener.accept(event);
        }
    }
}
