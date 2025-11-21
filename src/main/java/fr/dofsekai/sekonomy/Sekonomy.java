package fr.dofsekai.sekonomy;

import fr.dofsekai.sekonomy.managers.*;
import org.bukkit.plugin.java.JavaPlugin;

public final class Sekonomy extends JavaPlugin {
    private static Sekonomy instance;

    @Override
    public void onEnable() {
        instance = this;

        if (getDataFolder().mkdir()) {
            getLogger().info("The Sekonomy folder has been created.");
        }

        PluginManager pluginManager = PluginManager.get();
        pluginManager.checkPlugins();

        ConfigManager configManager = ConfigManager.get();
        configManager.loadConfigs();

        CommandManager commandManager = CommandManager.get();
        commandManager.registerCommands();

        TeamManager teamManager = TeamManager.get();
        teamManager.loadTeams();

        ProfileManager profileManager = ProfileManager.get();
        profileManager.registerEvents();

        PlaceholderManager placeholderManager = PlaceholderManager.get();
        placeholderManager.registerPlaceholders();
    }

    public static Sekonomy get() {
        return instance;
    }
}
