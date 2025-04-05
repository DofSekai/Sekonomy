package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.Node;

import java.util.UUID;

public class LuckPermsManager {
    private final Hippoplatimus plugin;

    public LuckPermsManager(Hippoplatimus plugin) {
        this.plugin = plugin;
    }

    public void addPermission(UUID uuid, String permission) {
        User user = plugin.getLuckPerms().getUserManager().getUser(uuid);
        if (user == null) return;

        Node node = Node.builder(permission).build();
        user.data().add(node);

        plugin.getLuckPerms().getUserManager().saveUser(user);
    }

    public void addToGroup(UUID uuid, String group) {
        User user = plugin.getLuckPerms().getUserManager().getUser(uuid);
        if (user == null) return;

        Node node = Node.builder(group).build();
        user.data().add(node);

        plugin.getLuckPerms().getUserManager().saveUser(user);
    }
}
