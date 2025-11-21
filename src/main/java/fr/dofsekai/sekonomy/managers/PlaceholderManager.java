package fr.dofsekai.sekonomy.managers;

import fr.dofsekai.sekonomy.placeholders.TeamPlaceholderExpansion;

public class PlaceholderManager {
    private static PlaceholderManager instance;

    public static PlaceholderManager get() {
        if (instance == null) instance = new PlaceholderManager();
        return instance;
    }

    public void registerPlaceholders() {
        new TeamPlaceholderExpansion().register();
    }
}
