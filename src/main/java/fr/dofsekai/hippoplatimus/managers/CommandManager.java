package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.commands.DynamicCommand;
import fr.dofsekai.hippoplatimus.commands.TeamCommand;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandMap;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.SimplePluginManager;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class CommandManager {
    private final Hippoplatimus plugin;
    private final Map<String, DynamicCommand> registeredCommands;

    public CommandManager() {
        plugin = Hippoplatimus.getInstance();
        registeredCommands = new HashMap<>();
    }

    public void registerCommands() {
        ConfigurationSection configSection = plugin.getConfig().getConfigurationSection("commands");
        if (configSection == null) {
            plugin.getLogger().warning("No commands defined in config.yml!");
            return;
        }

        CommandMap commandMap = getCommandMap();
        if (commandMap == null) {
            plugin.getLogger().severe("Unable to access CommandMap!");
            return;
        }

        registeredCommands.put("teams", new TeamCommand(plugin.getConfig()));

        configSection.getKeys(false).forEach(cmd -> {
            commandMap.register(plugin.getName(), registeredCommands.getOrDefault(cmd, new DynamicCommand(cmd, plugin.getConfig())));
        });
    }

    private CommandMap getCommandMap() {
        try {
            if (Bukkit.getPluginManager() instanceof SimplePluginManager) {
                Field commandMapField = SimplePluginManager.class.getDeclaredField("commandMap");
                commandMapField.setAccessible(true);
                return (CommandMap) commandMapField.get(Bukkit.getPluginManager());
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
