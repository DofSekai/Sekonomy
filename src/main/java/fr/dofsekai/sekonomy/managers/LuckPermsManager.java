package fr.dofsekai.sekonomy.managers;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.types.InheritanceNode;

import java.util.UUID;

public class LuckPermsManager {
    private static LuckPermsManager instance;
    private final LuckPerms luckPerms;

    private LuckPermsManager() {
        luckPerms = LuckPermsProvider.get();
    }

    public static LuckPermsManager get() {
        if (instance == null) instance = new LuckPermsManager();
        return instance;
    }

    public void addToGroup(UUID uuid, String group) {
        User user = luckPerms.getUserManager().getUser(uuid);
        if (user == null) return;

        InheritanceNode node = InheritanceNode.builder(group).build();
        user.data().add(node);

        luckPerms.getUserManager().saveUser(user);
    }

    public boolean isInGroup(UUID uuid, String group) {
        User user = luckPerms.getUserManager().getUser(uuid);
        if (user == null) return false;

        return user.getNodes().stream()
                .filter(InheritanceNode.class::isInstance)
                .map(InheritanceNode.class::cast)
                .anyMatch(node -> node.getGroupName().equalsIgnoreCase(group));
    }
}
