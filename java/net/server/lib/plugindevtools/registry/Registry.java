package net.server.lib.plugindevtools.registry;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

public abstract class Registry<T> {
    private final @NonNull Map<String, T> entries;
    protected Registry(final @NonNull Map<String, T> entries) {
        this.entries = entries;
    }
    protected Registry() {
        this(new HashMap<>());
    }

    @Nullable
    public final T getEntry(final @NonNull String key) {
        return entries.get(key);
    }

    public final void addEntry(final @NonNull String key, final @NonNull T value){
        if (!entries.containsKey(key))
            entries.put(key, value);
    }

    public final void removeEntry(final @NonNull String key) {
        if (!entries.isEmpty())
            entries.remove(key);
    }

    public final void removeAll() {
        if (entries.isEmpty())
            return;

        for (int index = 0; index < entries.size(); index++) {
            final List<String> keyList = entries.keySet().stream().toList();
            if (keyList.isEmpty())
                continue;

            final String key = keyList.get(index);
            if (key != null)
                removeEntry(key);
        }
    }

    public final void forEach(final BiConsumer<String, T> action) {
        entries.forEach(action);
    }

    public final boolean hasEntry(final @NonNull String key) {
        return (!entries.isEmpty()) && entries.containsKey(key);
    }

    public final @NonNull Map<String, T> getEntries() {
        return entries;
    }
}
