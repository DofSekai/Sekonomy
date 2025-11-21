package fr.dofsekai.sekonomy.managers;

import fr.dofsekai.sekonomy.Sekonomy;

public class PluginManager {
    private static PluginManager instance;
    private final Sekonomy plugin;

    private PluginManager() {
        this.plugin = Sekonomy.get();
    }

    public static PluginManager get() {
        if (instance == null) instance = new PluginManager();
        return instance;
    }

    public void checkPlugins() {
        /*for (int i = 0; i < plugin.getServer().getPluginManager().getPlugins().length; i++) {
            System.out.println(plugin.getServer().getPluginManager().getPlugins()[i].getName());
        }*/

        if (plugin.getServer().getPluginManager().getPlugin("LuckPerms") == null) {
            plugin.getLogger().severe("LuckPerms is not installed! The plugin cannot work.");
            plugin.onDisable();
        }

        if (plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") == null) {
            plugin.getLogger().severe("PlaceholderAPI is not installed! The plugin cannot work.");
            plugin.onDisable();
        }

        if (plugin.getServer().getPluginManager().getPlugin("XConomy") == null) {
            plugin.getLogger().severe("XConomy is not installed! The plugin cannot work.");
            plugin.onDisable();
        }
    }
}
