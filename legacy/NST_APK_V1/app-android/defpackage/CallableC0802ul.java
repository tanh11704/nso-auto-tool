package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ul, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaybeFromCallable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class CallableC0802ul<T> extends AbstractC0730sl<T> implements Callable<T> {
    public final Callable<? extends T> b;

    public CallableC0802ul(J2 j2) {
        this.b = j2;
    }

    @Override // defpackage.AbstractC0730sl
    public final void b(InterfaceC0838vl<? super T> interfaceC0838vl) {
        C0880wr c0880wr = new C0880wr(C0689rg.b);
        interfaceC0838vl.onSubscribe(c0880wr);
        if (c0880wr.a()) {
            return;
        }
        try {
            T tCall = this.b.call();
            if (c0880wr.a()) {
                return;
            }
            if (tCall == null) {
                interfaceC0838vl.a();
            } else {
                interfaceC0838vl.onSuccess(tCall);
            }
        } catch (Throwable th) {
            C0505mb.J(th);
            if (c0880wr.a()) {
                C0916xr.b(th);
            } else {
                interfaceC0838vl.onError(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final T call() {
        return this.b.call();
    }
}
