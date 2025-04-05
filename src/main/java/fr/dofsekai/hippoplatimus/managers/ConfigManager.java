package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;

public class ConfigManager {
    private final Hippoplatimus plugin;

    public ConfigManager(Hippoplatimus plugin) {
        this.plugin = plugin;
    }

    public void loadConfigs() {
        plugin.saveDefaultConfig();
        plugin.saveResource("teams.yml", false);
        plugin.saveResource("profiles.yml", false);
    }
}
