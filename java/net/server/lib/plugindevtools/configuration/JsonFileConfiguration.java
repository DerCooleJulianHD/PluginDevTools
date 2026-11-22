package net.server.lib.plugindevtools.configuration;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.*;

public class JsonFileConfiguration implements FileConfiguration {
    private final @NonNull ServerPlugin plugin;

    private final File file;
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();

    /** @param name without '.json' suffix. this will be set automatically. */
    public JsonFileConfiguration(final @NonNull ServerPlugin plugin, final @NonNull File sourceFolder, final @NonNull String name) {
        this.plugin = plugin;
        if (!sourceFolder.exists())
            sourceFolder.mkdirs();

        this.file = new File(sourceFolder, name + ".json");

        if (!file.exists()) {
            final InputStream in = plugin.getResource(file.getName());
            try {
                if (in != null) FileConfiguration.createDefaultFile(in, getFile());
                else file.createNewFile();
            } catch (final IOException ex) {
                plugin.getConsole().printException("couldn't create file: " + name, ex);
            }
        }
    }

    /**@description config will be saved automatically when calling this method. */
    public final <T> void write(final @NonNull T obj) {
        try (final FileWriter writer = new FileWriter(file)) {
            writer.write(GSON.toJson(obj));
            writer.flush();
        } catch (final IOException ex) {
            plugin.getConsole().printException("Couldn't write " + obj.getClass().getSimpleName() + " to file: " + file.getName(), ex);
        }
    }

    @Nullable
    public final <T> T read(final @NonNull Class<T> clazz) {
        try {
            final FileReader reader = new FileReader(file);
            final T obj = GSON.fromJson(reader, clazz);
            reader.close();
            return obj;
        } catch (final Exception ex) {
            plugin.getConsole().printException("Couldn't read Object to: " + clazz.getSimpleName(), ex);
        }

        return null;
    }

    public final <T> boolean isSet(final @NonNull Class<T> clazz) {
        return read(clazz) != null;
    }

    public static JsonFileConfiguration loadFromFile(final @NonNull ServerPlugin plugin, final @NonNull File source) {
        try {
            final File dataFolder = source.getParentFile().getCanonicalFile();
            final String name = source.getName();

            return new JsonFileConfiguration(plugin, dataFolder, name);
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
}
