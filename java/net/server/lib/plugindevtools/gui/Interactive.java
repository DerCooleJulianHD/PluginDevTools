package net.server.lib.plugindevtools.gui;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

@FunctionalInterface
public interface Interactive {
    @NonNull Consumer<Player> onClick(final @NonNull ClickType clickType);
}
