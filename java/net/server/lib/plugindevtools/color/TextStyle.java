package net.server.lib.plugindevtools.color;

import net.md_5.bungee.api.ChatColor;
import org.jspecify.annotations.NonNull;

public enum TextStyle {
    BOLD(ChatColor.BOLD, 1, "bold"),
    ITALIC(ChatColor.ITALIC, 3, "italic"),
    UNDERLINE(ChatColor.UNDERLINE, 4, "underline"),
    STRIKETHROUGH(ChatColor.STRIKETHROUGH, 9, "strikethrough");

    private final @NonNull ChatColor chatColor;
    private final int code;
    private final @NonNull String name;
    TextStyle(@NonNull ChatColor chatColor, int code, @NonNull String name) {
        this.chatColor = chatColor;
        this.code = code;
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public @NonNull ChatColor getChatColor() {
        return chatColor;
    }

    public @NonNull String getName() {
        return name;
    }

    @Override
    public String toString() {
        return getChatColor().toString();
    }
}
