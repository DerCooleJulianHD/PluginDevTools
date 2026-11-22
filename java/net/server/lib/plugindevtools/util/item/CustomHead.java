package net.server.lib.plugindevtools.util.item;

import net.server.lib.plugindevtools.plugin.Console;
import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.UUID;

public final class CustomHead extends ItemBuilder {
    private final @NonNull PlayerProfile playerProfile;
    private CustomHead(final @NonNull PlayerProfile profile, final @Nullable String displayName) {
        super(Material.PLAYER_HEAD);
        this.playerProfile = profile;
        final SkullMeta meta = (SkullMeta) getItemMeta();

        meta.setOwnerProfile(profile);
        meta.setHideTooltip(true);

        setItemMeta(meta);
        if (displayName != null)
            setDisplayName(displayName);
    }

    public CustomHead(final @NonNull OfflinePlayer player) {
        this(player.getPlayerProfile(), player.getName());
    }

    public CustomHead(final ServerPlugin plugin, final @NonNull String address) {
        final PlayerProfile profile = Bukkit.createPlayerProfile(UUID.randomUUID(), "Custom-Head");
        final PlayerTextures textures = profile.getTextures();

        try {
            final URL url = URI.create(address).toURL();

            textures.setSkin(url);
            profile.setTextures(textures);
        } catch (MalformedURLException ex) {
            Console.ofPlugin(plugin).printException(ex);
        }

        this(profile, ChatColor.AQUA + profile.getName());
    }

    public @NonNull PlayerProfile getPlayerProfile() {
        return playerProfile;
    }
}
