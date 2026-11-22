package net.server.lib.plugindevtools.registry;

import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class ListenerManager extends Registry<Listener> {
    private final @NonNull Plugin plugin;
    private final PluginManager pm = Bukkit.getPluginManager();
    public ListenerManager(@NonNull Plugin plugin) {
        this.plugin = plugin;
    }

    public void addListener(final @NonNull Listener listener) {
        addEntry(listener.getClass().toString(), listener);
        pm.registerEvents(listener, plugin);
    }

    public void removeListener(final @NonNull Listener listener) {
        removeEntry(listener.getClass().toString());
        HandlerList.unregisterAll(listener);
    }

    @Nullable
    public Listener getListener(final Class<Listener> clazz) {
        return getEntry(clazz.toString());
    }

    public @NonNull Plugin getPlugin() {
        return plugin;
    }
}
