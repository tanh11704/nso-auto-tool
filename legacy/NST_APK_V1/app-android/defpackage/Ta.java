package defpackage;

/* JADX INFO: compiled from: Exceptions.common.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ta extends Error {
    public Ta() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public Ta(String str, Throwable th) {
        super(str, th);
    }
}
