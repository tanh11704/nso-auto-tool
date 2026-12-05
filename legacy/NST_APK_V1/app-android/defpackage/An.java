package defpackage;

/* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class An<T, K> extends B<T, T> {
    public final InterfaceC0224eg<? super T, K> d;
    public final C4<? super K, ? super K> e;

    /* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
    public static final class a<T, K> extends AbstractC0857w4<T, T> {
        public final InterfaceC0224eg<? super T, K> f;
        public final C4<? super K, ? super K> g;
        public K h;
        public boolean i;

        public a(Fn<? super T> fn, InterfaceC0224eg<? super T, K> interfaceC0224eg, C4<? super K, ? super K> c4) {
            super(fn);
            this.f = interfaceC0224eg;
            this.g = c4;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.Fn
        public final void b(T t) {
            if (this.e) {
                return;
            }
            Fn<? super R> fn = this.b;
            try {
                K kMo0apply = this.f.mo0apply(t);
                if (this.i) {
                    C4<? super K, ? super K> c4 = this.g;
                    K k = this.h;
                    ((C0840vn.a) c4).getClass();
                    boolean zA = C0840vn.a(k, kMo0apply);
                    this.h = kMo0apply;
                    if (zA) {
                        return;
                    }
                } else {
                    this.i = true;
                    this.h = kMo0apply;
                }
                fn.b((Object) t);
            } catch (Throwable th) {
                C0505mb.J(th);
                this.c.c();
                onError(th);
            }
        }

        @Override // defpackage.Ns
        public final T h() {
            while (true) {
                T tH = this.d.h();
                if (tH == null) {
                    return null;
                }
                K kMo0apply = this.f.mo0apply(tH);
                if (!this.i) {
                    this.i = true;
                    this.h = kMo0apply;
                    return tH;
                }
                K k = this.h;
                ((C0840vn.a) this.g).getClass();
                if (!C0840vn.a(k, kMo0apply)) {
                    this.h = kMo0apply;
                    return tH;
                }
                this.h = kMo0apply;
            }
        }

        @Override // defpackage.AbstractC0857w4, defpackage.InterfaceC0163cq
        public final int k() {
            return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public An(Cn cn) {
        super(cn);
        C0689rg.d dVar = C0689rg.a;
        C0840vn.a aVar = C0840vn.a;
        this.d = dVar;
        this.e = aVar;
    }

    @Override // defpackage.AbstractC0713s4
    public final void m(Fn<? super T> fn) {
        this.c.k(new a(fn, this.d, this.e));
    }
}
