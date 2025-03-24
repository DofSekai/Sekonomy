package fr.dofsekai.hippoplatimus.commands;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.models.Team;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TeamCommand extends DynamicCommand {
    private final Hippoplatimus plugin;

    public TeamCommand(FileConfiguration config) {
        super("teams", config);
        this.plugin = Hippoplatimus.getInstance();
    }

    @Override
    public boolean onCommandExecute(@NotNull CommandSender commandSender, @NotNull String[] args) {
        if (commandSender instanceof Player player) {
            System.out.println("tata");
            if (player.hasPermission("hippoplatimus.teams")) {
                System.out.println("ahahahah");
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
