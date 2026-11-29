package net.bitbylogic.commodities.command;

import java.util.Collections;
import java.util.List;
import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.manager.TpaManager;
import net.bitbylogic.commodities.model.TpaRequest;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public abstract class TpaResponseCommand extends BaseCommand {

    protected final TpaManager tpaManager;

    protected TpaResponseCommand(CommoditiesPlugin plugin) {
        super(plugin);
        this.tpaManager = plugin.getTpaManager();
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }

        if (!(sender instanceof Player player)) {
            return Collections.emptyList();
        }

        return filterByPrefix(tpaManager.getRequesterNames(player.getUniqueId()), args[0]);
    }

    protected TpaRequest takePendingRequest(Player player, String[] args) {
        if (args.length < 1) {
            TpaRequest latest = tpaManager.takeLatestRequest(player.getUniqueId());

            if (latest == null) {
                messages.send(player, "Tpa-No-Pending-Request");
            }

            return latest;
        }

        Player requester = Bukkit.getPlayerExact(args[0]);

        if (requester == null) {
            messages.send(player, "Player-Not-Found", "{player}", args[0]);
            return null;
        }

        TpaRequest request = tpaManager.takeRequest(player.getUniqueId(), requester.getUniqueId());

        if (request == null) {
            messages.send(player, "Tpa-No-Request-From", "{player}", requester.getName());
        }

        return request;
    }
}
