package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import net.bitbylogic.commodities.manager.MessageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

public abstract class BaseCommand implements TabExecutor {

    protected final CommoditiesPlugin plugin;
    protected final MessageManager messages;

    protected BaseCommand(CommoditiesPlugin plugin) {
        this.plugin = plugin;
        this.messages = plugin.getMessageManager();
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        return Collections.emptyList();
    }

    protected boolean hasPermission(CommandSender sender, String permission) {
        if (sender.hasPermission(permission)) {
            return true;
        }

        messages.send(sender, "No-Permission");
        return false;
    }

    protected Player getPlayerSender(CommandSender sender) {
        if (sender instanceof Player player) {
            return player;
        }

        messages.send(sender, "Players-Only");
        return null;
    }

    protected Player resolveTarget(CommandSender sender, String[] args, int index, String othersPermission) {
        if (args.length <= index) {
            if (sender instanceof Player player) {
                return player;
            }

            messages.send(sender, "Console-Must-Specify-Player");
            return null;
        }

        Player target = Bukkit.getPlayerExact(args[index]);

        if (target == null) {
            messages.send(sender, "Player-Not-Found", "{player}", args[index]);
            return null;
        }

        if (target.equals(sender)) {
            return target;
        }

        if (!hasPermission(sender, othersPermission)) {
            return null;
        }

        return target;
    }

    protected List<String> getOnlinePlayerNames(String input) {
        List<String> names = new ArrayList<>();

        for (Player player : Bukkit.getOnlinePlayers()) {
            names.add(player.getName());
        }

        return filterByPrefix(names, input);
    }

    protected List<String> filterByPrefix(List<String> options, String input) {
        List<String> matches = new ArrayList<>();
        String lowerInput = input.toLowerCase();

        for (String option : options) {
            if (!option.toLowerCase().startsWith(lowerInput)) {
                continue;
            }

            matches.add(option);
        }

        return matches;
    }
}
