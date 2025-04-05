package fr.dofsekai.hippoplatimus.utils;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import org.bukkit.configuration.file.FileConfiguration;

public class CommandConfigUtil {

    private static FileConfiguration getConfig() {
        return Hippoplatimus.getInstance().getConfig();
    }

    public static String getString(String command, String path) {
        return getConfig().getString("commands." + command + "." + path);
    }
}
