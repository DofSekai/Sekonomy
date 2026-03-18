package fr.dofsekai.sekonomy.commands;

import fr.dofsekai.sekonomy.Sekonomy;
import fr.dofsekai.sekonomy.managers.TeamManager;
import fr.dofsekai.sekonomy.models.Team;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.NotNull;

public class TeamCommand implements CommandExecutor {
    private final Sekonomy plugin;
    private final TeamManager teamManager;

    public TeamCommand() {
        plugin = Sekonomy.get();
        teamManager = TeamManager.get();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player player) {
            Team team = teamManager.getTeam(player);

            if (team.getLeader().equals(player)) {
                if (args.length == 0) {
                    player.sendMessage(ChatColor.RED + "Usage: /teams <sethome | delhome | home>");
                } else if (args[0].equalsIgnoreCase("sethome")) {
                    if (!teamManager.isSetHomeEnabled()) {
                        player.sendMessage(ChatColor.RED + "This command is disabled.");
                        return true;
                    }
                    if (team.getHome() == null) {
                        teamManager.setHome(player.getLocation(), team);
                        player.sendMessage(ChatColor.GREEN + "Your home has been defined.");
                    } else {
                        player.sendMessage(ChatColor.RED + "Your home is already defined.");
                    }
                } else if (args[0].equalsIgnoreCase("delhome")) {
                    if (!teamManager.isDelHomeEnabled()) {
                        player.sendMessage(ChatColor.RED + "This command is disabled.");
                        return true;
                    }
                    if (team.getHome() != null) {
                        teamManager.deleteHome(team);
                        player.sendMessage(ChatColor.GREEN + "Your home has been deleted.");
                    } else {
                        player.sendMessage(ChatColor.RED + "No home has been defined.");
                    }
                } else home(args, player, team);
            } else if (args.length == 0) {
                player.sendMessage(ChatColor.RED + "Usage: /teams home");
            } else home(args, player, team);
        }

        return true;
    }

    private void home(@NotNull String[] args, Player player, Team team) {
        if (args[0].equalsIgnoreCase("home")) {
            if (!teamManager.isHomeEnabled()) {
                player.sendMessage(ChatColor.RED + "This command is disabled.");
                return;
            }
            
            if (team.getHome() != null) {
                Location initialLocation = player.getLocation().clone();
                final int[] countdown = {5};

                player.sendMessage(ChatColor.GOLD + "Teleportation in " + countdown[0] + ", don't move!");

                new BukkitRunnable() {
                    @Override
                    public void run() {
                        if (player.getLocation().distance(initialLocation) > 0.1) {
                            player.sendMessage(ChatColor.RED + "Teleportation canceled, you moved.");
                            this.cancel();
                            return;
                        }

                        if (countdown[0] <= 1) {
                            player.teleport(team.getHome());
                            player.sendMessage(ChatColor.GREEN + "You've been teleported.");
                            this.cancel();
                            return;
                        }

                        countdown[0]--;
                        player.sendMessage(ChatColor.GOLD + "Teleportation in " + countdown[0]);
                    }
                }.runTaskTimer(plugin, 20L, 20L);
            } else {
                player.sendMessage(ChatColor.RED + "No home has been defined.");
            }
        }
    }
}
