package fr.dofsekai.hippoplatimus;

import fr.dofsekai.hippoplatimus.managers.CommandManager;
import fr.dofsekai.hippoplatimus.managers.ProfileManager;
import fr.dofsekai.hippoplatimus.managers.ConfigManager;
import fr.dofsekai.hippoplatimus.managers.TeamManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Hippoplatimus extends JavaPlugin {
    private static Hippoplatimus instance;
    private TeamManager teamManager;
    private ProfileManager profileManager;

    @Override
    public void onEnable() {
        instance = this;

        if (this.getDataFolder().mkdir()) {
            getLogger().info("The Hippoplatimus folder has been created.");
        }

        saveDefaultConfig();
        reloadConfig();

        new ConfigManager().registerConfigs();
        new CommandManager().registerCommands();

        teamManager = new TeamManager();
        profileManager = new ProfileManager();
        profileManager.registerEvents();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static Hippoplatimus getInstance() {
        return instance;
    }

    public TeamManager getTeamManager() {
        return teamManager;
    }

    public ProfileManager getProfileManager() {
        return profileManager;
    }
}
