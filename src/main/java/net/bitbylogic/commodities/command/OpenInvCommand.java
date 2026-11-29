package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class OpenInvCommand extends BaseCommand {

    public OpenInvCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.openinv")) {
            return true;
        }

        Player player = getPlayerSender(sender);

        if (player == null) {
            return true;
        }

        if (args.length < 1) {
            messages.send(sender, "Usage-Openinv");
            return true;
        }

        Player target = resolveTarget(sender, args, 0, "commodities.openinv");

        if (target == null) {
            return true;
        }

        player.openInventory(target.getInventory());
        messages.send(player, "Openinv-Opened", "{player}", target.getName());
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && sender.hasPermission("commodities.openinv")) {
            return getOnlinePlayerNames(args[0]);
        }

        return Collections.emptyList();
    }
}
