package fr.dofsekai.hippoplatimus.services;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.teams.commands.TeamCommand;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.configuration.ConfigurationSection;

import java.lang.reflect.Field;

public class CommandService {
    private final Hippoplatimus plugin;
    private CommandMap commandMap;
    private ConfigurationSection commandsSection;

    public CommandService() {
        this.plugin = Hippoplatimus.getInstance();
        setupCommandMap();
    }

    private void setupCommandMap() {
        try {
            Field commandMapField = Bukkit.getServer().getClass().getDeclaredField("commandMap");
            commandMapField.setAccessible(true);
            this.commandMap = (CommandMap) commandMapField.get(Bukkit.getServer());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public void registerCommands() {
        this.commandsSection = plugin.getConfig().getConfigurationSection("commands");
        if (commandsSection == null) {
            plugin.getLogger().warning("No commands defined in config.yml!");
            return;
        }

        commandsSection.getKeys(false).forEach(cmd -> {
            String description = commandsSection.getString(cmd + ".description");
            String usage = commandsSection.getString(cmd + ".usage");
            String permission = commandsSection.getString(cmd + ".permission");

            Command command;
            switch (cmd.toLowerCase()) {
                case "teams":
                    command = new TeamCommand(cmd, description, usage, permission);
                    break;
                default:
                    return;
            }

            commandMap.register(plugin.getName(), command);
        });
    }
}
