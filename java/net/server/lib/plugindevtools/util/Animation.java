package net.server.lib.plugindevtools.util;

public interface Animation extends Runnable {
    @Override
    void run();

    int getPeriod();
}
