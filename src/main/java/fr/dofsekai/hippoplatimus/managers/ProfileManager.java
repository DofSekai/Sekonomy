package fr.dofsekai.hippoplatimus.managers;

import fr.dofsekai.hippoplatimus.Hippoplatimus;
import fr.dofsekai.hippoplatimus.events.listeners.ProfileListener;
import fr.dofsekai.hippoplatimus.models.Profile;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ProfileManager {
    private final Hippoplatimus plugin;
    private final File profileFile;
    private final FileConfiguration profileConfig;
    private final Map<UUID, Profile> profiles;

    public ProfileManager() {
        this.plugin = Hippoplatimus.getInstance();
        this.profileFile = new File(plugin.getDataFolder(), "profiles.yml");
        this.profileConfig = YamlConfiguration.loadConfiguration(profileFile);
        this.profiles = new HashMap<>();
        this.loadProfiles();
    }

    private void loadProfiles() {
        ConfigurationSection profilesSection = this.profileConfig.getConfigurationSection("profiles");
        if (profilesSection == null) {
            plugin.getLogger().warning("No profiles defined in profiles.yml!");
            return;
        }

        for (String profileId: profilesSection.getKeys(false)) {
            UUID uuid = UUID.fromString(profileId);
            ConfigurationSection profileData = profilesSection.getConfigurationSection(profileId);
            if (profileData == null) {
                plugin.getLogger().warning("Profile " + profileId + " not found in profiles.yml!");
                return;
            }

            String name = profileData.getString("name");
            if (name == null) {
                plugin.getLogger().warning("Profile " + profileId + " name not found in profiles.yml!");
                return;
            }

            int money = profileData.getInt("money");

            Profile profile = new Profile(uuid, name);
            profile.setMoney(money);

            this.profiles.put(uuid, profile);
        }

        plugin.getLogger().info("Profiles successfully loaded from profiles.yml!");
    }

    public Profile getProfile(UUID uuid) {
        return profiles.get(uuid);
    }

    public Map<UUID, Profile> getProfiles() {
        return profiles;
    }

    public void registerEvents() {
        plugin.getServer().getPluginManager().registerEvents(new ProfileListener(), plugin);
    }

    public void save(Profile profile) {
        try {
            profiles.put(profile.getUuid(), profile);
            profileConfig.set("profiles." + profile.getUuid().toString() + ".name", profile.getName());
            profileConfig.set("profiles." + profile.getUuid().toString() + ".money", profile.getMoney());
            profileConfig.save(profileFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save profile " + profile.getUuid().toString() + "!");
        }
    }
}
