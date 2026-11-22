package net.server.lib.plugindevtools;

import net.server.lib.plugindevtools.gui.MenuInteractListener;
import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class PluginDevTools extends JavaPlugin {
    private static PluginDevTools instance;
    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;
        Bukkit.getPluginManager().registerEvents(new MenuInteractListener(), this);
        ServerPlugin.sendPluginState(this, ServerPlugin.State.ENABLE);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        ServerPlugin.sendPluginState(this, ServerPlugin.State.DISABLE);
    }

    public static PluginDevTools getInstance() {
        return instance;
    }
}
