package net.server.lib.plugindevtools.scoreboard;

import net.server.lib.plugindevtools.scoreboard.entry.EntryName;
import net.server.lib.plugindevtools.scoreboard.score.Score;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ScoreboardBuilder {
    public static final Map<Integer, net.server.lib.plugindevtools.scoreboard.score.Score> scores = new HashMap<>();

    private final Scoreboard scoreboard;
    public ScoreboardBuilder(final boolean replace, final @NonNull String title) {
        final ScoreboardManager sm = Objects.requireNonNull(Bukkit.getScoreboardManager());
        this.scoreboard = sm.getNewScoreboard();

        if (getMain() != null && replace) {
            getMain().unregister();
        } else {
            scoreboard.registerNewObjective("main", Criteria.DUMMY, title);
        }
    }

    public final void setDisplaySlot(final DisplaySlot slot) {
        getMain().setDisplaySlot(slot);
    }

    public final void setScore(final @NonNull String content, final int id) {
        if (id == 0) {
            setFooter(content);
            return;
        }

        if (scores.containsKey(id))
            return;

        final Score score = new Score(this, id);
        score.setString(content);
        scores.put(id, score);

        final EntryName name = Objects.requireNonNull(score.getEntryName());
        if (!getMain().getScore(name.getEntryName()).isScoreSet())
            getMain().getScore(name.getEntryName()).setScore(id);
    }

    public final void deleteScore(final int id) {
        if (!scores.containsKey(id))
            return;

        final Score score = getScore(id);
        if (score == null)
            return;

        final EntryName name = Objects.requireNonNull(score.getEntryName());
        if (getMain().getScore(name.getEntryName()).isScoreSet()) {
            scoreboard.resetScores(name.getEntryName());
        }

        scores.remove(id);
    }

    public final void setContent(final int id, final @NonNull String content) {
        final Score score = getScore(id);
        if (score == null)
            return;

        score.setString(content);
    }

    public final void setTitle(final @NonNull String title) {
        setTitle(getMain(), title);
    }

    public final void setTitle(final @NonNull Objective obj, final @NonNull String title) {
        obj.setDisplayName(title);
    }

    public final void setFooter(final @NonNull String footer) {
        setFooter(getMain(), footer);
    }

    public final void setFooter(final @NonNull Objective obj, @NonNull String footer) {
        int length = footer.length();
        footer = " ".repeat(length / 2).concat(footer);
        obj.getScore(footer).setScore(0);
    }

    public final @Nullable Score getScore(final int id) {
        return scores.get(id);
    }

    public final void setPlaceholder(final @NonNull String regex, final String replacement) {
        if (replacement == null)
            return;

        for (final Score score : scores.values()) {
            String content = score.getString();
            if (content == null)
                continue;

            if (!content.contains(regex))
                continue;

            score.setString(content.replaceAll(regex, replacement));
        }
    }

    public final void setScoreboard(final @NonNull Player player) {
        player.setScoreboard(scoreboard);
    }

    public final Scoreboard build() {
        return scoreboard;
    }

    public final Objective getMain() {
        return scoreboard.getObjective("main");
    }

    public final @NonNull Objective createNewObjective(final @NonNull String id, final @NonNull DisplaySlot slot, final @NonNull String title, final boolean replace) {
        if (scoreboard.getObjective(id) != null) {
            final Objective target = Objects.requireNonNull(scoreboard.getObjective(id));
            if (replace)
                target.unregister();

            return target;
        }

        final Objective newObj = scoreboard.registerNewObjective(id, Criteria.DUMMY, title);
        newObj.setDisplaySlot(slot);
        return newObj;
    }

    @Nullable
    public final Objective getMain(final @NonNull String id) {
        return scoreboard.getObjective(id);
    }
}
