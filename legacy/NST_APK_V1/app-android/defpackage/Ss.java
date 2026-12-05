package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleCreate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ss<T> extends Ps<T> {
    public final Xs<T> a;

    /* JADX INFO: compiled from: SingleCreate.java */
    public static final class a<T> extends AtomicReference<InterfaceC0865wc> implements Ts<T>, InterfaceC0865wc {
        public final Ws<? super T> b;

        public a(Ws<? super T> ws) {
            this.b = ws;
        }

        public final void a(T t) {
            InterfaceC0865wc andSet;
            InterfaceC0865wc interfaceC0865wc = get();
            EnumC0973zc enumC0973zc = EnumC0973zc.DISPOSED;
            if (interfaceC0865wc == enumC0973zc || (andSet = getAndSet(enumC0973zc)) == enumC0973zc) {
                return;
            }
            Ws<? super T> ws = this.b;
            try {
                if (t == null) {
                    ws.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    ws.onSuccess(t);
                }
                if (andSet != null) {
                    andSet.c();
                }
            } catch (Throwable th) {
                if (andSet != null) {
                    andSet.c();
                }
                throw th;
            }
        }

        public final boolean b(Throwable th) {
            InterfaceC0865wc andSet;
            InterfaceC0865wc interfaceC0865wc = get();
            EnumC0973zc enumC0973zc = EnumC0973zc.DISPOSED;
            if (interfaceC0865wc == enumC0973zc || (andSet = getAndSet(enumC0973zc)) == enumC0973zc) {
                return false;
            }
            try {
                this.b.onError(th);
            } finally {
                if (andSet != null) {
                    andSet.c();
                }
            }
        }

        @Override // defpackage.InterfaceC0865wc
        public final void c() {
            EnumC0973zc.a(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return a.class.getSimpleName() + "{" + super.toString() + "}";
        }
    }

    public Ss(Xs<T> xs) {
        this.a = xs;
    }

    @Override // defpackage.Ps
    public final void c(Ws<? super T> ws) {
        a aVar = new a(ws);
        ws.onSubscribe(aVar);
        try {
            this.a.g(aVar);
        } catch (Throwable th) {
            C0505mb.J(th);
            if (aVar.b(th)) {
                return;
            }
            C0916xr.b(th);
        }
    }
}
