package sh.aki.servertransfer.command;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import sh.aki.servertransfer.config.PluginConfig;
import sh.aki.servertransfer.net.ServerAddress;

/** Command names and server IDs share a namespace, including for tab completion. */
final class ServerArguments {
    static final List<String> PLAYER_SUBS = List.of("help", "list");
    static final List<String> ADMIN_SUBS = List.of("send", "add", "remove", "edit", "reload");
    private static final Pattern ID = Pattern.compile("[a-z0-9_-]{1,32}");

    private ServerArguments() {}

    sealed interface Add permits Target, Error {}
    record Target(String id, String address, boolean loopback, int slot) implements Add {}
    record Error(String key, String... args) implements Add {}

    static Add parseAdd(String[] args) {
        if (args.length < 3) return new Error("usage.add");
        String id = args[1].toLowerCase(Locale.ROOT);
        if (!ID.matcher(id).matches() || PLAYER_SUBS.contains(id) || ADMIN_SUBS.contains(id))
            return new Error("add.bad-id", id);
        ServerAddress address;
        try {
            address = ServerAddress.parse(args[2]);
        } catch (IllegalArgumentException e) {
            return new Error("add.bad-address", args[2], e.getMessage());
        }
        int slot = -1;
        if (args.length >= 4) {
            slot = number(args[3]);
            if (slot < 0 || slot >= PluginConfig.MAX_ROWS * 9) return new Error("add.bad-slot", args[3]);
        }
        return new Target(id, args[2], address.isLoopback(), slot);
    }

    static int number(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
