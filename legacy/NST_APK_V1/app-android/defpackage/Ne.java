package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableCreate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ne<T> extends Me<T> {
    public final Te<T> b;
    public final int c = 5;

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static final class b<T> extends a<T> {
        public final C0738st<T> d;
        public Throwable e;
        public volatile boolean f;
        public final AtomicInteger g;

        public b(We we, int i) {
            super(we);
            this.d = new C0738st<>(i);
            this.g = new AtomicInteger();
        }

        @Override // defpackage.InterfaceC0186dd
        public final void b(T t) {
            if (this.f || this.c.b()) {
                return;
            }
            if (t == null) {
                e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.d.e(t);
                k();
            }
        }

        @Override // Ne.a
        public final void f() {
            k();
        }

        @Override // Ne.a
        public final void h() {
            if (this.g.getAndIncrement() == 0) {
                this.d.clear();
            }
        }

        @Override // Ne.a
        public final boolean i(Throwable th) {
            if (this.f || this.c.b()) {
                return false;
            }
            this.e = th;
            this.f = true;
            k();
            return true;
        }

        public final void k() {
            if (this.g.getAndIncrement() != 0) {
                return;
            }
            We we = this.b;
            C0738st<T> c0738st = this.d;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.c.b()) {
                        c0738st.clear();
                        return;
                    }
                    boolean z = this.f;
                    T tH = c0738st.h();
                    boolean z2 = tH == null;
                    if (z && z2) {
                        Throwable th = this.e;
                        if (th != null) {
                            c(th);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    we.b(tH);
                    j2++;
                }
                if (j2 == j) {
                    if (this.c.b()) {
                        c0738st.clear();
                        return;
                    }
                    boolean z3 = this.f;
                    boolean zIsEmpty = c0738st.isEmpty();
                    if (z3 && zIsEmpty) {
                        Throwable th2 = this.e;
                        if (th2 != null) {
                            c(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    C0548ni.v(this, j2);
                }
                iAddAndGet = this.g.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static final class d<T> extends g<T> {
        public d(We we) {
            super(we);
        }

        @Override // Ne.g
        public final void k() {
            e(new C0480lm("create: could not emit value due to lack of requests"));
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static final class e<T> extends a<T> {
        public final AtomicReference<T> d;
        public Throwable e;
        public volatile boolean f;
        public final AtomicInteger g;

        public e(We we) {
            super(we);
            this.d = new AtomicReference<>();
            this.g = new AtomicInteger();
        }

        @Override // defpackage.InterfaceC0186dd
        public final void b(T t) {
            if (this.f || this.c.b()) {
                return;
            }
            if (t == null) {
                e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.d.set(t);
                k();
            }
        }

        @Override // Ne.a
        public final void f() {
            k();
        }

        @Override // Ne.a
        public final void h() {
            if (this.g.getAndIncrement() == 0) {
                this.d.lazySet(null);
            }
        }

        @Override // Ne.a
        public final boolean i(Throwable th) {
            if (this.f || this.c.b()) {
                return false;
            }
            this.e = th;
            this.f = true;
            k();
            return true;
        }

        public final void k() {
            if (this.g.getAndIncrement() != 0) {
                return;
            }
            We we = this.b;
            AtomicReference<T> atomicReference = this.d;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (this.c.b()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z = this.f;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z2 = andSet == null;
                    if (z && z2) {
                        Throwable th = this.e;
                        if (th != null) {
                            c(th);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    we.b(andSet);
                    j2++;
                }
                if (j2 == j) {
                    if (this.c.b()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z3 = this.f;
                    boolean z4 = atomicReference.get() == null;
                    if (z3 && z4) {
                        Throwable th2 = this.e;
                        if (th2 != null) {
                            c(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    C0548ni.v(this, j2);
                }
                iAddAndGet = this.g.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static final class f<T> extends a<T> {
        public f(We we) {
            super(we);
        }

        @Override // defpackage.InterfaceC0186dd
        public final void b(T t) {
            long j;
            if (this.c.b()) {
                return;
            }
            if (t == null) {
                e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            this.b.b(t);
            do {
                j = get();
                if (j == 0) {
                    return;
                }
            } while (!compareAndSet(j, j - 1));
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static abstract class g<T> extends a<T> {
        public g(We we) {
            super(we);
        }

        @Override // defpackage.InterfaceC0186dd
        public final void b(T t) {
            if (this.c.b()) {
                return;
            }
            if (t == null) {
                e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() == 0) {
                k();
            } else {
                this.b.b(t);
                C0548ni.v(this, 1L);
            }
        }

        public abstract void k();
    }

    public Ne(Ar ar) {
        this.b = ar;
    }

    @Override // defpackage.Me
    public final void c(We we) {
        a fVar;
        int iS = P5.s(this.c);
        if (iS == 0) {
            fVar = new f(we);
        } else if (iS == 1) {
            fVar = new d(we);
        } else if (iS != 3) {
            fVar = iS != 4 ? new b(we, Me.a) : new e(we);
        } else {
            fVar = new c(we);
        }
        we.i(fVar);
        try {
            ((Ar) this.b).a(fVar);
        } catch (Throwable th) {
            C0505mb.J(th);
            fVar.e(th);
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static abstract class a<T> extends AtomicLong implements Pe<T>, InterfaceC0095au {
        public final We b;
        public final C0686rd c = new C0686rd(1);

        public a(We we) {
            this.b = we;
        }

        public final void a() {
            C0686rd c0686rd = this.c;
            if (c0686rd.b()) {
                return;
            }
            try {
                this.b.a();
            } finally {
                c0686rd.c();
            }
        }

        public final boolean c(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            C0686rd c0686rd = this.c;
            if (c0686rd.b()) {
                return false;
            }
            try {
                this.b.onError(th);
                return true;
            } finally {
                c0686rd.c();
            }
        }

        @Override // defpackage.InterfaceC0095au
        public final void cancel() {
            this.c.c();
            h();
        }

        @Override // defpackage.InterfaceC0095au
        public final void d(long j) {
            if (EnumC0132bu.c(j)) {
                C0548ni.a(this, j);
                f();
            }
        }

        public final void e(Throwable th) {
            if (i(th)) {
                return;
            }
            C0916xr.b(th);
        }

        public boolean i(Throwable th) {
            return c(th);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public final String toString() {
            return getClass().getSimpleName() + "{" + super.toString() + "}";
        }

        public void f() {
        }

        public void h() {
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    public static final class c<T> extends g<T> {
        public c(We we) {
            super(we);
        }

        @Override // Ne.g
        public final void k() {
        }
    }
}
