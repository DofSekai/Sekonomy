package fr.dofsekai.sekonomy.managers;

import fr.dofsekai.sekonomy.Sekonomy;

import java.io.File;

public class ConfigManager {
    private static ConfigManager instance;
    private final Sekonomy plugin;

    private ConfigManager() {
        this.plugin = Sekonomy.get();
    }

    public static ConfigManager get() {
        if (instance == null) instance = new ConfigManager();
        return instance;
    }

    public void loadConfigs() {
        File teamFile = new File(plugin.getDataFolder(), "teams.yml");

        plugin.saveDefaultConfig();
        if (!teamFile.exists()) plugin.saveResource("teams.yml", false);
    }
}
