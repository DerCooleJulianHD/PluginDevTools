package net.server.lib.plugindevtools.plugin;

import net.server.lib.plugindevtools.color.NamedTextColor;
import net.server.lib.plugindevtools.color.TextStyle;
import net.server.lib.plugindevtools.command.BaseCommand;
import net.server.lib.plugindevtools.configuration.PluginConfiguration;
import net.server.lib.plugindevtools.registry.ListenerManager;
import net.server.lib.plugindevtools.util.Audience;
import net.server.lib.plugindevtools.util.IChatComponent;
import net.server.lib.plugindevtools.util.Printer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.awt.*;
import java.util.Objects;

public abstract class ServerPlugin extends JavaPlugin implements Audience, Prefix {
    private Console console;
    private ListenerManager listenerManager;

    private PluginConfiguration configuration;
    public void onInit() {}
    @Override
    public final void onLoad() {
        console = new Console(this);
        // register Manager-Classes.
        listenerManager = new ListenerManager(this);
        // invoke initialization of this Plugin.
        onInit();
    }

    public abstract void onStart();
    @Override
    public final void onEnable() {
        onStart(); // Plugin start logic
        if (isEnabled()) sendPluginState(State.ENABLE);
    }

    public void onStop() {}
    @Override
    public final void onDisable() {
        onStop(); // Plugin stop logic
        sendPluginState(State.DISABLE);
    }

    public final void sendPluginState(final @NonNull State state) {
        sendPluginState(this, state);
    }

    public static void sendPluginState(final Plugin plugin, final @NonNull State state) {
        final ConsoleCommandSender logger = Bukkit.getConsoleSender();
        final StringBuilder builder = new StringBuilder();
        builder.append(new IChatComponent(state.toString, state == State.ENABLE ? NamedTextColor.DEEP_GREEN : NamedTextColor.DEEP_RED)).append(new IChatComponent(": ", NamedTextColor.DARK_GRAY));
        builder.append(new IChatComponent(plugin.getName(), NamedTextColor.GRAY));
        builder.append(NamedTextColor.GRAY.toAnsiString()).append(TextStyle.ITALIC).append(new IChatComponent("has been successfully ")).append(state);
        logger.sendMessage(builder.toString());
    }

    public final void registerCommand(final BaseCommand command) {
        if (command != null) Objects.requireNonNull(getCommand(command.name())).setExecutor(command);
    }

    public final @NonNull ListenerManager getListenerManager() {
        return listenerManager;
    }

    public final @NonNull Console getConsole() {
        return console;
    }

    @Override
    public final void sendMessage(final @NonNull CommandSender sender, @NonNull String message) {
        final Printer<String> printer = new Printer<>();
        printer.print(this, sender, message);
    }

    @Override
    public void sendMessage(@NonNull CommandSender sender, @NonNull IChatComponent iChatComponent) {
        this.sendMessage(sender, iChatComponent.toString());
    }

    public final PluginConfiguration getConfiguration() {
        return configuration;
    }

    public final void loadConfiguration() {
        if (configuration == null) configuration = new PluginConfiguration(this);
    }

    public @Nullable String getPrefix() {
        return configuration.getPrefix();
    }

    @Override
    public final void setPrefix(final String prefix) {
        configuration.setPrefix(prefix);
    }

    public enum State {
        ENABLE("Enabled"),
        DISABLE("Disabled");

        private final @NonNull String toString;
        State(final @NonNull String toString) {
            this.toString = toString;
        }

        @Override
        public String toString() {
            return toString;
        }
    }
}
