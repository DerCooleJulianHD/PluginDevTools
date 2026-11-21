package net.server.lib.plugindevtools.plugin;

import org.bukkit.plugin.Plugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface Prefix {
    @Nullable String getPrefix();

    void setPrefix(final String prefix);

    static @Nullable String ofPlugin(final @NonNull Plugin plugin) {
        return !(plugin instanceof final Prefix prefix) ? null : prefix.getPrefix();
    }
}
