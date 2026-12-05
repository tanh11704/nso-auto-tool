package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class R9 extends Sr {
    public static final b b;
    public static final Br c;
    public static final int d;
    public static final c e;
    public final AtomicReference<b> a;

    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class a extends Sr.b {
        public final O9 b;
        public final O9 c;
        public final O9 d;
        public final c e;
        public volatile boolean f;

        public a(c cVar) {
            this.e = cVar;
            O9 o9 = new O9(1);
            this.b = o9;
            O9 o10 = new O9(0);
            this.c = o10;
            O9 o11 = new O9(1);
            this.d = o11;
            o11.a(o9);
            o11.a(o10);
        }

        @Override // Sr.b
        public final InterfaceC0865wc a(Runnable runnable) {
            return this.f ? EnumC0758td.INSTANCE : this.e.d(runnable, 0L, TimeUnit.MILLISECONDS, this.b);
        }

        @Override // Sr.b
        public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f ? EnumC0758td.INSTANCE : this.e.d(runnable, j, timeUnit, this.c);
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.d.c();
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class b {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class c extends C0125bn {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        d = iAvailableProcessors;
        c cVar = new c(new Br("RxComputationShutdown"));
        e = cVar;
        cVar.c();
        Br br = new Br(Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), "RxComputationThreadPool", true);
        c = br;
        b bVar = new b(0, br);
        b = bVar;
        for (c cVar2 : bVar.b) {
            cVar2.c();
        }
    }

    public R9() {
        AtomicReference<b> atomicReference;
        b bVar = b;
        this.a = new AtomicReference<>(bVar);
        b bVar2 = new b(d, c);
        do {
            atomicReference = this.a;
            if (atomicReference.compareAndSet(bVar, bVar2)) {
                return;
            }
        } while (atomicReference.get() == bVar);
        for (c cVar : bVar2.b) {
            cVar.c();
        }
    }

    @Override // defpackage.Sr
    public final Sr.b a() {
        c cVar;
        b bVar = this.a.get();
        int i = bVar.a;
        if (i == 0) {
            cVar = e;
        } else {
            long j = bVar.c;
            bVar.c = 1 + j;
            cVar = bVar.b[(int) (j % ((long) i))];
        }
        return new a(cVar);
    }

    @Override // defpackage.Sr
    public final InterfaceC0865wc c(Runnable runnable, long j, TimeUnit timeUnit) {
        c cVar;
        b bVar = this.a.get();
        int i = bVar.a;
        if (i == 0) {
            cVar = e;
        } else {
            long j2 = bVar.c;
            bVar.c = 1 + j2;
            cVar = bVar.b[(int) (j2 % ((long) i))];
        }
        cVar.getClass();
        C0840vn.b("run is null", runnable);
        Qr qr = new Qr(runnable);
        ScheduledExecutorService scheduledExecutorService = cVar.b;
        try {
            qr.a(j <= 0 ? scheduledExecutorService.submit(qr) : scheduledExecutorService.schedule(qr, j, timeUnit));
            return qr;
        } catch (RejectedExecutionException e2) {
            C0916xr.b(e2);
            return EnumC0758td.INSTANCE;
        }
    }
}
