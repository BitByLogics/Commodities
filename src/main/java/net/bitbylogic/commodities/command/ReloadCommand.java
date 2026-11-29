package net.bitbylogic.commodities.command;

import java.util.Collections;
import java.util.List;
import net.bitbylogic.commodities.CommoditiesPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public class ReloadCommand extends BaseCommand {

    public ReloadCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.reload")) {
            return true;
        }

        if (args.length < 1 || !args[0].equalsIgnoreCase("reload")) {
            messages.send(sender, "Usage-Reload");
            return true;
        }

        plugin.reloadPlugin();
        messages.send(sender, "Reload-Success");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && sender.hasPermission("commodities.reload")) {
            return filterByPrefix(List.of("reload"), args[0]);
        }

        return Collections.emptyList();
    }
}
