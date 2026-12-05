package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: bn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0125bn extends Sr.b {
    public final ScheduledExecutorService b;
    public volatile boolean c;

    public C0125bn(ThreadFactory threadFactory) {
        boolean z = Ur.a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (Ur.a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            Ur.d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.b = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // Sr.b
    public final InterfaceC0865wc a(Runnable runnable) {
        return b(runnable, 0L, null);
    }

    @Override // Sr.b
    public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.c ? EnumC0758td.INSTANCE : d(runnable, j, timeUnit, null);
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.shutdownNow();
    }

    public final Rr d(Runnable runnable, long j, TimeUnit timeUnit, InterfaceC0901xc interfaceC0901xc) {
        C0840vn.b("run is null", runnable);
        Rr rr = new Rr(runnable, interfaceC0901xc);
        if (interfaceC0901xc != null && !interfaceC0901xc.a(rr)) {
            return rr;
        }
        ScheduledExecutorService scheduledExecutorService = this.b;
        try {
            rr.a(j <= 0 ? scheduledExecutorService.submit((Callable) rr) : scheduledExecutorService.schedule((Callable) rr, j, timeUnit));
        } catch (RejectedExecutionException e) {
            if (interfaceC0901xc != null) {
                interfaceC0901xc.d(rr);
            }
            C0916xr.b(e);
        }
        return rr;
    }
}
