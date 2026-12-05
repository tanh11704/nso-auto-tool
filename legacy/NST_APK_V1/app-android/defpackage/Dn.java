package defpackage;

/* JADX INFO: compiled from: ObservableObserveOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Dn<T> extends B<T, T> {
    public final Sr d;
    public final boolean e;
    public final int f;

    /* JADX INFO: compiled from: ObservableObserveOn.java */
    public static final class a<T> extends AbstractC0893x4<T> implements Fn<T>, Runnable {
        public final Fn<? super T> b;
        public final Sr.b c;
        public final boolean d;
        public final int e;
        public Ns<T> f;
        public InterfaceC0865wc g;
        public Throwable h;
        public volatile boolean i;
        public volatile boolean j;
        public int k;
        public boolean l;

        public a(Fn<? super T> fn, Sr.b bVar, boolean z, int i) {
            this.b = fn;
            this.c = bVar;
            this.d = z;
            this.e = i;
        }

        @Override // defpackage.Fn
        public final void a() {
            if (this.i) {
                return;
            }
            this.i = true;
            if (getAndIncrement() == 0) {
                this.c.a(this);
            }
        }

        @Override // defpackage.Fn
        public final void b(T t) {
            if (this.i) {
                return;
            }
            if (this.k != 2) {
                this.f.e(t);
            }
            if (getAndIncrement() == 0) {
                this.c.a(this);
            }
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            if (this.j) {
                return;
            }
            this.j = true;
            this.g.c();
            this.c.c();
            if (getAndIncrement() == 0) {
                this.f.clear();
            }
        }

        @Override // defpackage.Ns
        public final void clear() {
            this.f.clear();
        }

        public final boolean d(boolean z, boolean z2, Fn<? super T> fn) {
            if (this.j) {
                this.f.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.h;
            if (this.d) {
                if (!z2) {
                    return false;
                }
                this.j = true;
                if (th != null) {
                    fn.onError(th);
                } else {
                    fn.a();
                }
                this.c.c();
                return true;
            }
            if (th != null) {
                this.j = true;
                this.f.clear();
                fn.onError(th);
                this.c.c();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.j = true;
            fn.a();
            this.c.c();
            return true;
        }

        @Override // defpackage.Ns
        public final T h() {
            return this.f.h();
        }

        @Override // defpackage.Ns
        public final boolean isEmpty() {
            return this.f.isEmpty();
        }

        @Override // defpackage.InterfaceC0163cq
        public final int k() {
            this.l = true;
            return 2;
        }

        @Override // defpackage.Fn
        public final void onError(Throwable th) {
            if (this.i) {
                C0916xr.b(th);
                return;
            }
            this.h = th;
            this.i = true;
            if (getAndIncrement() == 0) {
                this.c.a(this);
            }
        }

        @Override // defpackage.Fn
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            if (EnumC0973zc.f(this.g, interfaceC0865wc)) {
                this.g = interfaceC0865wc;
                if (interfaceC0865wc instanceof InterfaceC0128bq) {
                    InterfaceC0128bq interfaceC0128bq = (InterfaceC0128bq) interfaceC0865wc;
                    int iK = interfaceC0128bq.k();
                    if (iK == 1) {
                        this.k = iK;
                        this.f = interfaceC0128bq;
                        this.i = true;
                        this.b.onSubscribe(this);
                        if (getAndIncrement() == 0) {
                            this.c.a(this);
                            return;
                        }
                        return;
                    }
                    if (iK == 2) {
                        this.k = iK;
                        this.f = interfaceC0128bq;
                        this.b.onSubscribe(this);
                        return;
                    }
                }
                this.f = new C0738st(this.e);
                this.b.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.l) {
                int iAddAndGet = 1;
                while (!this.j) {
                    boolean z = this.i;
                    Throwable th = this.h;
                    if (!this.d && z && th != null) {
                        this.j = true;
                        this.b.onError(this.h);
                        this.c.c();
                        return;
                    }
                    this.b.b(null);
                    if (z) {
                        this.j = true;
                        Throwable th2 = this.h;
                        if (th2 != null) {
                            this.b.onError(th2);
                        } else {
                            this.b.a();
                        }
                        this.c.c();
                        return;
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                return;
            }
            Ns<T> ns = this.f;
            Fn<? super T> fn = this.b;
            int iAddAndGet2 = 1;
            while (!d(this.i, ns.isEmpty(), fn)) {
                while (true) {
                    boolean z2 = this.i;
                    try {
                        T tH = ns.h();
                        boolean z3 = tH == null;
                        if (d(z2, z3, fn)) {
                            return;
                        }
                        if (z3) {
                            break;
                        } else {
                            fn.b(tH);
                        }
                    } catch (Throwable th3) {
                        C0505mb.J(th3);
                        this.j = true;
                        this.g.c();
                        ns.clear();
                        fn.onError(th3);
                        this.c.c();
                        return;
                    }
                }
                iAddAndGet2 = addAndGet(-iAddAndGet2);
                if (iAddAndGet2 == 0) {
                    return;
                }
            }
        }
    }

    public Dn(An an, Kg kg, int i) {
        super(an);
        this.d = kg;
        this.e = false;
        this.f = i;
    }

    @Override // defpackage.AbstractC0713s4
    public final void m(Fn<? super T> fn) {
        Sr sr = this.d;
        boolean z = sr instanceof C0705rw;
        AbstractC0713s4 abstractC0713s4 = this.c;
        if (z) {
            abstractC0713s4.k(fn);
        } else {
            abstractC0713s4.k(new a(fn, sr.a(), this.e, this.f));
        }
    }
}
