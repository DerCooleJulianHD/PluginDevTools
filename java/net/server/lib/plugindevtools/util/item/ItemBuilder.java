package net.server.lib.plugindevtools.util.item;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ItemBuilder {
    private final @NonNull ItemStack itemStack;
    private @NonNull ItemMeta itemMeta;
    public ItemBuilder(final @NonNull Material type, final int id, final int amount) {
        this.itemStack = new ItemStack(type, amount, (byte) id);
        this.itemMeta = Objects.requireNonNull(itemStack.getItemMeta());
    }

    public ItemBuilder(final @NonNull Material type, final int amount) {
        this(type, 0, amount);
    }

    public ItemBuilder(final @NonNull Material type) {
        this(type, 1);
    }

    public final ItemBuilder setDisplayName(final @Nullable String displayName) {
        if (displayName != null) itemMeta.setDisplayName(displayName);
        return this;
    }

    public final ItemBuilder setLore(final @Nullable List<String> lore) {
        if (lore != null && !lore.isEmpty()) itemMeta.setLore(lore);
        return this;
    }

    public final ItemBuilder setLore(final @Nullable String... lore) {
        return this.setLore(Arrays.stream(lore).toList());
    }

    public final ItemBuilder setItemMeta(final @NonNull ItemMeta itemMeta) {
        this.itemMeta = itemMeta;
        return this;
    }

    public final @NonNull ItemMeta getItemMeta() {
        return itemMeta;
    }

    public final @NonNull ItemStack build() {
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
}
