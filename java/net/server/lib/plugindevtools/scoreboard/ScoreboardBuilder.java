package net.server.lib.plugindevtools.scoreboard;

import com.google.common.base.Preconditions;
import net.server.lib.plugindevtools.color.NamedTextColor;
import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ScoreboardBuilder {
    private final @NonNull ServerPlugin plugin;

    private final Scoreboard scoreboard;
    private final Map<String, Objective> objectives = new HashMap<>();

    public ScoreboardBuilder(final @NonNull ServerPlugin plugin, final @NonNull String title) {
        this.plugin = plugin;
        final ScoreboardManager sm = Objects.requireNonNull(Bukkit.getScoreboardManager());
        this.scoreboard = sm.getNewScoreboard();

        final Objective main = addObjective("main");
        main.setDisplaySlot(DisplaySlot.SIDEBAR);
        main.setDisplayName(title);
    }

    public final @NonNull Objective addObjective(final @NonNull String name) {
        if (scoreboard == null)
            return null;

        Objective objective = getObjective(name);
        if (objective != null)
            objective.unregister();

        objective = scoreboard.registerNewObjective(name, Criteria.DUMMY, /* title */ name);
        return objective;
    }

    public final void setDisplaySlot(final @NonNull String name, final DisplaySlot slot) {
        final Objective objective = getObjective(name);
        if (objective != null)
            objective.setDisplaySlot(slot);
    }

    public final void setDisplaySlot(final DisplaySlot slot) {
        setDisplaySlot("main", slot);
    }

    public final void setScore(final int entry, final @NonNull String prefix, final @NonNull String content) {
        setScoreContent(entry, prefix, content);

        final Score score = getScore(entry);
        if (score == null)
            return;

        if (score.isScoreSet())
            return;

        score.setScore(entry);
    }

    public void removeScore(final int entry) {
        Preconditions.checkArgument(entry > 0, "entry must be higher than 0");

        final EntryName name = getEntryName(entry);
        if (name == null)
            return;

        getEntryTeam(name).unregister();

        final Score score = getScore(entry);
        if (score == null)
            return;

        if (!score.isScoreSet())
            return;

        resetScore(entry);
    }

    public final @Nullable Score getScore(final int entry) {
        final EntryName name = getEntryName(entry);
        final Objective objective = getMainObjective();
        if (name == null)
            return null;

        return objective.getScore(name.getEntryName());
    }

    public final void resetScore(final int entry) {
        final EntryName name = getEntryName(entry);
        if (name != null)
            scoreboard.resetScores(name.getEntryName());
    }

    public final @Nullable String getScoreContent(final int entry) {
        final EntryName name = getEntryName(entry);
        if (name == null)
            return null;

        final Team entryTeam = getEntryTeam(name);
        final String prefix = entryTeam.getPrefix().replace(":", "");
        final String content = entryTeam.getSuffix();

        return prefix + content;
    }

    public final void setScoreContent(final int entry, final @NonNull String prefix, final @NonNull String content) {
        Preconditions.checkArgument(entry > 0, "entry must be higher than 0");

        final EntryName name = getEntryName(entry);
        if (name == null)
            return;

        final Team entryTeam = getEntryTeam(name);
        entryTeam.setPrefix(prefix + NamedTextColor.DARK_GRAY + ":");
        entryTeam.setSuffix(content);
    }

    public final void setTitle(final @NonNull String title) {
        setTitle("main", title);
    }

    public final void setTitle(final @NonNull String name, final @NonNull String title) {
        final Objective objective = getObjective(name);
        if (objective != null)
            objective.setDisplayName(title);
    }

    public final void setFooter(final @NonNull String footer) {
        setFooter("main", footer);
    }

    public final void setFooter(final @NonNull String name, @NonNull String footer) {
        int length = footer.length();

        footer = " ".repeat(length / 2).concat(footer);
        final Objective objective = getObjective(name);
        if (objective != null)
            objective.getScore(footer).setScore(0);
    }

    public final void setScoreboard(final @NonNull Player player) {
        player.setScoreboard(scoreboard);
    }

    @Nullable
    public final Objective getObjective(final @NonNull String name) {
        return objectives.get(name);
    }

    public @NonNull Objective getMainObjective() {
        return Objects.requireNonNull(getObjective("main"), "Scoreboard hasn't set any (default) Objective.");
    }

    public final Scoreboard build() {
        return scoreboard;
    }

    @NonNull
    private Team getEntryTeam(final @NonNull EntryName name) {
        Team team = scoreboard.getEntryTeam(name.getEntryName());
        if (team != null) {
            return team;
        }

        team = scoreboard.registerNewTeam(name.name());
        team.addEntry(name.getEntryName());

        return team;
    }

    @Nullable
    public EntryName getEntryName(final int entry) {
        for (final EntryName name : EntryName.values()) {
            if (entry == name.getEntry()) {
                return name;
            }
        }

        return null;
    }

    public @NonNull ServerPlugin getPlugin() {
        return plugin;
    }

    public Map<String, Objective> getObjectives() {
        return objectives;
    }
}
