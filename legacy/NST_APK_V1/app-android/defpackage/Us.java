package defpackage;

/* JADX INFO: compiled from: SingleMap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Us<T, R> extends Ps<R> {
    public final Ps a;
    public final InterfaceC0224eg<? super T, ? extends R> b;

    /* JADX INFO: compiled from: SingleMap.java */
    public static final class a<T, R> implements Ws<T> {
        public final Ws<? super R> b;
        public final InterfaceC0224eg<? super T, ? extends R> c;

        public a(Ws<? super R> ws, InterfaceC0224eg<? super T, ? extends R> interfaceC0224eg) {
            this.b = ws;
            this.c = interfaceC0224eg;
        }

        @Override // defpackage.Ws
        public final void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.Ws
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            this.b.onSubscribe(interfaceC0865wc);
        }

        @Override // defpackage.Ws
        public final void onSuccess(T t) {
            try {
                R rMo0apply = this.c.mo0apply(t);
                C0840vn.b("The mapper function returned a null value.", rMo0apply);
                this.b.onSuccess(rMo0apply);
            } catch (Throwable th) {
                C0505mb.J(th);
                onError(th);
            }
        }
    }

    public Us(Ps ps, InterfaceC0224eg<? super T, ? extends R> interfaceC0224eg) {
        this.a = ps;
        this.b = interfaceC0224eg;
    }

    @Override // defpackage.Ps
    public final void c(Ws<? super R> ws) {
        this.a.b(new a(ws, this.b));
    }
}
