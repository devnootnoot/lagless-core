package me.nootnoot.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

import java.util.List;
import java.util.stream.Collectors;

public final class MessageUtils {

    private MessageUtils() {}

    private static final MiniMessage MM = MiniMessage.miniMessage();

    public static Component mm(String msg) {
        return MM.deserialize(msg);
    }

    public static Component mm(String msg, String placeholder, String value) {
        return MM.deserialize(msg, Placeholder.parsed(placeholder, value));
    }


    public static String serializeMM(Component component) {
        return MM.serialize(component);
    }

    public static Component join(List<Component> components, Component separator) {
        if (components.isEmpty()) return Component.empty();
        TextComponent.Builder builder = Component.text();
        for (int i = 0; i < components.size(); i++) {
            builder.append(components.get(i));
            if (i < components.size() - 1) builder.append(separator);
        }
        return builder.build();
    }

    public static Component prefix(String prefix, Component message) {
        return Component.text().append(mm(prefix)).append(message).build();
    }

    public static Component prefix(Component prefix, Component message) {
        return Component.text().append(prefix).append(message).build();
    }


    public static Component gradient(String text, String... hexColors) {
        StringBuilder sb = new StringBuilder("<gradient:");
        for (int i = 0; i < hexColors.length; i++) {
            sb.append(hexColors[i]);
            if (i < hexColors.length - 1) sb.append(":");
        }
        sb.append(">").append(text).append("</gradient>");
        return mm(sb.toString());
    }


    public static Component merge(Component a, Component b) {
        return Component.text().append(a).append(b).build();
    }
}

