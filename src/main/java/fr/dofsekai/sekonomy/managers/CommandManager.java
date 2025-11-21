package fr.dofsekai.sekonomy.managers;

import fr.dofsekai.sekonomy.Sekonomy;
import fr.dofsekai.sekonomy.commands.TeamCommand;

public class CommandManager {
    private static CommandManager instance;
    private final Sekonomy plugin;

    private CommandManager() {
        this.plugin = Sekonomy.get();
    }

    public static CommandManager get() {
        if (instance == null) instance = new CommandManager();
        return instance;
    }

    public void registerCommands() {
        plugin.getCommand("teams").setExecutor(new TeamCommand());
    }
}
