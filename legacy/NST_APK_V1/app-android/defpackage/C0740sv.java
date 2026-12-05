package defpackage;

import java.util.concurrent.TimeUnit;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: renamed from: sv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0740sv {
    public static final long a = Vi.s("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, StopTimeControl.RESET);
    public static final int b;
    public static final int c;
    public static final long d;
    public static final Lm e;
    public static final C0633pv f;
    public static final C0633pv g;

    static {
        int i = C0203dv.a;
        if (i < 2) {
            i = 2;
        }
        b = Vi.t("kotlinx.coroutines.scheduler.core.pool.size", i, 1, 0, 8);
        c = Vi.t("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        d = TimeUnit.SECONDS.toNanos(Vi.s("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, StopTimeControl.RESET));
        e = Lm.c;
        f = new C0633pv(0);
        g = new C0633pv(1);
    }
}
