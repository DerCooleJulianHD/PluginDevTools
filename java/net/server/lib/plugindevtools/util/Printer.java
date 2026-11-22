package net.server.lib.plugindevtools.util;

import net.server.lib.plugindevtools.plugin.Prefix;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import org.jspecify.annotations.NonNull;

public class Printer<T> {
    public void print(final @NonNull Plugin plugin, final @NonNull CommandSender sender, final @NonNull T print) {
        this.print(plugin instanceof final Prefix prefix ? prefix.getPrefix() : null, sender, print);
    }

    public void print(final String prefix, final @NonNull CommandSender sender, final T print) {
        final StringBuilder b = new StringBuilder();
        if (prefix != null) {
            b.append(prefix);
        }

        b.append(print);
        sender.sendMessage(StringUtils.replaceColorCodes(b.toString()));
    }
}
