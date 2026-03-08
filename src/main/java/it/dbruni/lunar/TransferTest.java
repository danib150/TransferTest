package it.dbruni.lunar;

import it.dbruni.lunar.commands.TransferCommand;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TransferTest extends JavaPlugin {

    @Override
    public void onEnable() {
        PluginManager pm = Bukkit.getPluginManager();

        if (!pm.isPluginEnabled("Apollo-Bukkit")) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "Could not Enable TransferTest the plugin Apollo-Bukkit is not enabled");
            pm.disablePlugin(this);
            return;
        }

        getCommand("transfer").setExecutor(new TransferCommand());
    }
}
