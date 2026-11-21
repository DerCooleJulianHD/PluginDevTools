package net.server.lib.plugindevtools.util;

import org.jspecify.annotations.NonNull;

@FunctionalInterface
public interface PlaceholderAdaption {
    void setPlaceholder(final @NonNull String regex, final String replacement);
}
