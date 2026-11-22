package net.server.lib.plugindevtools.gui;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public final class MenuInteractListener implements Listener {
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        final InventoryAction action = event.getAction();
        final Inventory target = event.getClickedInventory();
        if (target == null || (!(target.getHolder() instanceof final Menu menu)))
            return;

        if (!event.isCancelled())
            event.setCancelled(true);

        menu.onInteract(event.getSlot(), event.getClick());
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (!event.hasItem())
            return;

        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItem();
        if (itemStack == null)
            return;

        if (!(itemStack instanceof final Interactive interactive))
            return;

        if (event.getAction() != Action.RIGHT_CLICK_AIR || event.getAction() != Action.LEFT_CLICK_BLOCK)
            return;

        interactive.onClick(ClickType.RIGHT);
    }
}
