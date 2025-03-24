package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;

import java.io.File;

public class ConfigManager {
    private final Hippoplatimus plugin;

    public ConfigManager() {
        plugin = Hippoplatimus.getInstance();
    }

    public void registerConfigs() {
        File teamsFile = new File(plugin.getDataFolder(), "teams.yml");
        if (!teamsFile.exists()) {
            plugin.saveResource("teams.yml", false);
            plugin.getLogger().info("The default teams.yml file has been copied from resources.");
        }

        File profilesFile = new File(plugin.getDataFolder(), "profiles.yml");
        if (!profilesFile.exists()) {
            plugin.saveResource("profiles.yml", false);
            plugin.getLogger().info("The default profiles.yml file has been copied from resources.");
        }
    }
}
