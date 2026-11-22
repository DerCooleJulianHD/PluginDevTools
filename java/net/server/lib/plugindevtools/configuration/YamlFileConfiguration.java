package net.server.lib.plugindevtools.configuration;

import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.bukkit.configuration.serialization.ConfigurationSerialization;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

public class YamlFileConfiguration implements FileConfiguration {
    protected final @NonNull ServerPlugin plugin;

    protected final @NonNull File file;
    protected final @NonNull YamlConfiguration config;

    private static final Set<Class<? extends ConfigurationSerializable>> classesRegistered = new HashSet<>();
    /**@param name without '.yml' suffix. this will be set automatically. */
    public YamlFileConfiguration(final @NonNull ServerPlugin plugin, final @NonNull File sourceFolder, final @NonNull String name) {
        this.plugin = plugin;
        if (!sourceFolder.exists())
            sourceFolder.mkdirs();

        this.file = new File(sourceFolder, name + ".yml");

        if (!file.exists()) {
            final InputStream in = plugin.getResource(file.getName());
            try {
                if (in != null) FileConfiguration.createDefaultFile(in, getFile());
                else file.createNewFile();
            } catch (final IOException ex) {
                plugin.getConsole().printException("couldn't create file: " + name, ex);
            }
        }

        classesRegistered.forEach(ConfigurationSerialization::registerClass);
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    /**@description config will be saved automatically when calling this method. */
    public final void write(final @NonNull String path, final @NonNull Object obj) {
        config.set(path, obj);
        try {
            config.save(file);
        } catch (final IOException ex) {
            plugin.getConsole().printException("Couldn't save file: " + file.getName(), ex);
        }
    }

    @Nullable
    public final <T> T read(final @NonNull String path, final @NonNull Class<T> clazz) {
        try {
            return config.getObject(path, clazz);
        } catch (final Exception ex) {
            plugin.getConsole().printException("Couldn't read Object form: " + path, ex);
        }

        return null;
    }

    public final ConfigurationSerializable readSerializable(final @NonNull String path, final @NonNull Class<? extends ConfigurationSerializable> clazz) {
        try {
            return config.getSerializable(path, clazz);
        } catch (final Exception ex) {
            plugin.getConsole().printException("Couldn't read serialized Object form: " + path, ex);
        }

        return null;
    }

    public final boolean isSet(final @NonNull String path) {
        return config.isSet(path);
    }

    public static YamlFileConfiguration loadFromFile(final @NonNull ServerPlugin plugin, final @NonNull File source) {
        try {
            final File dataFolder = source.getParentFile().getCanonicalFile();
            final String name = source.getName();

            return new YamlFileConfiguration(plugin, dataFolder, name);
        } catch (final IOException ex) {
            plugin.getConsole().printException("couldn't load: " + source.getName(), ex);
        }

        return null;
    }

    @Override
    public final @NonNull ServerPlugin getPlugin() {
        return plugin;
    }

    @Override
    public final @NonNull File getFile() {
        return file;
    }

    public static void registerConfigurationSerializable(final Class<? extends ConfigurationSerializable> clazz) {
        classesRegistered.add(clazz);
    }
}
