package fr.dofsekai.hippoplatimus.services;

import fr.dofsekai.hippoplatimus.Hippoplatimus;

import java.io.File;

public class ConfigService {
    private final Hippoplatimus plugin;

    public ConfigService() {
        plugin = Hippoplatimus.getInstance();
    }

    public void registerConfigs() {
        File teamsFile = new File(plugin.getDataFolder(), "teams.yml");
        if (!teamsFile.exists()) {
            plugin.saveResource("teams.yml", false);
            plugin.getLogger().info("The default teams.yml file has been copied from resources.");
        }
    }
}
