package com.arthenica.mobileffmpeg;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LogMessage {
    private final Level level;
    private final String text;

    public LogMessage(Level level, String str) {
        this.level = level;
        this.text = str;
    }

    public Level getLevel() {
        return this.level;
    }

    public String getText() {
        return this.text;
    }
}
