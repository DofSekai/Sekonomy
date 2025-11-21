package fr.dofsekai.sekonomy.models;

import org.bukkit.Location;
import org.bukkit.OfflinePlayer;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private final String name;
    private final OfflinePlayer leader;
    private Location home;
    private final List<OfflinePlayer> members;

    public Team(final String name, final OfflinePlayer leader) {
        this.name = name;
        this.leader = leader;
        this.home = null;
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public OfflinePlayer getLeader() {
        return leader;
    }

    public List<OfflinePlayer> getMembers() {
        return members;
    }

    public Location getHome() {
        return home;
    }

    public void setHome(Location home) {
        this.home = home;
    }

    public void addMember(final OfflinePlayer member) {
        members.add(member);
    }
}
