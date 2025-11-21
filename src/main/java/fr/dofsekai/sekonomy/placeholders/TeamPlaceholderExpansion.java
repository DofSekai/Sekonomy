package fr.dofsekai.sekonomy.placeholders;

import fr.dofsekai.sekonomy.managers.TeamManager;
import fr.dofsekai.sekonomy.models.Team;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class TeamPlaceholderExpansion extends PlaceholderExpansion {
    private final TeamManager teamManager;

    public TeamPlaceholderExpansion() {
        teamManager = TeamManager.get();
    }

    @Override
    public @NotNull String getIdentifier() {
        return "sekonomy";
    }

    @Override
    public @NotNull String getAuthor() {
        return "DofSekai";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, String placeholder) {
        if (placeholder.startsWith("top_team_")) { // %sekonomy_top_team_1%
            int position = Integer.parseInt(placeholder.substring(9));
            List<Team> topTeams = teamManager.getTopTeams(position);

            if (position > 0 && topTeams.size() >= position) {
                Team team = topTeams.get(position - 1);
                if (team != null) return team.getName();
            }

            return "NO DATA";
        }

        if (placeholder.startsWith("top_teammoney_")) {
            int position = Integer.parseInt(placeholder.substring(14));
            List<Team> topTeams = teamManager.getTopTeams(position);

            if (position > 0 && topTeams.size() >= position) {
                Team team = topTeams.get(position - 1);
                if (team != null) return String.valueOf(teamManager.getTeamMoney(team));
            }

            return "NO DATA";
        }

        if (placeholder.startsWith("teammoney_")) {
            String teamName = placeholder.substring(10);
            Team team = teamManager.getTeam(teamName);
            if (team != null) return String.valueOf(teamManager.getTeamMoney(team));

            return "NO DATA";
        }

        return "NO PLACEHOLDER";
    }
}
