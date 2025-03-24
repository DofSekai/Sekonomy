package fr.dofsekai.hippoplatimus.events.listeners;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.managers.ProfileManager;
import fr.dofsekai.hippoplatimus.models.Profile;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class ProfileListener implements Listener {
    private final ProfileManager profileManager;

    public ProfileListener() {
        profileManager = Hippoplatimus.getInstance().getProfileManager();
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Profile profile = profileManager.getProfile(player.getUniqueId());

        if (profile == null) {
            Profile newProfile = new Profile(player.getUniqueId(), player.getName());
            profileManager.save(newProfile);
        }
    }
}
