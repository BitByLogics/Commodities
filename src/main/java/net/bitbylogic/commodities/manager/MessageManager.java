package net.bitbylogic.commodities.manager;

import net.bitbylogic.commodities.CommoditiesPlugin;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class MessageManager {

    private final CommoditiesPlugin plugin;
    private FileConfiguration messages;

    public MessageManager(CommoditiesPlugin plugin) {
        this.plugin = plugin;
        reloadMessages();
    }

    public void reloadMessages() {
        File file = new File(plugin.getDataFolder(), "messages.yml");

        if (!file.exists()) {
            plugin.saveResource("messages.yml", false);
        }

        messages = YamlConfiguration.loadConfiguration(file);

        InputStream defaultStream = plugin.getResource("messages.yml");

        if (defaultStream == null) {
            return;
        }

        messages.setDefaults(YamlConfiguration.loadConfiguration(new InputStreamReader(defaultStream, StandardCharsets.UTF_8)));
    }

    public String getMessage(String key, String... replacements) {
        String message = messages.getString(key);

        if (message == null) {
            plugin.getLogger().warning("The message " + key + " is missing from messages.yml.");
            return key;
        }

        for (int index = 0; index + 1 < replacements.length; index += 2) {
            message = message.replace(replacements[index], replacements[index + 1]);
        }

        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public void send(CommandSender receiver, String key, String... replacements) {
        String message = getMessage(key, replacements);

        if (message.isEmpty()) {
            return;
        }

        receiver.sendMessage(message);
    }
}
