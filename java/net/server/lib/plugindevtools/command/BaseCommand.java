package net.server.lib.plugindevtools.command;

import net.server.lib.plugindevtools.color.NamedTextColor;
import net.server.lib.plugindevtools.plugin.ServerPlugin;
import net.server.lib.plugindevtools.util.Audience;
import net.server.lib.plugindevtools.util.IChatComponent;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.awt.*;
import java.util.List;
import java.util.Objects;

public abstract class BaseCommand implements CommandExecutor, TabCompleter, Audience {
    protected final @NonNull ServerPlugin plugin;

    protected final @NonNull String name;
    protected String permission;
    protected boolean requiresPlayer;
    protected int minArgsLength = 0;
    protected int maxArgsLength;
    protected String[] aliases = new String[0];

    protected final @Nullable BaseCommand parent;
    public BaseCommand(final @NonNull ServerPlugin plugin, @Nullable BaseCommand parent, final @NonNull String name, final boolean requiresPlayer) {
        this.plugin = plugin;
        this.name = name;
        this.requiresPlayer = requiresPlayer;
        this.parent = parent;
    }

    public BaseCommand(final @NonNull ServerPlugin plugin, final @NonNull String name, final boolean requiresPlayer) {
        this(plugin, null, name, requiresPlayer);
    }

    protected abstract void run(final @NonNull CommandSender sender, final String @NonNull [] args);

    @Override
    public final boolean onCommand(final @NonNull CommandSender sender, final @NonNull Command command, final @NonNull String label, final @NonNull String[] args) {
        return this.execute(sender, args);
    }

    public final boolean execute(final @NonNull CommandSender sender, final @NonNull String[] args) {
        if (requiresPlayer && !(sender instanceof Player)) {
            sendMessage(sender, ChatColor.RED + ChatColor.ITALIC.toString() + "Nur Spieler können den Befehl ausführen.");
            return false;
        }

        if (permission != null && !permission.isEmpty() && !sender.hasPermission(permission)) {
            sendMessage(sender, "Dir fehlen die Rechte um den Befehl ausführen zu können.");
            return false;
        }

        run(sender, args);
        return true;
    }

    public final @NonNull String name() {
        return name;
    }

    public final @Nullable String getPermission() {
        return permission;
    }

    public final void setPermission(final String permission) {
        this.permission = permission;
    }

    public final String[] getAliases() {
        return aliases;
    }

    public final void setAliases(final String... aliases) {
        this.aliases = aliases;
    }

    public final boolean hasParent() {
        return parent != null;
    }

    public final @NonNull BaseCommand getParent() {
        return Objects.requireNonNull(parent, "Parent in" + (name().isEmpty() ? getClass().getSimpleName() : name) + " is NULL but is required.");
    }

    public final void setMinArgsLength(final int minArgsLength) {
        this.minArgsLength = minArgsLength;
    }

    public final void setMaxArgsLength(final int maxArgsLength) {
        this.maxArgsLength = maxArgsLength;
    }

    public final int getMinArgsLength() {
        return minArgsLength;
    }

    public final int getMaxArgsLength() {
        return maxArgsLength;
    }

    public final boolean isBetweenArgsLength(final String @NonNull [] args) {
        return args.length >= minArgsLength || args.length <= maxArgsLength;
    }

    public final boolean isRequiresPlayer() {
        return requiresPlayer;
    }

    public final void setRequiresPlayer(final boolean requiresPlayer) {
        this.requiresPlayer = requiresPlayer;
    }

    public final void sendUsage(final @NonNull CommandSender sender, final @NonNull String usage) {
        sendMessage(sender, NamedTextColor.DEEP_RED.toAnsiString() + ChatColor.ITALIC + "Benutzung: " + ChatColor.DARK_GRAY + "/" + ChatColor.GRAY + usage);
    }

    @Override
    public @NonNull List<String> onTabComplete(@NonNull CommandSender sender, @NonNull Command command, @NonNull String label, @NonNull String[] args) {
        return TabCompletions.getOnlinePlayers(); // Default
    }

    public @NonNull ServerPlugin getPlugin() {
        return plugin;
    }

    @Override
    public void sendMessage(final @NonNull CommandSender sender, @NonNull String message) {
        plugin.sendMessage(sender, message);
    }

    @Override
    public void sendMessage(@NonNull CommandSender sender, @NonNull IChatComponent iChatComponent) {
        sendMessage(sender, iChatComponent.toString());
    }
}
