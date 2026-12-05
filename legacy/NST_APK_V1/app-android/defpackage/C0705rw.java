package defpackage;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: rw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0705rw extends Sr {
    public static final /* synthetic */ int a = 0;

    /* JADX INFO: renamed from: rw$a */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class a implements Runnable {
        public final Runnable b;
        public final c c;
        public final long d;

        public a(Runnable runnable, c cVar, long j) {
            this.b = runnable;
            this.c = cVar;
            this.d = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.c.e) {
                return;
            }
            c cVar = this.c;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            cVar.getClass();
            long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
            long j = this.d;
            if (j > jConvert) {
                try {
                    Thread.sleep(j - jConvert);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    C0916xr.b(e);
                    return;
                }
            }
            if (this.c.e) {
                return;
            }
            this.b.run();
        }
    }

    /* JADX INFO: renamed from: rw$b */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class b implements Comparable<b> {
        public final Runnable b;
        public final long c;
        public final int d;
        public volatile boolean e;

        public b(Runnable runnable, Long l, int i) {
            this.b = runnable;
            this.c = l.longValue();
            this.d = i;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            int i;
            b bVar2 = bVar;
            long j = bVar2.c;
            int i2 = 0;
            long j2 = this.c;
            if (j2 < j) {
                i = -1;
            } else {
                i = j2 > j ? 1 : 0;
            }
            if (i != 0) {
                return i;
            }
            int i3 = this.d;
            int i4 = bVar2.d;
            if (i3 < i4) {
                i2 = -1;
            } else if (i3 > i4) {
                i2 = 1;
            }
            return i2;
        }
    }

    /* JADX INFO: renamed from: rw$c */
    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class c extends Sr.b {
        public final PriorityBlockingQueue<b> b = new PriorityBlockingQueue<>();
        public final AtomicInteger c = new AtomicInteger();
        public final AtomicInteger d = new AtomicInteger();
        public volatile boolean e;

        /* JADX INFO: renamed from: rw$c$a */
        /* JADX INFO: compiled from: TrampolineScheduler.java */
        public final class a implements Runnable {
            public final b b;

            public a(b bVar) {
                this.b = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.b.e = true;
                c.this.b.remove(this.b);
            }
        }

        @Override // Sr.b
        public final InterfaceC0865wc a(Runnable runnable) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return d(runnable, timeUnit.convert(System.currentTimeMillis(), timeUnit));
        }

        @Override // Sr.b
        public final InterfaceC0865wc b(Runnable runnable, long j, TimeUnit timeUnit) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long millis = timeUnit.toMillis(j) + timeUnit2.convert(System.currentTimeMillis(), timeUnit2);
            return d(new a(runnable, this, millis), millis);
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            this.e = true;
        }

        public final InterfaceC0865wc d(Runnable runnable, long j) {
            boolean z = this.e;
            EnumC0758td enumC0758td = EnumC0758td.INSTANCE;
            if (z) {
                return enumC0758td;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.d.incrementAndGet());
            this.b.add(bVar);
            if (this.c.getAndIncrement() != 0) {
                return new C0880wr(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.e) {
                b bVarPoll = this.b.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.c.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return enumC0758td;
                    }
                } else if (!bVarPoll.e) {
                    bVarPoll.b.run();
                }
            }
            this.b.clear();
            return enumC0758td;
        }
    }

    static {
        new C0705rw();
    }

    @Override // defpackage.Sr
    public final Sr.b a() {
        return new c();
    }

    @Override // defpackage.Sr
    public final InterfaceC0865wc b(Runnable runnable) {
        C0840vn.b("run is null", runnable);
        runnable.run();
        return EnumC0758td.INSTANCE;
    }

    @Override // defpackage.Sr
    public final InterfaceC0865wc c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            C0840vn.b("run is null", runnable);
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            C0916xr.b(e);
        }
        return EnumC0758td.INSTANCE;
    }
}
