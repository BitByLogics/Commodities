package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TrashCommand extends BaseCommand {

    public TrashCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.trash")) {
            return true;
        }

        Player player = getPlayerSender(sender);

        if (player == null) {
            return true;
        }

        player.openInventory(Bukkit.createInventory(null, 54, messages.getMessage("Trash-Title")));
        return true;
    }
}
