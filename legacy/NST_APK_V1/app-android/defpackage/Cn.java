package defpackage;

/* JADX INFO: compiled from: ObservableMap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cn<T, U> extends B<T, U> {
    public final InterfaceC0224eg<? super T, ? extends U> d;

    /* JADX INFO: compiled from: ObservableMap.java */
    public static final class a<T, U> extends AbstractC0857w4<T, U> {
        public final InterfaceC0224eg<? super T, ? extends U> f;

        public a(Fn<? super U> fn, InterfaceC0224eg<? super T, ? extends U> interfaceC0224eg) {
            super(fn);
            this.f = interfaceC0224eg;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.Fn
        public final void b(T t) {
            if (this.e) {
                return;
            }
            Fn<? super R> fn = this.b;
            try {
                U uMo0apply = this.f.mo0apply(t);
                C0840vn.b("The mapper function returned a null value.", uMo0apply);
                fn.b((Object) uMo0apply);
            } catch (Throwable th) {
                C0505mb.J(th);
                this.c.c();
                onError(th);
            }
        }

        @Override // defpackage.Ns
        public final U h() {
            T tH = this.d.h();
            if (tH == null) {
                return null;
            }
            U uMo0apply = this.f.mo0apply(tH);
            C0840vn.b("The mapper function returned a null value.", uMo0apply);
            return uMo0apply;
        }
    }

    public Cn(C0984zn c0984zn, P5 p5) {
        super(c0984zn);
        this.d = p5;
    }

    @Override // defpackage.AbstractC0713s4
    public final void m(Fn<? super U> fn) {
        this.c.k(new a(fn, this.d));
    }
}
