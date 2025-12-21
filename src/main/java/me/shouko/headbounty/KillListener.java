package me.shouko.headbounty;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;

public class KillListener implements Listener {

    private static final double PERCENT = 0.10;
    private static final double MAX = 1_000_000;

    @EventHandler
    public void onKill(PlayerDeathEvent e) {
        Player victim = e.getEntity();
        Player killer = victim.getKiller();
        if (killer == null) return;

        double balance = HeadBounty.economy.getBalance(victim);
        double value = Math.min(balance * PERCENT, MAX);
        if (value < 1) return;

        HeadBounty.economy.withdrawPlayer(victim, value);

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();
        meta.setOwningPlayer(victim);
        meta.setDisplayName("§c☠ Head of " + victim.getName());
        meta.setLore(java.util.List.of(
                "§7Giá trị: §e" + (int) value + "₫",
                "§7Cướp từ: §c" + victim.getName(),
                "§8(Right-click để nhận tiền)"
        ));

        NamespacedKey key = new NamespacedKey(HeadBounty.getPlugin(HeadBounty.class), "money");
        meta.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, value);

        head.setItemMeta(meta);
        victim.getWorld().dropItemNaturally(victim.getLocation(), head);
    }
}