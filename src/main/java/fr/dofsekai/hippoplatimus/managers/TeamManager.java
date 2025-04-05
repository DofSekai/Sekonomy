package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.models.Team;
import fr.dofsekai.hippoplatimus.utils.MojandUUIDFetcher;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TeamManager {
    private final Hippoplatimus plugin;
    private final File teamFile;
    private final FileConfiguration teamConfig;
    private final Map<String, Team> teams;

    public TeamManager(Hippoplatimus plugin) {
        this.plugin = plugin;
        teamFile = new File(plugin.getDataFolder(), "teams.yml");
        teamConfig = YamlConfiguration.loadConfiguration(teamFile);
        teams = new HashMap<>();
        loadTeams();
    }

    private void loadTeams() {
        ConfigurationSection teamsSection;

        try {
            teamsSection = teamConfig.getConfigurationSection("teams");
            if (teamsSection == null) {
                plugin.getLogger().warning("No teams defined in teams.yml!");
                return;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        for (String teamName: teamsSection.getKeys(false)) {
            ConfigurationSection teamData = teamsSection.getConfigurationSection(teamName);
            if (teamData == null) {
                plugin.getLogger().warning("Team " + teamName + " not found in teams.yml!");
                continue;
            }

            String leaderString = teamData.getString("leader");
            if (leaderString == null) {
                plugin.getLogger().warning("Team " + teamName + " leader not found in teams.yml!");
                continue;
            }

            UUID leader = MojandUUIDFetcher.getUUIDFromName(leaderString);
            double x = teamData.getDouble("home.x");
            double y = teamData.getDouble("home.y");
            double z = teamData.getDouble("home.z");
            float pitch = (float) teamData.getDouble("home.pitch");
            float yaw  = (float) teamData.getDouble("home.yaw");
            List<String> members = teamData.getStringList("members");
            if (members.isEmpty()) {
                plugin.getLogger().warning("Team " + teamName + " members not found in teams.yml!");
                continue;
            }

            Team team = new Team(teamName, leader);
            team.setHome(new Location(Bukkit.getWorld("world"), x, y, z, pitch, yaw));
            members.forEach(member -> {
                team.addMember(MojandUUIDFetcher.getUUIDFromName(member));
                plugin.getLuckPermsManager().addPermission(MojandUUIDFetcher.getUUIDFromName(member), "hippoplatimus.teams");
            });

            teams.put(teamName, team);
            plugin.getLuckPermsManager().addPermission(leader, "hippoplatimus.teams.leader");
        }

        plugin.getLogger().info("Teams successfully loaded from teams.yml!");
    }

    public Team getTeam(String name) {
        return teams.get(name);
    }

    public Map<String, Team> getTeams() {
        return teams;
    }

    public void save(Team team) {
        try {
            teams.put(team.getName(), team);
            teamConfig.set("teams." + team.getName() + ".home.x", team.getHome().getX());
            teamConfig.set("teams." + team.getName() + ".home.y", team.getHome().getY());
            teamConfig.set("teams." + team.getName() + ".home.z", team.getHome().getZ());
            teamConfig.set("teams." + team.getName() + ".home.pitch", team.getHome().getPitch());
            teamConfig.set("teams." + team.getName() + ".home.yaw", team.getHome().getYaw());
            teamConfig.save(teamFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save team " + team.getName() + "!");
        }
    }

    public Team getTeam(UUID uuid) {
        return teams.values().stream()
                .filter(team -> team.getMembers().contains(uuid))
                .findAny()
                .orElse(null);
    }
}
