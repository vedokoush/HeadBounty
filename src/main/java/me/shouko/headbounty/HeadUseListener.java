package me.shouko.headbounty;

import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class HeadUseListener implements Listener {

    @EventHandler
    public void onUse(PlayerInteractEvent e) {
        if (e.getItem() == null) return;
        ItemStack item = e.getItem();
        if (!item.hasItemMeta()) return;

        NamespacedKey key = new NamespacedKey(
                HeadBounty.getPlugin(HeadBounty.class), "money");

        if (!item.getItemMeta().getPersistentDataContainer().has(key, PersistentDataType.DOUBLE))
            return;

        double money = item.getItemMeta()
                .getPersistentDataContainer()
                .get(key, PersistentDataType.DOUBLE);

        HeadBounty.economy.depositPlayer(e.getPlayer(), money);
        item.setAmount(item.getAmount() - 1);

        e.getPlayer().sendMessage("§aNhận được §e" + (int) money + "₫");
        e.setCancelled(true);
    }
}