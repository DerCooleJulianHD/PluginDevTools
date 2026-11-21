package net.server.lib.plugindevtools.configuration;

import net.server.lib.plugindevtools.plugin.Prefix;
import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class PluginConfiguration extends YamlFileConfiguration implements Prefix {
    public PluginConfiguration(final @NonNull ServerPlugin plugin) {
        super(plugin, plugin.getDataFolder(), "config");
    }

    @Override
    public @Nullable String getPrefix() {
        return read("prefix", String.class);
    }

    @Override
    public void setPrefix(final String prefix) {
        if (prefix != null) write("prefix", prefix);
    }
}
