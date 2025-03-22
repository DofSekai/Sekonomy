package fr.dofsekai.hippoplatimus.teams.classes;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Team {
    private final UUID uuid;
    private final String name;
    private final UUID leader;
    private final List<UUID> members;

    public Team(final UUID uuid, final String name, final UUID leader) {
        this.uuid = uuid;
        this.name = name;
        this.leader = leader;
        members = new ArrayList<>();
    }

    public UUID getUniqueId() {
        return uuid;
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

    public void addMember(final UUID uuid) {
        members.add(uuid);
    }

    public void removeMember(final UUID uuid) {
        members.remove(uuid);
    }
}
