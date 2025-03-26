package fr.dofsekai.hippoplatimus.utils;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigUtil {

    private static FileConfiguration getConfig() {
        return Hippoplatimus.getInstance().getConfig();
    }
}
