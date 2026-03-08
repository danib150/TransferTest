package it.dbruni.lunar.commands;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.module.transfer.TransferModule;
import com.lunarclient.apollo.player.ApolloPlayer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Optional;

public class TransferCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] args) {

        if (!(commandSender instanceof Player player)) {
            commandSender.sendMessage(ChatColor.RED + "This command must be sent as player!");
            return true;
        }

        boolean isLunar = Apollo.getPlayerManager().hasSupport(player.getUniqueId());
        if (!isLunar) {
            player.sendMessage(ChatColor.RED + "You must have lunar client to use this command");
            return true;
        }

        if (args.length != 1){
            player.sendMessage(ChatColor.RED + "Usage /connect [ip:port]");
            return true;
        }

        TransferModule transferModule = Apollo.getModuleManager().getModule(TransferModule.class);
        Optional<ApolloPlayer> optionalApolloPlayer = Apollo.getPlayerManager().getPlayer(player.getUniqueId());

        if (optionalApolloPlayer.isEmpty()) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "Could not find player with the UUID: " + player.getUniqueId());
            return true;
        }

        transferModule.transfer(optionalApolloPlayer.get(), args[0]);

        return true;
    }
}
