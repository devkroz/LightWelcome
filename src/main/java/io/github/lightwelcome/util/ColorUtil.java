package io.github.lightwelcome.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public final class ColorUtil {

    private static final LegacyComponentSerializer LEGACY =
            LegacyComponentSerializer.legacyAmpersand();

    private ColorUtil() {
    }

    public static Component parse(String input) {
        if (input == null || input.isBlank()) {
            return Component.empty();
        }
        return LEGACY.deserialize(input);
    }

    public static Component parse(String prefix, String message) {
        Component messageComponent = parse(message);
        if (prefix == null || prefix.isBlank()) {
            return messageComponent;
        }
        return parse(prefix).appendSpace().append(messageComponent);
    }

    public static String replace(String input, String placeholder, String value) {
        if (input == null) {
            return "";
        }
        return input.replace(placeholder, value);
    }
}
