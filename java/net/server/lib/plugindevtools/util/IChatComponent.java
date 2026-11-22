package net.server.lib.plugindevtools.util;

import net.server.lib.plugindevtools.color.NamedTextColor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class IChatComponent {
    private final @NonNull StringBuilder contentBuilder;
    public IChatComponent(final @NonNull StringBuilder builder) {
        this.contentBuilder = builder;
    }

    public IChatComponent(final @NonNull String content, final @Nullable NamedTextColor color) {
        this(new StringBuilder(color != null ? color.toAnsiString() : "").append(content));
    }

    public IChatComponent(final @NonNull String content) {
        this(content, null);
    }

    public @NonNull StringBuilder getBuilder() {
        return contentBuilder;
    }

    @Override
    public String toString() {
        return contentBuilder.toString();
    }
}
