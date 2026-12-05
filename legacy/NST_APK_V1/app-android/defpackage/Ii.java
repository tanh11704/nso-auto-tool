package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ii extends Sr {
    public static final Br b;
    public static final Br c;
    public static final c f;
    public static final a g;
    public final AtomicReference<a> a;
    public static final TimeUnit e = TimeUnit.SECONDS;
    public static final long d = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class a implements Runnable {
        public final long b;
        public final ConcurrentLinkedQueue<c> c;
        public final O9 d;
        public final ScheduledExecutorService e;
        public final ScheduledFuture f;
        public final ThreadFactory g;

        public a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.b = nanos;
            this.c = new ConcurrentLinkedQueue<>();
            this.d = new O9(0);
            this.g = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, Ii.c);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.e = scheduledExecutorServiceNewScheduledThreadPool;
            this.f = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = this.c;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (c cVar : concurrentLinkedQueue) {
                if (cVar.d > jNanoTime) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    this.d.d(cVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class b extends Sr.b {
        public final a c;
        public final c d;
        public final AtomicBoolean e = new AtomicBoolean();
        public final O9 b = new O9(0);

        public b(a aVar) {
            c cVar;
            c cVar2;
            this.c = aVar;
            if (aVar.d.c) {
                cVar2 = Ii.f;
            } else {
                do {
                    if (aVar.c.isEmpty()) {
                        cVar = new c(aVar.g);
                        aVar.d.a(cVar);
                        break;
                    }
                    cVar = aVar.c.poll();
                } while (cVar == null);
                cVar2 = cVar;
            }
            this.d = cVar2;
        }

        @Override // Sr.b
        public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.b.c ? EnumC0758td.INSTANCE : this.d.d(runnable, j, timeUnit, this.b);
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (this.e.compareAndSet(false, true)) {
                this.b.c();
                a aVar = this.c;
                aVar.getClass();
                long jNanoTime = System.nanoTime() + aVar.b;
                c cVar = this.d;
                cVar.d = jNanoTime;
                aVar.c.offer(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class c extends C0125bn {
        public long d;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.d = 0L;
        }
    }

    static {
        c cVar = new c(new Br("RxCachedThreadSchedulerShutdown"));
        f = cVar;
        cVar.c();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        Br br = new Br(iMax, "RxCachedThreadScheduler", false);
        b = br;
        c = new Br(iMax, "RxCachedWorkerPoolEvictor", false);
        a aVar = new a(0L, null, br);
        g = aVar;
        aVar.d.c();
        ScheduledFuture scheduledFuture = aVar.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.e;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public Ii() {
        AtomicReference<a> atomicReference;
        a aVar = g;
        this.a = new AtomicReference<>(aVar);
        a aVar2 = new a(d, e, b);
        do {
            atomicReference = this.a;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                return;
            }
        } while (atomicReference.get() == aVar);
        aVar2.d.c();
        ScheduledFuture scheduledFuture = aVar2.f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar2.e;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // defpackage.Sr
    public final Sr.b a() {
        return new b(this.a.get());
    }
}
