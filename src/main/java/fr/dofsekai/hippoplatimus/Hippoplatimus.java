package fr.dofsekai.hippoplatimus;

import fr.dofsekai.hippoplatimus.services.CommandService;
import fr.dofsekai.hippoplatimus.services.ConfigService;
import fr.dofsekai.hippoplatimus.teams.TeamManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Hippoplatimus extends JavaPlugin {
    private static Hippoplatimus instance;
    private TeamManager teamManager;

    @Override
    public void onEnable() {
        instance = this;

        if (this.getDataFolder().mkdir()) {
            getLogger().info("The Hippoplatimus folder has been created.");
        }

        this.saveDefaultConfig();
        this.reloadConfig();

        CommandService commandService = new CommandService();
        commandService.registerCommands();

        ConfigService configService = new ConfigService();
        configService.registerConfigs();

        this.teamManager = new TeamManager();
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
}
