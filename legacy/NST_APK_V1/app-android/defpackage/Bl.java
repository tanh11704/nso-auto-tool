package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MemoryCleanupManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Bl {
    public static volatile long d;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final H3 b = new H3(3);
    public static final AtomicBoolean c = new AtomicBoolean();
    public static volatile boolean e = true;

    public static void a(String str, boolean z) {
        if (e) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if ((z || jElapsedRealtime - d >= 120000) && c.compareAndSet(false, true)) {
                new Thread(new G3(str), "NstMemCleanup").start();
            }
        }
    }
}
