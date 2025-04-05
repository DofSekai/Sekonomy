package fr.dofsekai.hippoplatimus.commands;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.models.Team;
import fr.dofsekai.hippoplatimus.utils.CommandConfigUtil;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TeamCommand extends CustomCommand {
    private final Hippoplatimus plugin = Hippoplatimus.getInstance();

    public TeamCommand() {
        super(
                CommandConfigUtil.getString("teams", "name"),
                CommandConfigUtil.getString("teams", "description"),
                CommandConfigUtil.getString("teams", "usage"),
                CommandConfigUtil.getString("teams", "permission")
        );
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player player) {
            Team team = plugin.getTeamManager().getTeam(player.getUniqueId());

            if (args.length == 0) {
                player.sendMessage(ChatColor.YELLOW + "Usage: /teams <sethome | home>");
            } else if (args[0].equalsIgnoreCase("sethome")) {

                team.setHome(player.getLocation());
                plugin.getTeamManager().save(team);
            } else if (args[0].equalsIgnoreCase("home")) {

                player.teleport(team.getHome());
            }
        }

        return true;
    }
}
