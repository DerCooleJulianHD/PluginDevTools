package net.server.lib.plugindevtools.scoreboard.entry;

import org.bukkit.ChatColor;
import org.jspecify.annotations.NonNull;

public enum EntryName {
    ENTRY_0(0, ChatColor.ITALIC.toString()),
    ENTRY_1(1, ChatColor.STRIKETHROUGH.toString()),
    ENTRY_2(2, ChatColor.RED.toString()),
    ENTRY_3(3, ChatColor.BOLD.toString()),
    ENTRY_4(4, ChatColor.YELLOW.toString()),
    ENTRY_5(5, ChatColor.DARK_GRAY.toString()),
    ENTRY_6(6, ChatColor.BLUE.toString()),
    ENTRY_7(7, ChatColor.UNDERLINE.toString()),
    ENTRY_8(8, ChatColor.RESET.toString()),
    ENTRY_9(9, ChatColor.AQUA.toString()),
    ENTRY_10(10, ChatColor.GREEN.toString()),
    ENTRY_11(11, ChatColor.GOLD.toString()),
    ENTRY_12(12, ChatColor.BLACK.toString()),
    ENTRY_13(13, ChatColor.DARK_PURPLE.toString()),
    ENTRY_14(14, ChatColor.WHITE.toString()),
    ENTRY_15(15, ChatColor.DARK_BLUE.toString());

    private final int entry;
    private final @NonNull String entryName;

    EntryName(final int entry, final @NonNull String entryName) {
        this.entry = entry;
        this.entryName = entryName;
    }

    public final int getEntry() {
        return entry;
    }

    public final @NonNull String getEntryName() {
        return entryName;
    }
}
