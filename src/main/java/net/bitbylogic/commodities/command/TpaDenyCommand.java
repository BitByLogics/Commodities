package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.model.TpaRequest;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaDenyCommand extends TpaResponseCommand {

    public TpaDenyCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.tpdeny")) {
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

        messages.send(player, "Tpa-Denied-Target", "{player}", tpaManager.getName(request.requester()));

        Player requester = Bukkit.getPlayer(request.requester());

        if (requester == null) {
            return true;
        }

        messages.send(requester, "Tpa-Denied-Requester", "{player}", player.getName());
        return true;
    }
}
