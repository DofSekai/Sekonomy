package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.commands.CommandFactory;
import fr.dofsekai.hippoplatimus.commands.CustomCommand;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class CommandManager {
    private final Hippoplatimus plugin;
    private final Map<String, CustomCommand> commands;

    public CommandManager(Hippoplatimus plugin) {
        this.plugin = plugin;
        commands = new HashMap<>();
    }

    private void registerCommand(String name, CustomCommand customCommand) {
        try {
            Field commandMapField = Bukkit.getServer().getClass().getDeclaredField("commandMap");
            commandMapField.setAccessible(true);
            CommandMap commandMap = (CommandMap) commandMapField.get(Bukkit.getServer());

            Command bukkitCommand = new BukkitCommand(name) {
                @Override
                public boolean execute(@NotNull CommandSender sender, @NotNull String label, @NotNull String[] args) {
                    return customCommand.onCommand(sender, this, label, args);
                }
            };

            commandMap.register(plugin.getName(), bukkitCommand);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            plugin.getLogger().severe("Error while registering command : " + name);
        }
    }

    public void loadCommands() {
        FileConfiguration config = plugin.getConfig();

        commands.putAll(CommandFactory.loadCommands(config.getConfigurationSection("commands")));

        for (Map.Entry<String, CustomCommand> entry : commands.entrySet()) {
            registerCommand(entry.getKey(), entry.getValue());
        }
    }

    public void unloadCommands() {
        commands.clear();
    }
}
