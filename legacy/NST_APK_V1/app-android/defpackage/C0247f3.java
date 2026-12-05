package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0247f3 extends AbstractC0713s4 {
    public static volatile C0247f3 d;
    public static final a e = new a();
    public final Db c = new Db();

    /* JADX INFO: renamed from: f3$a */
    /* JADX INFO: compiled from: ArchTaskExecutor.java */
    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C0247f3.o().c.d.execute(runnable);
        }
    }

    public static C0247f3 o() {
        if (d != null) {
            return d;
        }
        synchronized (C0247f3.class) {
            try {
                if (d == null) {
                    d = new C0247f3();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public final void p(Runnable runnable) {
        Db db = this.c;
        if (db.e == null) {
            synchronized (db.c) {
                try {
                    if (db.e == null) {
                        db.e = Db.o(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        db.e.post(runnable);
    }
}
