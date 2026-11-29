package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class EnderChestCommand extends BaseCommand {

    public EnderChestCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.enderchest")) {
            return true;
        }

        Player target = resolveTarget(sender, args, 0, "commodities.enderchest.others");

        if (target == null) {
            return true;
        }

        Player player = getPlayerSender(sender);

        if (player == null) {
            return true;
        }

        player.openInventory(target.getEnderChest());

        if (!target.equals(player)) {
            messages.send(player, "Enderchest-Opened-Other", "{player}", target.getName());
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && sender.hasPermission("commodities.enderchest.others")) {
            return getOnlinePlayerNames(args[0]);
        }

        return Collections.emptyList();
    }
}
