package fr.dofsekai.hippoplatimus.teams.commands;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.teams.classes.Team;
import org.bukkit.command.CommandSender;
import org.bukkit.command.defaults.BukkitCommand;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TeamCommand extends BukkitCommand {
    private final Hippoplatimus plugin;

    public TeamCommand(String name, String description, String usage, String permission) {
        super(name);
        this.plugin = Hippoplatimus.getInstance();
        this.setDescription(description);
        this.setUsage(usage);
        this.setPermission(permission);
    }

    @Override
    public boolean execute(@NotNull CommandSender commandSender, @NotNull String s, @NotNull String[] args) {
        if (commandSender instanceof Player player) {
            if (player.hasPermission("hippoplatimus.teams")) {
                if (args[0].equalsIgnoreCase("list")) {
                    for (Team team: plugin.getTeamManager().getTeams().values()) {
                        player.sendMessage(team.getName());
                    }
                }
            }
        }

        return false;
    }
}
