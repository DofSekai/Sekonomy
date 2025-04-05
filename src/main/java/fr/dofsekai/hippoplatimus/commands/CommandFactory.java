package fr.dofsekai.hippoplatimus.commands;

import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {

    public static Map<String, CustomCommand> loadCommands(ConfigurationSection section) {
        Map<String, CustomCommand> commands = new HashMap<>();

        if (section == null) {
            return commands;
        }

        for (String cmd : section.getKeys(false)) {
            boolean enabled = section.getBoolean(cmd + ".enabled");

            if (enabled) {
                CustomCommand command = CommandRegistry.createCommand(cmd);
                if (command != null) {
                    commands.put(cmd, command);
                }
            }
        }

        return commands;
    }
}
