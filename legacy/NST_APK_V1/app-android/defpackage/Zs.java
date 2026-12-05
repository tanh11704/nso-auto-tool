package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleSubscribeOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Zs<T> extends Ps<T> {
    public final Ps a;
    public final Sr b;

    /* JADX INFO: compiled from: SingleSubscribeOn.java */
    public static final class a<T> extends AtomicReference<InterfaceC0865wc> implements Ws<T>, InterfaceC0865wc, Runnable {
        public final Ws<? super T> b;
        public final C0686rd c = new C0686rd(1);
        public final Ps d;

        public a(Ws<? super T> ws, Ps ps) {
            this.b = ws;
            this.d = ps;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
            C0686rd c0686rd = this.c;
            c0686rd.getClass();
            EnumC0973zc.a(c0686rd);
        }

        @Override // defpackage.Ws
        public final void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.Ws
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            EnumC0973zc.e(this, interfaceC0865wc);
        }

        @Override // defpackage.Ws
        public final void onSuccess(T t) {
            this.b.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.d.b(this);
        }
    }

    public Zs(Ps ps, Sr sr) {
        this.a = ps;
        this.b = sr;
    }

    @Override // defpackage.Ps
    public final void c(Ws<? super T> ws) {
        a aVar = new a(ws, this.a);
        ws.onSubscribe(aVar);
        InterfaceC0865wc interfaceC0865wcB = this.b.b(aVar);
        C0686rd c0686rd = aVar.c;
        c0686rd.getClass();
        EnumC0973zc.d(c0686rd, interfaceC0865wcB);
    }
}
