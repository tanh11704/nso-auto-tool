package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ExecutorScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Md extends Sr {
    public static final Sr c = Wr.a;
    public final boolean a = false;
    public final Executor b;

    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public final class a implements Runnable {
        public final b b;

        public a(b bVar) {
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.b;
            C0686rd c0686rd = bVar.c;
            InterfaceC0865wc interfaceC0865wcB = Md.this.b(bVar);
            c0686rd.getClass();
            EnumC0973zc.d(c0686rd, interfaceC0865wcB);
        }
    }

    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class b extends AtomicReference<Runnable> implements Runnable, InterfaceC0865wc {
        public final C0686rd b;
        public final C0686rd c;

        public b(Runnable runnable) {
            super(runnable);
            this.b = new C0686rd(1);
            this.c = new C0686rd(1);
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (getAndSet(null) != null) {
                this.b.c();
                this.c.c();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0686rd c0686rd = this.c;
            C0686rd c0686rd2 = this.b;
            EnumC0973zc enumC0973zc = EnumC0973zc.DISPOSED;
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    lazySet(null);
                    c0686rd2.lazySet(enumC0973zc);
                    c0686rd.lazySet(enumC0973zc);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ExecutorScheduler.java */
    public static final class c extends Sr.b implements Runnable {
        public final boolean b;
        public final Executor c;
        public volatile boolean e;
        public final AtomicInteger f = new AtomicInteger();
        public final O9 g = new O9(0);
        public final C0911xm<Runnable> d = new C0911xm<>();

        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public static final class a extends AtomicBoolean implements Runnable, InterfaceC0865wc {
            public final Runnable b;

            public a(Runnable runnable) {
                this.b = runnable;
            }

            @Override // defpackage.InterfaceC0865wc
            public final void c() {
                lazySet(true);
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get()) {
                    return;
                }
                try {
                    this.b.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public static final class b extends AtomicInteger implements Runnable, InterfaceC0865wc {
            public final Runnable b;
            public final InterfaceC0901xc c;
            public volatile Thread d;

            public b(Runnable runnable, InterfaceC0901xc interfaceC0901xc) {
                this.b = runnable;
                this.c = interfaceC0901xc;
            }

            @Override // defpackage.InterfaceC0865wc
            public final void c() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            InterfaceC0901xc interfaceC0901xc = this.c;
                            if (interfaceC0901xc != null) {
                                interfaceC0901xc.b(this);
                                return;
                            }
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.d;
                        if (thread != null) {
                            thread.interrupt();
                            this.d = null;
                        }
                        set(4);
                        InterfaceC0901xc interfaceC0901xc2 = this.c;
                        if (interfaceC0901xc2 != null) {
                            interfaceC0901xc2.b(this);
                            return;
                        }
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get() == 0) {
                    this.d = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.d = null;
                        return;
                    }
                    try {
                        this.b.run();
                        this.d = null;
                        if (compareAndSet(1, 2)) {
                        } else {
                            while (i == i) {
                                Thread.yield();
                            }
                        }
                    } finally {
                        this.d = null;
                        if (compareAndSet(1, 2)) {
                            InterfaceC0901xc interfaceC0901xc = this.c;
                            if (interfaceC0901xc != null) {
                                interfaceC0901xc.b(this);
                            }
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Md$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorScheduler.java */
        public final class RunnableC0004c implements Runnable {
            public final C0686rd b;
            public final Runnable c;

            public RunnableC0004c(C0686rd c0686rd, Runnable runnable) {
                this.b = c0686rd;
                this.c = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC0865wc interfaceC0865wcA = c.this.a(this.c);
                C0686rd c0686rd = this.b;
                c0686rd.getClass();
                EnumC0973zc.d(c0686rd, interfaceC0865wcA);
            }
        }

        public c(Executor executor, boolean z) {
            this.c = executor;
            this.b = z;
        }

        @Override // Sr.b
        public final InterfaceC0865wc a(Runnable runnable) {
            InterfaceC0865wc aVar;
            boolean z = this.e;
            EnumC0758td enumC0758td = EnumC0758td.INSTANCE;
            if (z) {
                return enumC0758td;
            }
            C0840vn.b("run is null", runnable);
            if (this.b) {
                aVar = new b(runnable, this.g);
                this.g.a(aVar);
            } else {
                aVar = new a(runnable);
            }
            this.d.e(aVar);
            if (this.f.getAndIncrement() == 0) {
                try {
                    this.c.execute(this);
                } catch (RejectedExecutionException e) {
                    this.e = true;
                    this.d.clear();
                    C0916xr.b(e);
                    return enumC0758td;
                }
            }
            return aVar;
        }

        @Override // Sr.b
        public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return a(runnable);
            }
            boolean z = this.e;
            EnumC0758td enumC0758td = EnumC0758td.INSTANCE;
            if (z) {
                return enumC0758td;
            }
            C0686rd c0686rd = new C0686rd(1);
            C0686rd c0686rd2 = new C0686rd(c0686rd);
            C0840vn.b("run is null", runnable);
            Rr rr = new Rr(new RunnableC0004c(c0686rd2, runnable), this.g);
            this.g.a(rr);
            Executor executor = this.c;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    rr.a(((ScheduledExecutorService) executor).schedule((Callable) rr, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.e = true;
                    C0916xr.b(e);
                    return enumC0758td;
                }
            } else {
                rr.a(new Ac(Md.c.c(rr, j, timeUnit)));
            }
            EnumC0973zc.d(c0686rd, rr);
            return c0686rd2;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.g.c();
            if (this.f.getAndIncrement() == 0) {
                this.d.clear();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0911xm<Runnable> c0911xm = this.d;
            int iAddAndGet = 1;
            while (!this.e) {
                while (true) {
                    Runnable runnableH = c0911xm.h();
                    if (runnableH == null) {
                        break;
                    }
                    runnableH.run();
                    if (this.e) {
                        c0911xm.clear();
                        return;
                    }
                }
                if (this.e) {
                    c0911xm.clear();
                    return;
                } else {
                    iAddAndGet = this.f.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            c0911xm.clear();
        }
    }

    public Md(Executor executor) {
        this.b = executor;
    }

    @Override // defpackage.Sr
    public final Sr.b a() {
        return new c(this.b, this.a);
    }

    @Override // defpackage.Sr
    public final InterfaceC0865wc b(Runnable runnable) {
        Executor executor = this.b;
        C0840vn.b("run is null", runnable);
        try {
            if (executor instanceof ExecutorService) {
                Qr qr = new Qr(runnable);
                qr.a(((ExecutorService) executor).submit(qr));
                return qr;
            }
            if (this.a) {
                c.b bVar = new c.b(runnable, null);
                executor.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnable);
            executor.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e) {
            C0916xr.b(e);
            return EnumC0758td.INSTANCE;
        }
    }

    @Override // defpackage.Sr
    public final InterfaceC0865wc c(Runnable runnable, long j, TimeUnit timeUnit) {
        C0840vn.b("run is null", runnable);
        Executor executor = this.b;
        if (executor instanceof ScheduledExecutorService) {
            try {
                Qr qr = new Qr(runnable);
                qr.a(((ScheduledExecutorService) executor).schedule(qr, j, timeUnit));
                return qr;
            } catch (RejectedExecutionException e) {
                C0916xr.b(e);
                return EnumC0758td.INSTANCE;
            }
        }
        b bVar = new b(runnable);
        InterfaceC0865wc interfaceC0865wcC = c.c(new a(bVar), j, timeUnit);
        C0686rd c0686rd = bVar.b;
        c0686rd.getClass();
        EnumC0973zc.d(c0686rd, interfaceC0865wcC);
        return bVar;
    }
}
