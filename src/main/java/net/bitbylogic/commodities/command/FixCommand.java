package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

public class FixCommand extends BaseCommand {

    public FixCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.fix")) {
            return true;
        }

        Player player = getPlayerSender(sender);

        if (player == null) {
            return true;
        }

        ItemStack item = player.getInventory().getItemInMainHand();

        if (item.getType() == Material.AIR) {
            messages.send(player, "Fix-Nothing-In-Hand");
            return true;
        }

        ItemMeta meta = item.getItemMeta();

        if (item.getType().getMaxDurability() <= 0 || !(meta instanceof Damageable damageable)) {
            messages.send(player, "Fix-Not-Repairable");
            return true;
        }

        if (damageable.getDamage() == 0) {
            messages.send(player, "Fix-Already-Repaired");
            return true;
        }

        damageable.setDamage(0);
        item.setItemMeta(meta);
        messages.send(player, "Fix-Success");
        return true;
    }
}
