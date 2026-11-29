package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.manager.GodManager;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GodCommand extends BaseCommand {

    private final GodManager godManager;

    public GodCommand(CommoditiesPlugin plugin) {
        super(plugin);
        this.godManager = plugin.getGodManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.god")) {
            return true;
        }

        Player target = resolveTarget(sender, args, 0, "commodities.god.others");

        if (target == null) {
            return true;
        }

        boolean enabled = godManager.toggleGod(target.getUniqueId());

        if (!enabled) {
            messages.send(target, "God-Disabled-Self");

            if (!target.equals(sender)) {
                messages.send(sender, "God-Disabled-Other", "{player}", target.getName());
            }

            return true;
        }

        target.setFoodLevel(20);
        target.setSaturation(20.0F);
        messages.send(target, "God-Enabled-Self");

        if (!target.equals(sender)) {
            messages.send(sender, "God-Enabled-Other", "{player}", target.getName());
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && sender.hasPermission("commodities.god.others")) {
            return getOnlinePlayerNames(args[0]);
        }

        return Collections.emptyList();
    }
}
