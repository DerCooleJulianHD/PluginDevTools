package net.server.lib.plugindevtools.scoreboard.score;

import net.server.lib.plugindevtools.scoreboard.ScoreboardBuilder;
import net.server.lib.plugindevtools.scoreboard.entry.EntryName;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public record Score(@NonNull ScoreboardBuilder pluginScoreboard, int id) {
    @Nullable
    public String getString() {
        final EntryName name = getEntryName();
        if (name != null) {
            final Team team = getEntryTeam(name);
            if (team != null) {
                return team.getPrefix();
            }
        }

        return null;
    }

    public void setString(final @NonNull String s) {
        final EntryName name = getEntryName();
        if (name != null) {
            final Team team = getEntryTeam(name);
            if (team == null) {
                return;
            }

            team.setPrefix(s);
        }
    }

    @Nullable
    private Team getEntryTeam(final EntryName name) {
        if (name == null) {
            return null;
        }

        final Scoreboard scoreboard = pluginScoreboard.build();
        Team team = scoreboard.getEntryTeam(name.getEntryName());
        if (team != null) {
            return team;
        }

        team = scoreboard.registerNewTeam(name.name());
        team.addEntry(name.getEntryName());

        return team;
    }

    @Nullable
    public EntryName getEntryName() {
        for (final EntryName name : EntryName.values()) {
            if (id == name.getEntry()) {
                return name;
            }
        }

        return null;
    }
}
