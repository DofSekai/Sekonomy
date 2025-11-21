package fr.dofsekai.sekonomy.listeners;

import fr.dofsekai.sekonomy.managers.LuckPermsManager;
import fr.dofsekai.sekonomy.managers.TeamManager;
import fr.dofsekai.sekonomy.models.Team;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class ProfileListener implements Listener {
    private final LuckPermsManager luckPermsManager;

    public ProfileListener() {
        this.luckPermsManager = LuckPermsManager.get();
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Team team = TeamManager.get().getTeam(player);

        if (!luckPermsManager.isInGroup(player.getUniqueId(), team.getName())) luckPermsManager.addToGroup(player.getUniqueId(), team.getName());
    }
}
