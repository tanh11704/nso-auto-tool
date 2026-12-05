package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleObserveOn.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vs<T> extends Ps<T> {
    public final Ps a;
    public final Sr b;

    /* JADX INFO: compiled from: SingleObserveOn.java */
    public static final class a<T> extends AtomicReference<InterfaceC0865wc> implements Ws<T>, InterfaceC0865wc, Runnable {
        public final Ws<? super T> b;
        public final Sr c;
        public T d;
        public Throwable e;

        public a(Ws<? super T> ws, Sr sr) {
            this.b = ws;
            this.c = sr;
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
        }

        @Override // defpackage.Ws
        public final void onError(Throwable th) {
            this.e = th;
            EnumC0973zc.d(this, this.c.b(this));
        }

        @Override // defpackage.Ws
        public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
            if (EnumC0973zc.e(this, interfaceC0865wc)) {
                this.b.onSubscribe(this);
            }
        }

        @Override // defpackage.Ws
        public final void onSuccess(T t) {
            this.d = t;
            EnumC0973zc.d(this, this.c.b(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th = this.e;
            Ws<? super T> ws = this.b;
            if (th != null) {
                ws.onError(th);
            } else {
                ws.onSuccess(this.d);
            }
        }
    }

    public Vs(Ps ps, Sr sr) {
        this.a = ps;
        this.b = sr;
    }

    @Override // defpackage.Ps
    public final void c(Ws<? super T> ws) {
        this.a.b(new a(ws, this.b));
    }
}
