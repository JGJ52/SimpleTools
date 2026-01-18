package hu.jgj52.simpleTools.Commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FlyCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length > 0) {
            if (!sender.hasPermission("simpletools.command.fly.others")) {
                sender.sendMessage("§cYou don't have permission to toggle this on others!");
                return true;
            }
            Player target = Bukkit.getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage("§c" + args[0] + " not found!");
                return true;
            }
            if (!target.getAllowFlight()) {
                target.sendMessage("§a" + sender.getName() + " made you fly!");
                sender.sendMessage("§a" + target.getName() + " is now flying!");
            } else {
                target.sendMessage("§c" + sender.getName() + " made you not fly!");
                sender.sendMessage("§c" + target.getName() + " is no longer flying.");
            }
            target.setAllowFlight(!target.getAllowFlight());
        } else {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("§cYou need to be a player to run this command with no args!");
                return true;
            }
            if (!player.getAllowFlight()) {
                player.sendMessage("§aYou are now flying!");
            } else {
                player.sendMessage("§cYou are no longer flying.");
            }
            player.setAllowFlight(!player.getAllowFlight());
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1 && sender.hasPermission("simpletools.command.fly.others")) {
            return null;
        }
        return List.of();
    }
}
