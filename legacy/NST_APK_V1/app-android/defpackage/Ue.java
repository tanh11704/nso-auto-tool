package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: FlowablePublish.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ue<T> extends AbstractC0396ja<T> {
    public final Me<T> b;
    public final AtomicReference<c<T>> c;
    public final int d;
    public final InterfaceC0091aq<T> e;

    /* JADX INFO: compiled from: FlowablePublish.java */
    public static final class a<T> implements InterfaceC0091aq<T> {
        public final AtomicReference<c<T>> a;
        public final int b;

        public a(AtomicReference<c<T>> atomicReference, int i) {
            this.a = atomicReference;
            this.b = i;
        }

        @Override // defpackage.InterfaceC0091aq
        public final void a(We we) {
            c<T> cVar;
            b<T> bVar = new b<>(we);
            we.i(bVar);
            loop0: while (true) {
                c<T> cVar2 = this.a.get();
                if (cVar2 == null || cVar2.h()) {
                    c<T> cVar3 = new c<>(this.a, this.b);
                    AtomicReference<c<T>> atomicReference = this.a;
                    while (true) {
                        if (atomicReference.compareAndSet(cVar2, cVar3)) {
                            cVar = cVar3;
                        } else if (atomicReference.get() != cVar2) {
                        }
                    }
                } else {
                    cVar = cVar2;
                }
                while (true) {
                    AtomicReference<b<T>[]> atomicReference2 = cVar.d;
                    b<T>[] bVarArr = atomicReference2.get();
                    if (bVarArr == c.k) {
                        break;
                    }
                    int length = bVarArr.length;
                    b<T>[] bVarArr2 = new b[length + 1];
                    System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                    bVarArr2[length] = bVar;
                    do {
                        if (atomicReference2.compareAndSet(bVarArr, bVarArr2)) {
                            break loop0;
                        }
                    } while (atomicReference2.get() == bVarArr);
                }
            }
            if (bVar.get() == Long.MIN_VALUE) {
                cVar.k(bVar);
            } else {
                bVar.c = cVar;
            }
            cVar.e();
        }
    }

    /* JADX INFO: compiled from: FlowablePublish.java */
    public static final class b<T> extends AtomicLong implements InterfaceC0095au {
        public final We b;
        public volatile c<T> c;
        public long d;

        public b(We we) {
            this.b = we;
        }

        @Override // defpackage.InterfaceC0095au
        public final void cancel() {
            c<T> cVar;
            if (get() == Long.MIN_VALUE || getAndSet(Long.MIN_VALUE) == Long.MIN_VALUE || (cVar = this.c) == null) {
                return;
            }
            cVar.k(this);
            cVar.e();
        }

        @Override // defpackage.InterfaceC0095au
        public final void d(long j) {
            long j2;
            long j3;
            if (EnumC0132bu.c(j)) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        break;
                    }
                    j3 = StopTimeControl.RESET;
                    if (j2 == StopTimeControl.RESET) {
                        break;
                    }
                    long j4 = j2 + j;
                    if (j4 >= 0) {
                        j3 = j4;
                    }
                } while (!compareAndSet(j2, j3));
                c<T> cVar = this.c;
                if (cVar != null) {
                    cVar.e();
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowablePublish.java */
    public static final class c<T> extends AtomicInteger implements We<T>, InterfaceC0865wc {
        public static final b[] j = new b[0];
        public static final b[] k = new b[0];
        public final AtomicReference<c<T>> b;
        public final int c;
        public volatile Serializable g;
        public int h;
        public volatile Ns<T> i;
        public final AtomicReference<InterfaceC0095au> f = new AtomicReference<>();
        public final AtomicReference<b<T>[]> d = new AtomicReference<>(j);
        public final AtomicBoolean e = new AtomicBoolean();

        public c(AtomicReference<c<T>> atomicReference, int i) {
            this.b = atomicReference;
            this.c = i;
        }

        @Override // defpackage.We
        public final void a() {
            if (this.g == null) {
                this.g = EnumC0589on.COMPLETE;
                e();
            }
        }

        @Override // defpackage.We
        public final void b(T t) {
            if (this.h != 0 || this.i.e(t)) {
                e();
            } else {
                onError(new C0480lm("Prefetch queue is full?!"));
            }
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            AtomicReference<c<T>> atomicReference;
            AtomicReference<b<T>[]> atomicReference2 = this.d;
            b<T>[] bVarArr = atomicReference2.get();
            b<T>[] bVarArr2 = k;
            if (bVarArr == bVarArr2 || atomicReference2.getAndSet(bVarArr2) == bVarArr2) {
                return;
            }
            do {
                atomicReference = this.b;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            EnumC0132bu.a(this.f);
        }

        public final boolean d(Object obj, boolean z) {
            int i = 0;
            if (obj != null) {
                EnumC0589on enumC0589on = EnumC0589on.COMPLETE;
                b<T>[] bVarArr = k;
                AtomicReference<b<T>[]> atomicReference = this.d;
                AtomicReference<c<T>> atomicReference2 = this.b;
                if (obj != enumC0589on) {
                    EnumC0589on.b bVar = (EnumC0589on.b) obj;
                    while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                    }
                    b<T>[] andSet = atomicReference.getAndSet(bVarArr);
                    int length = andSet.length;
                    Throwable th = bVar.b;
                    if (length != 0) {
                        int length2 = andSet.length;
                        while (i < length2) {
                            andSet[i].b.onError(th);
                            i++;
                        }
                    } else {
                        C0916xr.b(th);
                    }
                    return true;
                }
                if (z) {
                    while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                    }
                    b<T>[] andSet2 = atomicReference.getAndSet(bVarArr);
                    int length3 = andSet2.length;
                    while (i < length3) {
                        andSet2[i].b.a();
                        i++;
                    }
                    return true;
                }
            }
            return false;
        }

        public final void e() {
            T tH;
            T tH2;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<b<T>[]> atomicReference = this.d;
            int i = 1;
            b<T>[] bVarArr = atomicReference.get();
            int iAddAndGet = 1;
            while (true) {
                Serializable serializable = this.g;
                Ns<T> ns = this.i;
                boolean z = ns == null || ns.isEmpty();
                if (d(serializable, z)) {
                    return;
                }
                if (!z) {
                    int length = bVarArr.length;
                    int i2 = 0;
                    long jMin = StopTimeControl.RESET;
                    for (b<T> bVar : bVarArr) {
                        long j2 = bVar.get();
                        if (j2 != Long.MIN_VALUE) {
                            jMin = Math.min(jMin, j2 - bVar.d);
                        } else {
                            i2++;
                        }
                    }
                    if (length == i2) {
                        Serializable bVar2 = this.g;
                        try {
                            tH = ns.h();
                        } catch (Throwable th) {
                            C0505mb.J(th);
                            this.f.get().cancel();
                            bVar2 = new EnumC0589on.b(th);
                            this.g = bVar2;
                            tH = null;
                        }
                        if (d(bVar2, tH == null)) {
                            return;
                        }
                        if (this.h != i) {
                            this.f.get().d(1L);
                        }
                    } else {
                        int i3 = 0;
                        while (true) {
                            long j3 = i3;
                            if (j3 < jMin) {
                                Serializable bVar3 = this.g;
                                try {
                                    tH2 = ns.h();
                                } catch (Throwable th2) {
                                    C0505mb.J(th2);
                                    this.f.get().cancel();
                                    bVar3 = new EnumC0589on.b(th2);
                                    this.g = bVar3;
                                    tH2 = null;
                                }
                                boolean z2 = tH2 == null;
                                if (d(bVar3, z2)) {
                                    return;
                                }
                                if (z2) {
                                    z = z2;
                                } else {
                                    int length2 = bVarArr.length;
                                    int i4 = 0;
                                    boolean z3 = false;
                                    while (i4 < length2) {
                                        b<T> bVar4 = bVarArr[i4];
                                        long j4 = bVar4.get();
                                        if (j4 != Long.MIN_VALUE) {
                                            if (j4 != StopTimeControl.RESET) {
                                                bVar4.d++;
                                            }
                                            bVar4.b.b(tH2);
                                        } else {
                                            z3 = true;
                                        }
                                        i4++;
                                        ns = ns;
                                        z2 = z2;
                                    }
                                    Ns<T> ns2 = ns;
                                    boolean z4 = z2;
                                    i3++;
                                    b<T>[] bVarArr2 = atomicReference.get();
                                    if (z3 || bVarArr2 != bVarArr) {
                                        if (i3 != 0 && this.h != 1) {
                                            this.f.get().d(i3);
                                        }
                                        bVarArr = bVarArr2;
                                        i = 1;
                                    } else {
                                        ns = ns2;
                                        z = z4;
                                    }
                                }
                            }
                            if (i3 != 0) {
                                i = 1;
                                if (this.h != 1) {
                                    this.f.get().d(j3);
                                }
                            } else {
                                i = 1;
                            }
                            if (jMin == 0 || z) {
                            }
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    bVarArr = atomicReference.get();
                }
            }
        }

        public final boolean h() {
            return this.d.get() == k;
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.b(this.f, interfaceC0095au)) {
                if (interfaceC0095au instanceof InterfaceC0198dq) {
                    InterfaceC0198dq interfaceC0198dq = (InterfaceC0198dq) interfaceC0095au;
                    int iK = interfaceC0198dq.k();
                    if (iK == 1) {
                        this.h = iK;
                        this.i = interfaceC0198dq;
                        this.g = EnumC0589on.COMPLETE;
                        e();
                        return;
                    }
                    if (iK == 2) {
                        this.h = iK;
                        this.i = interfaceC0198dq;
                        interfaceC0095au.d(this.c);
                        return;
                    }
                }
                this.i = new C0702rt(this.c);
                interfaceC0095au.d(this.c);
            }
        }

        public final void k(b<T> bVar) {
            b<T>[] bVarArr;
            while (true) {
                AtomicReference<b<T>[]> atomicReference = this.d;
                b<T>[] bVarArr2 = atomicReference.get();
                int length = bVarArr2.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (bVarArr2[i].equals(bVar)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr = j;
                } else {
                    b<T>[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr2, 0, bVarArr3, 0, i);
                    System.arraycopy(bVarArr2, i + 1, bVarArr3, i, (length - i) - 1);
                    bVarArr = bVarArr3;
                }
                while (!atomicReference.compareAndSet(bVarArr2, bVarArr)) {
                    if (atomicReference.get() != bVarArr2) {
                    }
                }
                return;
            }
        }

        @Override // defpackage.We
        public final void onError(Throwable th) {
            if (this.g != null) {
                C0916xr.b(th);
            } else {
                this.g = new EnumC0589on.b(th);
                e();
            }
        }
    }

    public Ue(a aVar, Ve ve, AtomicReference atomicReference, int i) {
        this.e = aVar;
        this.b = ve;
        this.c = atomicReference;
        this.d = i;
    }

    @Override // defpackage.Me
    public final void c(We we) {
        this.e.a(we);
    }

    public final void d(V1 v1) {
        c<T> cVar;
        loop0: while (true) {
            AtomicReference<c<T>> atomicReference = this.c;
            cVar = atomicReference.get();
            if (cVar != null && !cVar.h()) {
                break;
            }
            c<T> cVar2 = new c<>(atomicReference, this.d);
            do {
                if (atomicReference.compareAndSet(cVar, cVar2)) {
                    cVar = cVar2;
                    break loop0;
                }
            } while (atomicReference.get() == cVar);
        }
        AtomicBoolean atomicBoolean = cVar.e;
        boolean z = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z = true;
        }
        try {
            v1.c = cVar;
            if (z) {
                this.b.b(cVar);
            }
        } catch (Throwable th) {
            C0505mb.J(th);
            throw Gd.a(th);
        }
    }
}
