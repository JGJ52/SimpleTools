package hu.jgj52.simpleTools;

import hu.jgj52.simpleTools.Commands.FlyCommand;
import hu.jgj52.simpleTools.Commands.GodCommand;
import hu.jgj52.simpleTools.Commands.SpawnCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class SimpleTools extends JavaPlugin {
    public static SimpleTools plugin;

    @Override
    public void onEnable() {
        // Plugin startup logic
        plugin = this;

        getConfig().options().copyDefaults(true);
        saveConfig();

        getCommand("fly").setExecutor(new FlyCommand());
        getCommand("god").setExecutor(new GodCommand());
        getCommand("spawn").setExecutor(new SpawnCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
