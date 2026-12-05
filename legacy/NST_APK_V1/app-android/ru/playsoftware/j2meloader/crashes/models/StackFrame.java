package ru.playsoftware.j2meloader.crashes.models;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class StackFrame {
    public String className;
    public String fileName;
    public int lineNumber;
    public String methodName;

    public StackFrame() {
    }

    public StackFrame(StackTraceElement stackTraceElement) {
        this.className = stackTraceElement.getClassName();
        this.methodName = stackTraceElement.getMethodName();
        this.lineNumber = stackTraceElement.getLineNumber();
        this.fileName = stackTraceElement.getFileName();
    }
}
