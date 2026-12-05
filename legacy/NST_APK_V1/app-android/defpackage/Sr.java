package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Sr {

    /* JADX INFO: compiled from: Scheduler.java */
    public static final class a implements InterfaceC0865wc, Runnable {
        public final Runnable b;
        public final b c;
        public Thread d;

        public a(Runnable runnable, b bVar) {
            this.b = runnable;
            this.c = bVar;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (this.d == Thread.currentThread()) {
                b bVar = this.c;
                if (bVar instanceof C0125bn) {
                    C0125bn c0125bn = (C0125bn) bVar;
                    if (c0125bn.c) {
                        return;
                    }
                    c0125bn.c = true;
                    c0125bn.b.shutdown();
                    return;
                }
            }
            this.c.c();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.d = Thread.currentThread();
            try {
                this.b.run();
            } finally {
                c();
                this.d = null;
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class b implements InterfaceC0865wc {
        public InterfaceC0865wc a(Runnable runnable) {
            return b(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit);
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    public abstract b a();

    public InterfaceC0865wc b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public InterfaceC0865wc c(Runnable runnable, long j, TimeUnit timeUnit) {
        b bVarA = a();
        C0840vn.b("run is null", runnable);
        a aVar = new a(runnable, bVarA);
        bVarA.b(aVar, j, timeUnit);
        return aVar;
    }
}
