package net.server.lib.plugindevtools.util.item;

import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.meta.ItemMeta;
import org.jspecify.annotations.NonNull;

public final class CustomModelItem extends ItemBuilder {
    public CustomModelItem(final ServerPlugin plugin, final @NonNull Material type, final String key) {
        super(type);
        final ItemMeta meta = getItemMeta();
        final NamespacedKey namespace = new NamespacedKey(plugin, key);
        meta.setItemModel(namespace);
    }
}
