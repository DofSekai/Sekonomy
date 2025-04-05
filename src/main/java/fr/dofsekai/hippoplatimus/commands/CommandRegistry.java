package fr.dofsekai.hippoplatimus.commands;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class CommandRegistry {
    private static final Map<String, Supplier<CustomCommand>> COMMANDS = new HashMap<>();

    static {
        register("teams", TeamCommand::new);
    }

    public static void register(String name, Supplier<CustomCommand> commandSupplier) {
        COMMANDS.put(name.toLowerCase(), commandSupplier);
    }

    public static CustomCommand createCommand(String name) {
        Supplier<CustomCommand> supplier = COMMANDS.get(name.toLowerCase());
        return (supplier != null) ? supplier.get() : null;
    }
}
