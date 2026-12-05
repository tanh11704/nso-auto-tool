package ru.playsoftware.j2meloader.crashes.models;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ErrorLog extends AbstractLog {
    public String appLaunchTimestamp;
    public String architecture;
    public long errorThreadId;
    public String errorThreadName;
    public ExceptionModel exception;
    public final boolean fatal;
    public int processId;
    public String processName;
    public final String type;

    public ErrorLog(String str) {
        super(str);
        this.type = "managedError";
        this.fatal = true;
    }
}
