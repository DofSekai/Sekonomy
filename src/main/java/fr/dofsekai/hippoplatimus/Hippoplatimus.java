package fr.dofsekai.hippoplatimus;

import fr.dofsekai.hippoplatimus.managers.*;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class Hippoplatimus extends JavaPlugin {
    private static Hippoplatimus instance;
    private LuckPerms luckPerms;
    private CommandManager commandManager;
    private TeamManager teamManager;
    private ProfileManager profileManager;
    private LuckPermsManager luckPermsManager;

    @Override
    public void onEnable() {
        instance = this;

        if (getServer().getPluginManager().getPlugin("LuckPerms") != null) {
            luckPerms = LuckPermsProvider.get();
            luckPermsManager = new LuckPermsManager(this);
        }

        if (getDataFolder().mkdir()) {
            getLogger().info("The Hippoplatimus folder has been created.");
        }

        ConfigManager configManager = new ConfigManager(this);
        configManager.loadConfigs();

        commandManager = new CommandManager(this);
        commandManager.loadCommands();

        teamManager = new TeamManager(this);

        profileManager = new ProfileManager(this);
        profileManager.registerEvents();
    }

    @Override
    public void onDisable() {
        commandManager.unloadCommands();
        instance = null;
    }

    public static Hippoplatimus getInstance() {
        return instance;
    }

    public LuckPerms getLuckPerms() {
        return luckPerms;
    }

    public TeamManager getTeamManager() {
        return teamManager;
    }

    public ProfileManager getProfileManager() {
        return profileManager;
    }

    public LuckPermsManager getLuckPermsManager() {
        return luckPermsManager;
    }
}
