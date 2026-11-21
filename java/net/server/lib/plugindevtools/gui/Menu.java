package net.server.lib.plugindevtools.gui;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public abstract class Menu implements InventoryHolder {
    protected final @NonNull Set<Player> viewers = new HashSet<>();

    protected final @NonNull Inventory inventory;
    protected final @NonNull Map<Integer, ItemStack> items = new HashMap<>();

    protected Menu() {
        this.inventory = Bukkit.createInventory(this, getSize(), getTitle());
    }

    public abstract @NonNull String getTitle();
    public abstract int getSize();

    public final void setItem(final int index, final @NonNull ItemStack itemStack) {
        items.put(index, itemStack);
        // remove the item that is already in this slot.
        if (inventory.getItem(index) != null) {
            inventory.clear(index);
        }

        inventory.setItem(index, itemStack);
    }

    public final void open(final @NonNull Player viewer) {
        this.viewers.add(viewer);
        items.forEach(inventory::setItem);
        viewer.openInventory(getInventory());
    }

    @Override
    public final @NonNull Inventory getInventory() {
        return inventory;
    }

    public final @NonNull Set<Player> getViewers() {
        return viewers;
    }

    public final boolean isInteractiveItemStack(final @NonNull ItemStack itemStack) {
        return itemStack instanceof Interactive;
    }

    public final boolean isInteractiveItemStack(final int index) {
        final ItemStack itemStack = items.get(index);
        if (itemStack == null)
            return false;

        return isInteractiveItemStack(itemStack);
    }

    public final void onInteract(final int index, final @NonNull ClickType clickType) {
        if (!isInteractiveItemStack(index))
            return;

        final Interactive interactive = (Interactive) items.get(index);
        if (interactive == null)
            return;

        interactive.onClick(clickType);
    }

    public @NonNull Map<Integer, ItemStack> getItems() {
        return items;
    }
}
