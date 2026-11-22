package net.server.lib.plugindevtools.color;

import net.md_5.bungee.api.ChatColor;
import org.bukkit.util.NumberConversions;
import org.jspecify.annotations.NonNull;

import java.awt.*;
import java.util.Objects;

public final class TextColor {
    private final int rgb;
    private TextStyle[] textStyle;

    public TextColor(final int rgb) {
        this.rgb = rgb;
    }

    public TextColor(final int red, final int green, final int blue) {
        this((red << 16) | (green << 8) | blue); // Bit-Shifting Format
    }

    public TextColor(final @NonNull Color color) {
        this(color.getRGB());
    }

    public TextColor(final @NonNull ChatColor chatColor) {
        this(chatColor.getColor());
    }

    public int toRGB() {
        return rgb;
    }

    public int getRed() {
        return toColorComponent(16);
    }

    public int getGreen() {
        return toColorComponent(8);
    }

    public int getBlue() {
        return toColorComponent(0);
    }

    public TextColor mixColor(final @NonNull TextColor... colors) {
        // first color components rgb
        int red = getRed();
        int green = getGreen();
        int blue = getBlue();
        int total = getTotalMax(red, green, blue);
        //mix:
        for (final TextColor color : colors) {
            red += color.getRed();
            green += color.getGreen();
            blue += color.getBlue();

            total += getTotalMax(color);
        }

        float averageRed = NumberConversions.toFloat(red / (colors.length + 1));
        float averageGreen = NumberConversions.toFloat(green / (colors.length + 1));
        float averageBlue = NumberConversions.toFloat(blue / (colors.length + 1));
        float averageMax = NumberConversions.toFloat(total / (colors.length + 1));

        float maximumOfAverages = Math.max(Math.max(averageRed, averageGreen), averageBlue);
        float gainFactor = averageMax / maximumOfAverages;

        return new TextColor((int) (averageRed * gainFactor), (int) (averageGreen * gainFactor), (int) (averageBlue * gainFactor));
    }

    private static int getTotalMax(final @NonNull TextColor textColor) {
        return getTotalMax(textColor.getRed(), textColor.getGreen(), textColor.getBlue());
    }

    private static int getTotalMax(final int red, final int green, final int blue) {
        return Math.max(Math.max(red, green), blue);
    }

    public TextColor setTextStyle(final @NonNull TextStyle... textStyle) {
        this.textStyle = textStyle;
        return this;
    }

    public TextStyle[] getTextStyle() {
        return textStyle;
    }

    public String toHexString() {
        return String.format("#%06X", (0xFFFFFF & rgb));
    }

    public String toAnsiString() {
        final String COLOR_CHAR = "\u001b[";
        final String RGB_STRING = "38;2;%d;%d;%dm";

        String f = COLOR_CHAR + styleCodeString() + RGB_STRING;

        return String.format(f, getRed(), getGreen(), getBlue());
    }

    private int toColorComponent(final int bitShiftIndex) {
        return (bitShiftIndex > 0 ? (rgb >> bitShiftIndex) : rgb) & 0xFF;
    }

    @Override
    public int hashCode() {
        return 53 * 7 + Objects.hashCode(this.toString());
    }

    private @NonNull String styleCodeString() {
        if (textStyle == null || textStyle.length == 0)
            return "";

        final StringBuilder codeString = new StringBuilder();
        for (final TextStyle style : textStyle) {
            if (style == null)
                continue;

            codeString.append(style.getCode());
            codeString.append(";");
        }

        return codeString.toString();
    }
}
