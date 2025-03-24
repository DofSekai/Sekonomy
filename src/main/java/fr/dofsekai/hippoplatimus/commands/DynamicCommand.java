package fr.dofsekai.hippoplatimus.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class DynamicCommand extends Command {

    public DynamicCommand(@NotNull String name, FileConfiguration config) {
        super(name);
        setDescription(Objects.requireNonNull(config.getString("commands." + name + ".description")));
        setUsage(Objects.requireNonNull(config.getString("commands." + name + ".usage")));
        setPermission(config.getString("commands." + name + ".permission"));
    }

    @Override
    public boolean execute(@NotNull CommandSender commandSender, @NotNull String s, @NotNull String[] args) {
        return onCommandExecute(commandSender, args);
    }

    protected boolean onCommandExecute(@NotNull CommandSender commandSender, @NotNull String[] args) {
        System.out.println("toto");
        return true;
    }
}
