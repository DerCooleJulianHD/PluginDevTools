package net.server.lib.plugindevtools.command;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class TabCompletions {
    private TabCompletions() {
    }

    public static List<String> getOfflinePlayers() {
        final OfflinePlayer[] offline = Bukkit.getOfflinePlayers();
        if (offline == null)
            return List.of();

        final List<OfflinePlayer> toList = Arrays.stream(offline).toList();
        final List<String> names = new ArrayList<>();
        toList.forEach(target -> {
            names.add(target.getName());
        });

        return names;
    }

    public static List<String> getOnlinePlayers() {
        final List<String> offline = getOfflinePlayers();
        if (offline.isEmpty())
            return List.of();

        return offline.stream().filter(name -> Bukkit.getOfflinePlayer(name).isOnline())
                .toList();
    }
}
