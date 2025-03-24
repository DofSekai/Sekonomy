package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.models.Team;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TeamManager {
    private final Hippoplatimus plugin;
    private final FileConfiguration teamConfig;
    private final Map<UUID, Team> teams;

    public TeamManager() {
        this.plugin = Hippoplatimus.getInstance();
        this.teamConfig = YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder(), "teams.yml"));
        this.teams = new HashMap<>();
        this.loadTeams();
    }

    private void loadTeams() {
        ConfigurationSection teamsSection = null;
        try {
            teamsSection = this.teamConfig.getConfigurationSection("teams");
            if (teamsSection == null) {
                plugin.getLogger().warning("No teams defined in teams.yml!");
                return;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        for (String teamId: teamsSection.getKeys(false)) {
            UUID uuid = UUID.fromString(teamId);
            ConfigurationSection teamData = teamsSection.getConfigurationSection(teamId);
            if (teamData == null) {
                plugin.getLogger().warning("Team " + teamId + " not found in teams.yml!");
                return;
            }

            String name = teamData.getString("name");
            if (name == null) {
                plugin.getLogger().warning("Team " + teamId + " name not found in teams.yml!");
                return;
            }

            String leaderString = teamData.getString("leader");
            if (leaderString == null) {
                plugin.getLogger().warning("Team " + teamId + " leader not found in teams.yml!");
                return;
            }

            UUID leader = UUID.fromString(leaderString);
            List<String> memberStrings = teamData.getStringList("members");
            if (memberStrings.isEmpty()) {
                plugin.getLogger().warning("Team " + teamId + " members not found in teams.yml!");
                return;
            }

            Team team = new Team(uuid, name, leader);

            for (String memberId : memberStrings) {
                team.addMember(UUID.fromString(memberId));
            }

            teams.put(uuid, team);
        }

        plugin.getLogger().info("Teams successfully loaded from teams.yml!");
    }

    public Team getTeam(UUID uuid) {
        return teams.get(uuid);
    }

    public Map<UUID, Team> getTeams() {
        return teams;
    }
}
