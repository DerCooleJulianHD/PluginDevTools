package net.server.lib.plugindevtools.util;

import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NonNull;

public interface Audience {
    void sendMessage(final @NonNull CommandSender sender, final @NonNull String message);
    void sendMessage(final @NonNull CommandSender sender, final @NonNull IChatComponent iChatComponent);
}
