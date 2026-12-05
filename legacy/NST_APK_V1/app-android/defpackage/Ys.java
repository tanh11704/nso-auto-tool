package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ys extends Sr {
    public static final Br b;
    public final AtomicReference<ScheduledExecutorService> a;

    /* JADX INFO: compiled from: SingleScheduler.java */
    public static final class a extends Sr.b {
        public final ScheduledExecutorService b;
        public final O9 c = new O9(0);
        public volatile boolean d;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.b = scheduledExecutorService;
        }

        @Override // Sr.b
        public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
            boolean z = this.d;
            EnumC0758td enumC0758td = EnumC0758td.INSTANCE;
            if (z) {
                return enumC0758td;
            }
            C0840vn.b("run is null", runnable);
            Rr rr = new Rr(runnable, this.c);
            this.c.a(rr);
            try {
                rr.a(j <= 0 ? this.b.submit((Callable) rr) : this.b.schedule((Callable) rr, j, timeUnit));
                return rr;
            } catch (RejectedExecutionException e) {
                c();
                C0916xr.b(e);
                return enumC0758td;
            }
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c.c();
        }
    }

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        b = new Br(Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), "RxSingleScheduler", true);
    }

    public Ys() {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.a = atomicReference;
        boolean z = Ur.a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, b);
        if (Ur.a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            Ur.d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        atomicReference.lazySet(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // defpackage.Sr
    public final Sr.b a() {
        return new a(this.a.get());
    }

    @Override // defpackage.Sr
    public final InterfaceC0865wc c(Runnable runnable, long j, TimeUnit timeUnit) {
        C0840vn.b("run is null", runnable);
        Qr qr = new Qr(runnable);
        AtomicReference<ScheduledExecutorService> atomicReference = this.a;
        try {
            qr.a(j <= 0 ? atomicReference.get().submit(qr) : atomicReference.get().schedule(qr, j, timeUnit));
            return qr;
        } catch (RejectedExecutionException e) {
            C0916xr.b(e);
            return EnumC0758td.INSTANCE;
        }
    }
}
