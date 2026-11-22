package net.server.lib.plugindevtools.color;

import net.md_5.bungee.api.ChatColor;
import org.jspecify.annotations.NonNull;

import java.awt.*;

public enum NamedTextColor {
    BLACK(new TextColor(ChatColor.BLACK)),
    DARK_BLUE(new TextColor(ChatColor.DARK_BLUE)),
    LIGHT_BLUE(new TextColor(0, 180, 255)),
    DEPP_BLUE(new TextColor(Color.BLUE)),
    LIGHT_GREEN(new TextColor(ChatColor.GREEN)),
    DARK_GREEN(new TextColor(ChatColor.DARK_GREEN)),
    DEEP_GREEN(new TextColor(Color.GREEN)),
    LIME(new TextColor(123, 255, 0)),
    DARK_AQUA(new TextColor(ChatColor.DARK_AQUA)),
    AQUA(new TextColor(ChatColor.AQUA)),
    TEAL(new TextColor(0, 255, 221)),
    DEEP_RED(new TextColor(Color.RED)),
    LIGHT_RED(new TextColor(ChatColor.RED)),
    DARK_RED(new TextColor(ChatColor.DARK_RED)),
    PURPLE(new TextColor(ChatColor.DARK_PURPLE)),
    LIGHT_PURPLE(new TextColor(ChatColor.LIGHT_PURPLE)),
    MAGENTA(new TextColor(242, 0, 255)),
    PINK(new TextColor(255, 0, 195)),
    ROSE(new TextColor(250, 102, 215)),
    GOLD(new TextColor(ChatColor.GOLD)),
    GRAY(new TextColor(ChatColor.GRAY)),
    DARK_GRAY(new TextColor(ChatColor.DARK_GRAY)),
    LIGHT_GRAY(new TextColor(200, 200, 200)),
    SILVER(new TextColor(235, 235, 235)),
    WHITE(new TextColor(255, 255, 255)),
    LIGHT_YELLOW(new TextColor(ChatColor.YELLOW)),
    DEEP_YELLOW(new TextColor(255, 250, 0)),
    DARK_YELLOW(new TextColor(194, 190, 0)),
    ORANGE(new TextColor(250, 144, 5)),
    BROWN(new TextColor(88, 50, 5)),
    BEIGE(new TextColor(219, 208, 175));

    private final @NonNull TextColor textColor;
    NamedTextColor(final @NonNull TextColor textColor) {
        this.textColor = textColor;
    }

    public @NonNull TextColor getTextColor() {
        return textColor;
    }

    public @NonNull String toAnsiString() {
        return textColor.toAnsiString();
    }

    public @NonNull String toHexString() {
        return textColor.toHexString();
    }
}
