package fr.dofsekai.hippoplatimus;

import org.bukkit.plugin.java.JavaPlugin;

public final class Hippoplatimus extends JavaPlugin {
    private static Hippoplatimus instance;

    @Override
    public void onEnable() {
        instance = this;

        if (this.getDataFolder().mkdir()) {
            getLogger().info("The Hippoplatimus folder has been created");
        }

        this.saveDefaultConfig();
        this.reloadConfig();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static Hippoplatimus getInstance() {
        return instance;
    }
}
