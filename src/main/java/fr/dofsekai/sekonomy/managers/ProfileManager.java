package fr.dofsekai.sekonomy.managers;

import fr.dofsekai.sekonomy.Sekonomy;
import fr.dofsekai.sekonomy.listeners.ProfileListener;

public class ProfileManager {
    private static ProfileManager instance;
    private final Sekonomy plugin;

    private ProfileManager() {
        this.plugin = Sekonomy.get();
    }

    public static ProfileManager get() {
        if (instance == null) instance = new ProfileManager();
        return instance;
    }

    public void registerEvents() {
        plugin.getServer().getPluginManager().registerEvents(new ProfileListener(), plugin);
    }
}
