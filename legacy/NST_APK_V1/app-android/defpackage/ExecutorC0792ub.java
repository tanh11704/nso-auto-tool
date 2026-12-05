package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ub, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ExecutorC0792ub extends Kd implements Executor {
    public static final ExecutorC0792ub c = new ExecutorC0792ub();
    public static final Fj d;

    static {
        C0205dx c0205dx = C0205dx.c;
        int i = C0203dv.a;
        if (64 >= i) {
            i = 64;
        }
        int iT = Vi.t("kotlinx.coroutines.io.parallelism", i, 0, 0, 12);
        c0205dx.getClass();
        if (iT < 1) {
            throw new IllegalArgumentException(Bi.g("Expected positive parallelism level, but got ", Integer.valueOf(iT)).toString());
        }
        d = new Fj(c0205dx, iT);
    }

    @Override // defpackage.Na
    public final void J(Ma ma, Runnable runnable) {
        d.J(ma, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        J(C0722sd.b, runnable);
    }

    @Override // defpackage.Na
    public final String toString() {
        return "Dispatchers.IO";
    }
}
