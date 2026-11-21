package net.server.lib.plugindevtools.configuration;

import net.server.lib.plugindevtools.plugin.ServerPlugin;
import org.jspecify.annotations.NonNull;

import java.io.*;

public interface FileConfiguration {
    @NonNull File getFile();

    @NonNull ServerPlugin getPlugin();

    static void createDefaultFile(final InputStream input, final @NonNull File file) throws IOException {
        if (input == null)
            return;

        final byte[] buffer = new byte[1024];
        int length;

        final FileOutputStream output = new FileOutputStream(file);
        while ((length = input.read(buffer)) > 0) {
            output.write(buffer, 0, length);
        }

        output.close();
    }
}
