package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qa implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    public final int b;
    public final int c;
    volatile /* synthetic */ long controlState;
    public final long d;
    public final String e = "DefaultDispatcher";
    public final C0905xg f;
    public final C0905xg g;
    public final Tq<a> h;
    private volatile /* synthetic */ long parkedWorkersStack;
    public static final C0755ta l = new C0755ta("NOT_IN_STACK", 2);
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(Qa.class, "parkedWorkersStack");
    public static final /* synthetic */ AtomicLongFieldUpdater j = AtomicLongFieldUpdater.newUpdater(Qa.class, "controlState");
    public static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(Qa.class, "_isTerminated");

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public final class a extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
        public final Zy b;
        public int c;
        public long d;
        public long e;
        public int f;
        public boolean g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        public a() {
            throw null;
        }

        public a(int i2) {
            setDaemon(true);
            this.b = new Zy();
            this.c = 4;
            this.workerCtl = 0;
            this.nextParkedWorker = Qa.l;
            AbstractC0735sq.b.getClass();
            this.f = AbstractC0735sq.c.a();
            f(i2);
        }

        public final AbstractRunnableC0597ov a(boolean z) {
            AbstractRunnableC0597ov abstractRunnableC0597ovE;
            AbstractRunnableC0597ov abstractRunnableC0597ovE2;
            long j;
            AbstractRunnableC0597ov abstractRunnableC0597ovD;
            if (this.c != 1) {
                Qa qa = Qa.this;
                do {
                    j = qa.controlState;
                    if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                        if (z) {
                            Zy zy = this.b;
                            zy.getClass();
                            abstractRunnableC0597ovD = (AbstractRunnableC0597ov) Zy.b.getAndSet(zy, null);
                            if (abstractRunnableC0597ovD == null) {
                                abstractRunnableC0597ovD = zy.c();
                            }
                            if (abstractRunnableC0597ovD == null) {
                                abstractRunnableC0597ovD = Qa.this.g.d();
                            }
                        } else {
                            abstractRunnableC0597ovD = Qa.this.g.d();
                        }
                        return abstractRunnableC0597ovD == null ? i(true) : abstractRunnableC0597ovD;
                    }
                } while (!Qa.j.compareAndSet(qa, j, j - 4398046511104L));
                this.c = 1;
            }
            if (z) {
                boolean z2 = d(Qa.this.b * 2) == 0;
                if (z2 && (abstractRunnableC0597ovE2 = e()) != null) {
                    return abstractRunnableC0597ovE2;
                }
                Zy zy2 = this.b;
                zy2.getClass();
                AbstractRunnableC0597ov abstractRunnableC0597ov = (AbstractRunnableC0597ov) Zy.b.getAndSet(zy2, null);
                AbstractRunnableC0597ov abstractRunnableC0597ovC = abstractRunnableC0597ov == null ? zy2.c() : abstractRunnableC0597ov;
                if (abstractRunnableC0597ovC != null) {
                    return abstractRunnableC0597ovC;
                }
                if (!z2 && (abstractRunnableC0597ovE = e()) != null) {
                    return abstractRunnableC0597ovE;
                }
            } else {
                AbstractRunnableC0597ov abstractRunnableC0597ovE3 = e();
                if (abstractRunnableC0597ovE3 != null) {
                    return abstractRunnableC0597ovE3;
                }
            }
            return i(false);
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i2) {
            int i3 = this.f;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.f = i6;
            int i7 = i2 - 1;
            return (i7 & i2) == 0 ? i6 & i7 : (i6 & ReverbSourceControl.DISCONNECT) % i2;
        }

        public final AbstractRunnableC0597ov e() {
            int iD = d(2);
            Qa qa = Qa.this;
            if (iD == 0) {
                AbstractRunnableC0597ov abstractRunnableC0597ovD = qa.f.d();
                return abstractRunnableC0597ovD == null ? qa.g.d() : abstractRunnableC0597ovD;
            }
            AbstractRunnableC0597ov abstractRunnableC0597ovD2 = qa.g.d();
            return abstractRunnableC0597ovD2 == null ? qa.f.d() : abstractRunnableC0597ovD2;
        }

        public final void f(int i2) {
            StringBuilder sb = new StringBuilder();
            sb.append(Qa.this.e);
            sb.append("-worker-");
            sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
            setName(sb.toString());
            this.indexInArray = i2;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(int i2) {
            int i3 = this.c;
            boolean z = i3 == 1;
            if (z) {
                Qa.j.addAndGet(Qa.this, 4398046511104L);
            }
            if (i3 != i2) {
                this.c = i2;
            }
            return z;
        }

        public final AbstractRunnableC0597ov i(boolean z) {
            long jE;
            int i2 = (int) (Qa.this.controlState & 2097151);
            if (i2 < 2) {
                return null;
            }
            int iD = d(i2);
            Qa qa = Qa.this;
            int i3 = 0;
            long jMin = StopTimeControl.RESET;
            while (i3 < i2) {
                i3++;
                iD++;
                if (iD > i2) {
                    iD = 1;
                }
                a aVarB = qa.h.b(iD);
                if (aVarB != null && aVarB != this) {
                    if (z) {
                        jE = this.b.d(aVarB.b);
                    } else {
                        Zy zy = this.b;
                        Zy zy2 = aVarB.b;
                        zy.getClass();
                        AbstractRunnableC0597ov abstractRunnableC0597ovC = zy2.c();
                        if (abstractRunnableC0597ovC != null) {
                            AbstractRunnableC0597ov abstractRunnableC0597ov = (AbstractRunnableC0597ov) Zy.b.getAndSet(zy, abstractRunnableC0597ovC);
                            if (abstractRunnableC0597ov != null) {
                                zy.a(abstractRunnableC0597ov);
                            }
                            jE = -1;
                        } else {
                            jE = zy.e(zy2, false);
                        }
                    }
                    if (jE == -1) {
                        Zy zy3 = this.b;
                        zy3.getClass();
                        AbstractRunnableC0597ov abstractRunnableC0597ov2 = (AbstractRunnableC0597ov) Zy.b.getAndSet(zy3, null);
                        return abstractRunnableC0597ov2 == null ? zy3.c() : abstractRunnableC0597ov2;
                    }
                    if (jE > 0) {
                        jMin = Math.min(jMin, jE);
                    }
                }
            }
            if (jMin == StopTimeControl.RESET) {
                jMin = 0;
            }
            this.e = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (Qa.this.isTerminated() || this.c == 5) {
                        break loop0;
                    }
                    AbstractRunnableC0597ov abstractRunnableC0597ovA = a(this.g);
                    if (abstractRunnableC0597ovA != null) {
                        this.e = 0L;
                        int iA = abstractRunnableC0597ovA.c.a();
                        this.d = 0L;
                        if (this.c == 3) {
                            this.c = 2;
                        }
                        Qa qa = Qa.this;
                        if (iA != 0 && h(2) && !qa.v() && !qa.u(qa.controlState)) {
                            qa.v();
                        }
                        qa.getClass();
                        try {
                            abstractRunnableC0597ovA.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        if (iA != 0) {
                            Qa.j.addAndGet(qa, -2097152L);
                            if (this.c == 5) {
                                break;
                            }
                            this.c = 4;
                            break;
                        }
                        break;
                    }
                    this.g = false;
                    if (this.e != 0) {
                        if (z) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.e);
                            this.e = 0L;
                            break;
                        }
                        z = true;
                    } else if (this.nextParkedWorker != Qa.l) {
                        this.workerCtl = -1;
                        while (this.nextParkedWorker != Qa.l && this.workerCtl == -1 && !Qa.this.isTerminated() && this.c != 5) {
                            h(3);
                            Thread.interrupted();
                            if (this.d == 0) {
                                this.d = System.nanoTime() + Qa.this.d;
                            }
                            LockSupport.parkNanos(Qa.this.d);
                            if (System.nanoTime() - this.d >= 0) {
                                this.d = 0L;
                                Qa qa2 = Qa.this;
                                synchronized (qa2.h) {
                                    try {
                                        if (!qa2.isTerminated()) {
                                            if (((int) (qa2.controlState & 2097151)) > qa2.b) {
                                                if (i.compareAndSet(this, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    f(0);
                                                    qa2.t(this, i2, 0);
                                                    int andDecrement = (int) (2097151 & Qa.j.getAndDecrement(qa2));
                                                    if (andDecrement != i2) {
                                                        a aVarB = qa2.h.b(andDecrement);
                                                        Bi.b(aVarB);
                                                        a aVar = aVarB;
                                                        qa2.h.c(i2, aVar);
                                                        aVar.f(i2);
                                                        qa2.t(aVar, andDecrement, i2);
                                                    }
                                                    qa2.h.c(andDecrement, null);
                                                    this.c = 5;
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } else {
                        Qa.this.q(this);
                    }
                }
            }
            h(5);
        }
    }

    public Qa(int i2, int i3, long j2) {
        this.b = i2;
        this.c = i3;
        this.d = j2;
        if (i2 < 1) {
            throw new IllegalArgumentException(V0.p("Core pool size ", i2, " should be at least 1").toString());
        }
        if (i3 < i2) {
            throw new IllegalArgumentException(("Max pool size " + i3 + " should be greater than or equals to core pool size " + i2).toString());
        }
        if (i3 > 2097150) {
            throw new IllegalArgumentException(V0.p("Max pool size ", i3, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
        this.f = new C0905xg();
        this.g = new C0905xg();
        this.parkedWorkersStack = 0L;
        this.h = new Tq<>(i2 + 1);
        this.controlState = ((long) i2) << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.h) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i2 = (int) (j2 & 2097151);
            int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 >= this.b) {
                return 0;
            }
            if (i2 >= this.c) {
                return 0;
            }
            int i4 = ((int) (this.controlState & 2097151)) + 1;
            if (i4 <= 0 || this.h.b(i4) != null) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            a aVar = new a(i4);
            this.h.c(i4, aVar);
            if (i4 != ((int) (2097151 & j.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            aVar.start();
            return i3 + 1;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i2;
        if (k.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !Bi.a(Qa.this, this)) {
                aVar = null;
            }
            synchronized (this.h) {
                i2 = (int) (this.controlState & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    int i4 = i3 + 1;
                    a aVarB = this.h.b(i3);
                    Bi.b(aVarB);
                    a aVar2 = aVarB;
                    if (aVar2 != aVar) {
                        while (aVar2.isAlive()) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        Zy zy = aVar2.b;
                        C0905xg c0905xg = this.g;
                        zy.getClass();
                        AbstractRunnableC0597ov abstractRunnableC0597ov = (AbstractRunnableC0597ov) Zy.b.getAndSet(zy, null);
                        if (abstractRunnableC0597ov != null) {
                            c0905xg.a(abstractRunnableC0597ov);
                        }
                        while (true) {
                            AbstractRunnableC0597ov abstractRunnableC0597ovC = zy.c();
                            if (abstractRunnableC0597ovC == null) {
                                break;
                            } else {
                                c0905xg.a(abstractRunnableC0597ovC);
                            }
                        }
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
            }
            this.g.b();
            this.f.b();
            while (true) {
                AbstractRunnableC0597ov abstractRunnableC0597ovA = aVar == null ? null : aVar.a(true);
                if (abstractRunnableC0597ovA == null && (abstractRunnableC0597ovA = this.f.d()) == null && (abstractRunnableC0597ovA = this.g.d()) == null) {
                    break;
                }
                try {
                    abstractRunnableC0597ovA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(5);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        o(runnable, C0740sv.f, false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final void o(Runnable runnable, C0633pv c0633pv, boolean z) {
        AbstractRunnableC0597ov c0669qv;
        C0740sv.e.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC0597ov) {
            c0669qv = (AbstractRunnableC0597ov) runnable;
            c0669qv.b = jNanoTime;
            c0669qv.c = c0633pv;
        } else {
            c0669qv = new C0669qv(runnable, jNanoTime, c0633pv);
        }
        Thread threadCurrentThread = Thread.currentThread();
        AbstractRunnableC0597ov abstractRunnableC0597ovA = null;
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !Bi.a(Qa.this, this)) {
            aVar = null;
        }
        if (aVar == null || aVar.c == 5 || (c0669qv.c.a() == 0 && aVar.c == 2)) {
            abstractRunnableC0597ovA = c0669qv;
        } else {
            aVar.g = true;
            Zy zy = aVar.b;
            if (z) {
                abstractRunnableC0597ovA = zy.a(c0669qv);
            } else {
                zy.getClass();
                AbstractRunnableC0597ov abstractRunnableC0597ov = (AbstractRunnableC0597ov) Zy.b.getAndSet(zy, c0669qv);
                if (abstractRunnableC0597ov != null) {
                    abstractRunnableC0597ovA = zy.a(abstractRunnableC0597ov);
                }
            }
        }
        if (abstractRunnableC0597ovA != null) {
            if (!(abstractRunnableC0597ovA.c.a() == 1 ? this.g.a(abstractRunnableC0597ovA) : this.f.a(abstractRunnableC0597ovA))) {
                throw new RejectedExecutionException(Bi.g(this.e, " was terminated"));
            }
        }
        boolean z2 = z && aVar != null;
        if (c0669qv.c.a() == 0) {
            if (z2 || v() || u(this.controlState)) {
                return;
            }
            v();
            return;
        }
        long jAddAndGet = j.addAndGet(this, 2097152L);
        if (z2 || v() || u(jAddAndGet)) {
            return;
        }
        v();
    }

    public final void q(a aVar) {
        long j2;
        int iB;
        if (aVar.c() != l) {
            return;
        }
        do {
            j2 = this.parkedWorkersStack;
            iB = aVar.b();
            aVar.g(this.h.b((int) (2097151 & j2)));
        } while (!i.compareAndSet(this, j2, ((long) iB) | ((2097152 + j2) & (-2097152))));
    }

    public final void t(a aVar, int i2, int i3) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int iB = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (iB == i2) {
                if (i3 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == l) {
                            iB = -1;
                            break;
                        }
                        if (objC == null) {
                            iB = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        iB = aVar2.b();
                        if (iB != 0) {
                            break;
                        } else {
                            objC = aVar2.c();
                        }
                    }
                } else {
                    iB = i3;
                }
            }
            if (iB >= 0 && i.compareAndSet(this, j2, j3 | ((long) iB))) {
                return;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.h.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i7 < iA) {
            int i8 = i7 + 1;
            a aVarB = this.h.b(i7);
            if (aVarB != null) {
                int iB = aVarB.b.b();
                int iS = P5.s(aVarB.c);
                if (iS == 0) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iS == 1) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iS == 2) {
                    i4++;
                } else if (iS == 3) {
                    i5++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iS == 4) {
                    i6++;
                }
            }
            i7 = i8;
        }
        long j2 = this.controlState;
        return this.e + '@' + C0505mb.u(this) + "[Pool Size {core = " + this.b + ", max = " + this.c + "}, Worker States {CPU = " + i2 + ", blocking = " + i3 + ", parked = " + i4 + ", dormant = " + i5 + ", terminated = " + i6 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f.c() + ", global blocking queue size = " + this.g.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.b - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final boolean u(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.b;
        if (i2 < i3) {
            int iA = a();
            if (iA == 1 && i3 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        C0755ta c0755ta;
        int iB;
        while (true) {
            long j2 = this.parkedWorkersStack;
            a aVarB = this.h.b((int) (2097151 & j2));
            if (aVarB == null) {
                aVarB = null;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objC = aVarB.c();
                while (true) {
                    c0755ta = l;
                    if (objC == c0755ta) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar = (a) objC;
                    iB = aVar.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar.c();
                }
                if (iB >= 0 && i.compareAndSet(this, j2, ((long) iB) | j3)) {
                    aVarB.g(c0755ta);
                }
            }
            if (aVarB == null) {
                return false;
            }
            if (a.i.compareAndSet(aVarB, -1, 0)) {
                LockSupport.unpark(aVarB);
                return true;
            }
        }
    }
}
