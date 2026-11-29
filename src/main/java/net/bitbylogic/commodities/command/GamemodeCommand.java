package net.bitbylogic.commodities.command;

import net.bitbylogic.commodities.CommoditiesPlugin;
import java.util.Collections;
import java.util.List;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCommand extends BaseCommand {

    private static final List<String> GAME_MODE_NAMES = List.of("survival", "creative", "adventure", "spectator");

    public GamemodeCommand(CommoditiesPlugin plugin) {
        super(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!hasPermission(sender, "commodities.gamemode")) {
            return true;
        }

        if (args.length < 1) {
            messages.send(sender, "Usage-Gamemode");
            return true;
        }

        GameMode gameMode = parseGameMode(args[0]);

        if (gameMode == null) {
            messages.send(sender, "Gamemode-Invalid", "{input}", args[0]);
            return true;
        }

        Player target = resolveTarget(sender, args, 1, "commodities.gamemode.others");

        if (target == null) {
            return true;
        }

        String gameModeName = gameMode.name().toLowerCase();
        target.setGameMode(gameMode);
        messages.send(target, "Gamemode-Changed-Self", "{gamemode}", gameModeName);

        if (target.equals(sender)) {
            return true;
        }

        messages.send(sender, "Gamemode-Changed-Other", "{player}", target.getName(), "{gamemode}", gameModeName);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1) {
            return filterByPrefix(GAME_MODE_NAMES, args[0]);
        }

        if (args.length == 2 && sender.hasPermission("commodities.gamemode.others")) {
            return getOnlinePlayerNames(args[1]);
        }

        return Collections.emptyList();
    }

    private GameMode parseGameMode(String input) {
        switch (input.toLowerCase()) {
            case "survival", "s", "0" -> {
                return GameMode.SURVIVAL;
            }
            case "creative", "c", "1" -> {
                return GameMode.CREATIVE;
            }
            case "adventure", "a", "2" -> {
                return GameMode.ADVENTURE;
            }
            case "spectator", "sp", "3" -> {
                return GameMode.SPECTATOR;
            }
            default -> {
                return null;
            }
        }
    }
}
