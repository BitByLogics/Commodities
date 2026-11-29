package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.manager.TpaManager;
import java.util.Collections;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaCommand extends BaseCommand {

    private final TpaManager tpaManager;

    public TpaCommand(CommoditiesPlugin plugin) {
        super(plugin);
        this.tpaManager = plugin.getTpaManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.tpa")) {
            return true;
        }

        Player player = getPlayerSender(sender);

        if (player == null) {
            return true;
        }

        if (args.length < 1) {
            messages.send(player, "Usage-Tpa");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);

        if (target == null) {
            messages.send(player, "Player-Not-Found", "{player}", args[0]);
            return true;
        }

        if (target.equals(player)) {
            messages.send(player, "Tpa-Cannot-Request-Self");
            return true;
        }

        String seconds = String.valueOf(tpaManager.getLifetimeSeconds());
        tpaManager.createRequest(player, target);
        messages.send(player, "Tpa-Request-Sent", "{player}", target.getName(), "{seconds}", seconds);
        messages.send(target, "Tpa-Request-Received", "{player}", player.getName(), "{seconds}", seconds);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            return getOnlinePlayerNames(args[0]);
        }

        return Collections.emptyList();
    }
}
