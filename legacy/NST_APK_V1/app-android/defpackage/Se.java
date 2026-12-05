package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import javax.microedition.media.control.StopTimeControl;

/* JADX INFO: compiled from: FlowableObserveOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Se<T> extends AbstractC0744t<T, T> {
    public final Sr c;
    public final boolean d;
    public final int e;

    /* JADX INFO: compiled from: FlowableObserveOn.java */
    public static abstract class a<T> extends AbstractC0929y4<T> implements We<T>, Runnable {
        public final Sr.b b;
        public final boolean c;
        public final int d;
        public final int e;
        public final AtomicLong f = new AtomicLong();
        public InterfaceC0095au g;
        public Ns<T> h;
        public volatile boolean i;
        public volatile boolean j;
        public Throwable k;
        public int l;
        public long m;
        public boolean n;

        public a(Sr.b bVar, boolean z, int i) {
            this.b = bVar;
            this.c = z;
            this.d = i;
            this.e = i - (i >> 2);
        }

        @Override // defpackage.We
        public final void a() {
            if (this.j) {
                return;
            }
            this.j = true;
            o();
        }

        @Override // defpackage.We
        public final void b(T t) {
            if (this.j) {
                return;
            }
            if (this.l == 2) {
                o();
                return;
            }
            if (!this.h.e(t)) {
                this.g.cancel();
                this.k = new C0480lm("Queue is full?!");
                this.j = true;
            }
            o();
        }

        public final boolean c(boolean z, boolean z2, We we) {
            if (this.i) {
                clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.c) {
                if (!z2) {
                    return false;
                }
                this.i = true;
                Throwable th = this.k;
                if (th != null) {
                    we.onError(th);
                } else {
                    we.a();
                }
                this.b.c();
                return true;
            }
            Throwable th2 = this.k;
            if (th2 != null) {
                this.i = true;
                clear();
                we.onError(th2);
                this.b.c();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.i = true;
            we.a();
            this.b.c();
            return true;
        }

        @Override // defpackage.InterfaceC0095au
        public final void cancel() {
            if (this.i) {
                return;
            }
            this.i = true;
            this.g.cancel();
            this.b.c();
            if (getAndIncrement() == 0) {
                this.h.clear();
            }
        }

        @Override // defpackage.Ns
        public final void clear() {
            this.h.clear();
        }

        @Override // defpackage.InterfaceC0095au
        public final void d(long j) {
            if (EnumC0132bu.c(j)) {
                C0548ni.a(this.f, j);
                o();
            }
        }

        @Override // defpackage.Ns
        public final boolean isEmpty() {
            return this.h.isEmpty();
        }

        @Override // defpackage.InterfaceC0163cq
        public final int k() {
            this.n = true;
            return 2;
        }

        public abstract void l();

        public abstract void m();

        public abstract void n();

        public final void o() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.b.a(this);
        }

        @Override // defpackage.We
        public final void onError(Throwable th) {
            if (this.j) {
                C0916xr.b(th);
                return;
            }
            this.k = th;
            this.j = true;
            o();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.n) {
                m();
            } else if (this.l == 1) {
                n();
            } else {
                l();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableObserveOn.java */
    public static final class b<T> extends a<T> {
        public final U9<? super T> o;
        public long p;

        public b(U9<? super T> u9, Sr.b bVar, boolean z, int i) {
            super(bVar, z, i);
            this.o = u9;
        }

        @Override // defpackage.Ns
        public final T h() {
            T tH = this.h.h();
            if (tH != null && this.l != 1) {
                long j = this.p + 1;
                if (j == this.e) {
                    this.p = 0L;
                    this.g.d(j);
                } else {
                    this.p = j;
                }
            }
            return tH;
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.e(this.g, interfaceC0095au)) {
                this.g = interfaceC0095au;
                if (interfaceC0095au instanceof InterfaceC0198dq) {
                    InterfaceC0198dq interfaceC0198dq = (InterfaceC0198dq) interfaceC0095au;
                    int iK = interfaceC0198dq.k();
                    if (iK == 1) {
                        this.l = 1;
                        this.h = interfaceC0198dq;
                        this.j = true;
                        this.o.i(this);
                        return;
                    }
                    if (iK == 2) {
                        this.l = 2;
                        this.h = interfaceC0198dq;
                        this.o.i(this);
                        interfaceC0095au.d(this.d);
                        return;
                    }
                }
                this.h = new C0702rt(this.d);
                this.o.i(this);
                interfaceC0095au.d(this.d);
            }
        }

        @Override // Se.a
        public final void l() {
            U9<? super T> u9 = this.o;
            Ns<T> ns = this.h;
            long j = this.m;
            long j2 = this.p;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.f.get();
                while (j != j3) {
                    boolean z = this.j;
                    try {
                        boolean z2 = ns.h() == null;
                        if (c(z, z2, u9)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        if (u9.f()) {
                            j++;
                        }
                        j2++;
                        if (j2 == this.e) {
                            this.g.d(j2);
                            j2 = 0;
                        }
                    } catch (Throwable th) {
                        C0505mb.J(th);
                        this.i = true;
                        this.g.cancel();
                        ns.clear();
                        u9.onError(th);
                        this.b.c();
                        return;
                    }
                }
                if (j == j3 && c(this.j, ns.isEmpty(), u9)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.m = j;
                    this.p = j2;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // Se.a
        public final void m() {
            int iAddAndGet = 1;
            while (!this.i) {
                boolean z = this.j;
                this.o.b(null);
                if (z) {
                    this.i = true;
                    Throwable th = this.k;
                    if (th != null) {
                        this.o.onError(th);
                    } else {
                        this.o.a();
                    }
                    this.b.c();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Se.a
        public final void n() {
            U9<? super T> u9 = this.o;
            Ns<T> ns = this.h;
            long j = this.m;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.f.get();
                while (j != j2) {
                    try {
                        T tH = ns.h();
                        if (this.i) {
                            return;
                        }
                        if (tH == null) {
                            this.i = true;
                            u9.a();
                            this.b.c();
                            return;
                        } else if (u9.f()) {
                            j++;
                        }
                    } catch (Throwable th) {
                        C0505mb.J(th);
                        this.i = true;
                        this.g.cancel();
                        u9.onError(th);
                        this.b.c();
                        return;
                    }
                }
                if (this.i) {
                    return;
                }
                if (ns.isEmpty()) {
                    this.i = true;
                    u9.a();
                    this.b.c();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.m = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowableObserveOn.java */
    public static final class c<T> extends a<T> {
        public final We o;

        public c(We we, Sr.b bVar, boolean z, int i) {
            super(bVar, z, i);
            this.o = we;
        }

        @Override // defpackage.Ns
        public final T h() {
            T tH = this.h.h();
            if (tH != null && this.l != 1) {
                long j = this.m + 1;
                if (j == this.e) {
                    this.m = 0L;
                    this.g.d(j);
                } else {
                    this.m = j;
                }
            }
            return tH;
        }

        @Override // defpackage.We
        public final void i(InterfaceC0095au interfaceC0095au) {
            if (EnumC0132bu.e(this.g, interfaceC0095au)) {
                this.g = interfaceC0095au;
                if (interfaceC0095au instanceof InterfaceC0198dq) {
                    InterfaceC0198dq interfaceC0198dq = (InterfaceC0198dq) interfaceC0095au;
                    int iK = interfaceC0198dq.k();
                    if (iK == 1) {
                        this.l = 1;
                        this.h = interfaceC0198dq;
                        this.j = true;
                        this.o.i(this);
                        return;
                    }
                    if (iK == 2) {
                        this.l = 2;
                        this.h = interfaceC0198dq;
                        this.o.i(this);
                        interfaceC0095au.d(this.d);
                        return;
                    }
                }
                this.h = new C0702rt(this.d);
                this.o.i(this);
                interfaceC0095au.d(this.d);
            }
        }

        @Override // Se.a
        public final void l() {
            We we = this.o;
            Ns<T> ns = this.h;
            long j = this.m;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f.get();
                while (j != jAddAndGet) {
                    boolean z = this.j;
                    try {
                        T tH = ns.h();
                        boolean z2 = tH == null;
                        if (c(z, z2, we)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        we.b(tH);
                        j++;
                        if (j == this.e) {
                            if (jAddAndGet != StopTimeControl.RESET) {
                                jAddAndGet = this.f.addAndGet(-j);
                            }
                            this.g.d(j);
                            j = 0;
                        }
                    } catch (Throwable th) {
                        C0505mb.J(th);
                        this.i = true;
                        this.g.cancel();
                        ns.clear();
                        we.onError(th);
                        this.b.c();
                        return;
                    }
                }
                if (j == jAddAndGet && c(this.j, ns.isEmpty(), we)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.m = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // Se.a
        public final void m() {
            int iAddAndGet = 1;
            while (!this.i) {
                boolean z = this.j;
                this.o.b(null);
                if (z) {
                    this.i = true;
                    Throwable th = this.k;
                    if (th != null) {
                        this.o.onError(th);
                    } else {
                        this.o.a();
                    }
                    this.b.c();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Se.a
        public final void n() {
            We we = this.o;
            Ns<T> ns = this.h;
            long j = this.m;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.f.get();
                while (j != j2) {
                    try {
                        T tH = ns.h();
                        if (this.i) {
                            return;
                        }
                        if (tH == null) {
                            this.i = true;
                            we.a();
                            this.b.c();
                            return;
                        }
                        we.b(tH);
                        j++;
                    } catch (Throwable th) {
                        C0505mb.J(th);
                        this.i = true;
                        this.g.cancel();
                        we.onError(th);
                        this.b.c();
                        return;
                    }
                }
                if (this.i) {
                    return;
                }
                if (ns.isEmpty()) {
                    this.i = true;
                    we.a();
                    this.b.c();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.m = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }
    }

    public Se(Xe xe, Md md, int i) {
        super(xe);
        this.c = md;
        this.d = false;
        this.e = i;
    }

    @Override // defpackage.Me
    public final void c(We we) {
        Sr.b bVarA = this.c.a();
        boolean z = we instanceof U9;
        int i = this.e;
        boolean z2 = this.d;
        Me<T> me = this.b;
        if (z) {
            me.b(new b((U9) we, bVarA, z2, i));
        } else {
            me.b(new c(we, bVarA, z2, i));
        }
    }
}
