package fr.dofsekai.hippoplatimus.models;

import org.bukkit.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Team {
    private final String name;
    private final UUID leader;
    private Location home;
    private final List<UUID> members;

    public Team(final String name, final UUID leader) {
        this.name = name;
        this.leader = leader;
        this.home = null;
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public UUID getLeader() {
        return leader;
    }

    public List<UUID> getMembers() {
        return members;
    }

    public Location getHome() {
        return home;
    }

    public void setHome(Location home) {
        this.home = home;
    }

    public void addMember(final UUID uuid) {
        members.add(uuid);
    }

    public void removeMember(final UUID uuid) {
        members.remove(uuid);
    }
}
