package net.bitbylogic.commodities;

import net.bitbylogic.commodities.command.BaseCommand;
import net.bitbylogic.commodities.command.EnderChestCommand;
import net.bitbylogic.commodities.command.FixCommand;
import net.bitbylogic.commodities.command.GamemodeCommand;
import net.bitbylogic.commodities.command.GodCommand;
import net.bitbylogic.commodities.command.OpenInvCommand;
import net.bitbylogic.commodities.command.ReloadCommand;
import net.bitbylogic.commodities.command.TpaAcceptCommand;
import net.bitbylogic.commodities.command.TpaCommand;
import net.bitbylogic.commodities.command.TpaDenyCommand;
import net.bitbylogic.commodities.command.TrashCommand;
import net.bitbylogic.commodities.listener.GodListener;
import net.bitbylogic.commodities.manager.GodManager;
import net.bitbylogic.commodities.manager.MessageManager;
import net.bitbylogic.commodities.manager.TpaManager;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class CommoditiesPlugin extends JavaPlugin {

    private MessageManager messageManager;
    private GodManager godManager;
    private TpaManager tpaManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        messageManager = new MessageManager(this);
        godManager = new GodManager();
        tpaManager = new TpaManager(this);

        getServer().getPluginManager().registerEvents(new GodListener(godManager), this);

        registerCommand("gamemode", new GamemodeCommand(this));
        registerCommand("god", new GodCommand(this));
        registerCommand("openinv", new OpenInvCommand(this));
        registerCommand("enderchest", new EnderChestCommand(this));
        registerCommand("fix", new FixCommand(this));
        registerCommand("tpa", new TpaCommand(this));
        registerCommand("tpaccept", new TpaAcceptCommand(this));
        registerCommand("tpdeny", new TpaDenyCommand(this));
        registerCommand("trash", new TrashCommand(this));
        registerCommand("commodities", new ReloadCommand(this));
    }

    public void reloadPlugin() {
        reloadConfig();
        messageManager.reloadMessages();
    }

    private void registerCommand(String name, BaseCommand executor) {
        PluginCommand command = getCommand(name);

        if (command == null) {
            getLogger().warning("The command " + name + " is missing from plugin.yml and was not registered.");
            return;
        }

        command.setExecutor(executor);
        command.setTabCompleter(executor);
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }

    public GodManager getGodManager() {
        return godManager;
    }

    public TpaManager getTpaManager() {
        return tpaManager;
    }

}
