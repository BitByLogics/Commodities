package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.model.TpaRequest;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaAcceptCommand extends TpaResponseCommand {

    public TpaAcceptCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.tpaccept")) {
            return true;
        }

        Player player = getPlayerSender(sender);

        if (player == null) {
            return true;
        }

        TpaRequest request = takePendingRequest(player, args);

        if (request == null) {
            return true;
        }

        Player requester = Bukkit.getPlayer(request.requester());

        if (requester == null) {
            messages.send(player, "Tpa-Requester-Offline");
            return true;
        }

        requester.teleport(player);
        messages.send(player, "Tpa-Accepted-Target", "{player}", requester.getName());
        messages.send(requester, "Tpa-Accepted-Requester", "{player}", player.getName());
        return true;
    }
}
