package ru.playsoftware.j2meloader.crashes.models;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractLog {
    public Device device;
    public final String id;
    public String timestamp;
    public String userId;

    public AbstractLog(String str) {
        this.id = str;
    }
}
