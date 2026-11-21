package net.server.lib.plugindevtools.color;

public enum TextStyle {
    BOLD(1),
    ITALIC(3),
    UNDERLINE(4),
    STRIKETHROUGH(9);

    private final int code;
    TextStyle(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
