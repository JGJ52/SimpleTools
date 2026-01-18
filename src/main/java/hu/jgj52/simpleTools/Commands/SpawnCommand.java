package hu.jgj52.simpleTools.Commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static hu.jgj52.simpleTools.SimpleTools.plugin;

public class SpawnCommand implements CommandExecutor, TabCompleter {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cYou need to be a player to go to spawn!");
            return true;
        }
        if (args.length > 0 && args[0].equals("set")) {
            if (!player.hasPermission("simpletools.command.spawn.set")) {
                player.sendMessage("§cYou can't set spawn!");
                return true;
            }

            Location loc = player.getLocation();
            plugin.getConfig().set("world", loc.getWorld().getName());
            plugin.getConfig().set("x", loc.x());
            plugin.getConfig().set("y", loc.y());
            plugin.getConfig().set("z", loc.z());
            plugin.getConfig().set("yaw", loc.getYaw());
            plugin.getConfig().set("pitch", loc.getPitch());
            plugin.saveConfig();
            plugin.reloadConfig();
            player.sendMessage("§aSpawn successfully set!");
        } else {
            if (plugin.getConfig().get("world") == null) {
                player.sendMessage("§cNo spawn set!");
                return true;
            }
            Location spawn = new Location(
                    Bukkit.getWorld(plugin.getConfig().getString("world")),
                    plugin.getConfig().getDouble("x"),
                    plugin.getConfig().getDouble("y"),
                    plugin.getConfig().getDouble("z"),
                    (float) plugin.getConfig().getDouble("yaw"),
                    (float) plugin.getConfig().getDouble("pitch")
            );
            player.teleport(spawn);
        }
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1 && sender.hasPermission("simpletools.command.spawn.set")) {
            return List.of("set");
        }
        return List.of();
    }
}
