package net.server.lib.plugindevtools.plugin;

import net.server.lib.plugindevtools.color.NamedTextColor;
import net.server.lib.plugindevtools.color.TextStyle;
import net.server.lib.plugindevtools.util.Printer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.ConsoleCommandSender;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.awt.*;

public final class Console extends Printer<String> {
    private final @NonNull ServerPlugin plugin;
    private static final ConsoleCommandSender sender = Bukkit.getConsoleSender();

    public Console(final @NonNull ServerPlugin plugin) {
        this.plugin = plugin;
    }

    public void printLine(final @NonNull String message) {
        super.print(plugin, sender, message);
    }

    public void printLine(final String prefix, final @NonNull String message) {
        super.print(prefix, sender, message);
    }

    public void printException(final @Nullable String message, final @NonNull Exception exception) {
        final StringBuilder sb = new StringBuilder();
        final String LINE_PREFIX = NamedTextColor.DEEP_RED.toAnsiString() + ChatColor.BOLD + "Exception" + ChatColor.DARK_GRAY + ": ";
        sb.append(LINE_PREFIX).append(ChatColor.BLUE).append(plugin.getName())
                .append(NamedTextColor.GRAY).append(TextStyle.ITALIC).append(" has thrown: ")
                .append(NamedTextColor.LIGHT_RED).append(exception.getClass().getSimpleName()).append(NamedTextColor.GRAY).append(": ");

        if (message != null)
            sb.append(NamedTextColor.LIGHT_RED).append(message);

        sb.append("\n");
        for (final StackTraceElement ste : exception.getStackTrace())
            sb.append(LINE_PREFIX).append(NamedTextColor.LIGHT_RED).append(TextStyle.ITALIC).append(ste.toString()).append("\n");

        printLine(sb.toString());
    }

    public void printException(final @NonNull Exception exception) {
        this.printException(null, exception);
    }

    public static Console ofPlugin(final @NonNull ServerPlugin plugin) {
        return plugin.getConsole();
    }

    public @NonNull ServerPlugin getPlugin() {
        return plugin;
    }
}
