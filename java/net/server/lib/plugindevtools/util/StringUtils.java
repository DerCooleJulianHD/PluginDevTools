package net.server.lib.plugindevtools.util;

import org.bukkit.ChatColor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.awt.*;
import java.util.List;
import java.util.Locale;

public class StringUtils {
    public static String replaceColorCodes(final @NonNull String input) {
        return ChatColor.translateAlternateColorCodes('&', input);
    }

    public static String toString(final @NonNull List<String> input, final @NonNull String splitChar) {
        final StringBuilder toString = new StringBuilder();
        for (final String string : input) {
            toString.append(string);
            final int index = input.indexOf(input.getLast());
            if (string.equalsIgnoreCase(input.getLast()) && index < input.size())
                toString.append(splitChar);
        }

        return toString.toString();
    }

    public static String toString(final @NonNull List<String> input) {
        return toString(input, " ");
    }

    public static String color(final @NonNull String input, final ChatColor @NonNull [] colors) {
        final StringBuilder output = new StringBuilder();
        for (final ChatColor color : colors) {
            if (color.isColor())
                output.append(color);
        }

        return output + replaceColorCodes(input);
    }

    public static String firstCapital(@NonNull String input) {
        input = input.toLowerCase();
        return input.replaceAll(String.valueOf(input.charAt(0)), String.valueOf(input.charAt(0)).toUpperCase());
    }
}
