package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Ed extends Fd implements Nb {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(Ed.class, Object.class, "_queue");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(Ed.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static abstract class a implements Runnable, Comparable<a>, InterfaceC0937yc, Nv {
        public long b;
        public Object c;
        public int d;

        @Override // defpackage.Nv
        public final void a(int i) {
            this.d = i;
        }

        @Override // defpackage.Nv
        public final int b() {
            return this.d;
        }

        @Override // defpackage.InterfaceC0937yc
        public final synchronized void c() {
            try {
                Object obj = this.c;
                C0755ta c0755ta = C0548ni.i;
                if (obj == c0755ta) {
                    return;
                }
                b bVar = obj instanceof b ? (b) obj : null;
                if (bVar != null) {
                    bVar.d(this);
                }
                this.c = c0755ta;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            long j = this.b - aVar.b;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        @Override // defpackage.Nv
        public final Mv<?> d() {
            Object obj = this.c;
            if (obj instanceof Mv) {
                return (Mv) obj;
            }
            return null;
        }

        @Override // defpackage.Nv
        public final void f(b bVar) {
            if (this.c == C0548ni.i) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.c = bVar;
        }

        public final String toString() {
            return "Delayed[nanos=" + this.b + ']';
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    public static final class b extends Mv<a> {
        public long b;

        public b(long j) {
            this.b = j;
        }
    }

    @Override // defpackage.Na
    public final void J(Ma ma, Runnable runnable) {
        Q(runnable);
    }

    public void Q(Runnable runnable) {
        if (!R(runnable)) {
            RunnableC0720sb.h.Q(runnable);
            return;
        }
        Thread threadO = O();
        if (Thread.currentThread() != threadO) {
            LockSupport.unpark(threadO);
        }
    }

    public final boolean R(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (S()) {
                return false;
            }
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof C0550nk)) {
                if (obj == C0548ni.j) {
                    return false;
                }
                C0550nk c0550nk = new C0550nk(8, true);
                c0550nk.a((Runnable) obj);
                c0550nk.a(runnable);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0550nk)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                    }
                }
                return true;
            }
            C0550nk c0550nk2 = (C0550nk) obj;
            int iA = c0550nk2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f;
                C0550nk c0550nkE = c0550nk2.e();
                while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj, c0550nkE) && atomicReferenceFieldUpdater3.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean S() {
        return this._isCompleted;
    }

    public final boolean T() {
        C0533n3<AbstractC0685rc<?>> c0533n3 = this.e;
        if (!(c0533n3 == null || c0533n3.b == c0533n3.c)) {
            return false;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.b()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof C0550nk) {
                return ((C0550nk) obj).d();
            }
            if (obj != C0548ni.j) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0096  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:88:0x00d8  */
    public final long U() {
        Runnable runnable;
        long j;
        a aVarC;
        long jNanoTime;
        a aVarE;
        if (N()) {
            return 0L;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.b()) {
            long jNanoTime2 = System.nanoTime();
            do {
                synchronized (bVar) {
                    try {
                        Object[] objArr = bVar.a;
                        Object obj = objArr == null ? null : objArr[0];
                        if (obj == null) {
                            aVarE = null;
                        } else {
                            a aVar = (a) obj;
                            aVarE = ((jNanoTime2 - aVar.b) > 0L ? 1 : ((jNanoTime2 - aVar.b) == 0L ? 0 : -1)) >= 0 ? R(aVar) : false ? bVar.e(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (aVarE != null);
        }
        loop1: while (true) {
            Object obj2 = this._queue;
            if (obj2 != null) {
                if (obj2 instanceof C0550nk) {
                    C0550nk c0550nk = (C0550nk) obj2;
                    Object objF = c0550nk.f();
                    if (objF != C0550nk.g) {
                        runnable = (Runnable) objF;
                        break;
                    }
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                    C0550nk c0550nkE = c0550nk.e();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0550nkE) && atomicReferenceFieldUpdater.get(this) == obj2) {
                    }
                } else if (obj2 != C0548ni.j) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, null)) {
                            runnable = (Runnable) obj2;
                            break loop1;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == obj2);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C0533n3<AbstractC0685rc<?>> c0533n3 = this.e;
        if (c0533n3 != null) {
            if (c0533n3.b == c0533n3.c) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == 0) {
            return 0L;
        }
        Object obj3 = this._queue;
        if (obj3 == null) {
            b bVar2 = (b) this._delayed;
            if (bVar2 != null) {
            }
            if (aVarC != null) {
                jNanoTime = aVarC.b - System.nanoTime();
                if (jNanoTime < 0) {
                    return 0L;
                }
                return jNanoTime;
            }
        } else if (obj3 instanceof C0550nk) {
            if (!((C0550nk) obj3).d()) {
                return 0L;
            }
            b bVar3 = (b) this._delayed;
            aVarC = bVar3 != null ? bVar3.c() : null;
            if (aVarC != null) {
                jNanoTime = aVarC.b - System.nanoTime();
                if (jNanoTime < 0) {
                    return 0L;
                }
                return jNanoTime;
            }
        } else if (obj3 != C0548ni.j) {
            return 0L;
        }
        return StopTimeControl.RESET;
    }

    public final void V() {
        this._queue = null;
        this._delayed = null;
    }

    public final void W(long j, a aVar) {
        char c;
        Thread threadO;
        if (S()) {
            c = 1;
        } else {
            b bVar = (b) this._delayed;
            if (bVar == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                b bVar2 = new b(j);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, bVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = this._delayed;
                Bi.b(obj);
                bVar = (b) obj;
            }
            synchronized (aVar) {
                if (aVar.c == C0548ni.i) {
                    c = 2;
                } else {
                    synchronized (bVar) {
                        try {
                            Object[] objArr = bVar.a;
                            c = 0;
                            a aVar2 = (a) (objArr == null ? null : objArr[0]);
                            if (S()) {
                                c = 1;
                            } else {
                                if (aVar2 == null) {
                                    bVar.b = j;
                                } else {
                                    long j2 = aVar2.b;
                                    if (j2 - j >= 0) {
                                        j2 = j;
                                    }
                                    if (j2 - bVar.b > 0) {
                                        bVar.b = j2;
                                    }
                                }
                                long j3 = aVar.b;
                                long j4 = bVar.b;
                                if (j3 - j4 < 0) {
                                    aVar.b = j4;
                                }
                                bVar.a(aVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        if (c != 0) {
            if (c == 1) {
                P(j, aVar);
                return;
            } else {
                if (c != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        b bVar3 = (b) this._delayed;
        if ((bVar3 != null ? bVar3.c() : null) != aVar || Thread.currentThread() == (threadO = O())) {
            return;
        }
        LockSupport.unpark(threadO);
    }

    @Override // defpackage.Dd
    public void shutdown() {
        ThreadLocal<Dd> threadLocal = Lv.a;
        Lv.a.set(null);
        this._isCompleted = 1;
        loop0: while (true) {
            Object obj = this._queue;
            C0755ta c0755ta = C0548ni.j;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, c0755ta)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else {
                if (obj instanceof C0550nk) {
                    ((C0550nk) obj).b();
                    break;
                }
                if (obj == c0755ta) {
                    break;
                }
                C0550nk c0550nk = new C0550nk(8, true);
                c0550nk.a((Runnable) obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0550nk)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
        }
        while (U() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            b bVar = (b) this._delayed;
            a aVarF = bVar == null ? null : bVar.f();
            if (aVarF == null) {
                return;
            } else {
                P(jNanoTime, aVarF);
            }
        }
    }
}
