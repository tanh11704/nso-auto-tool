package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: xa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConsumerSingleObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0899xa<T> extends AtomicReference<InterfaceC0865wc> implements Ws<T>, InterfaceC0865wc {
    public final InterfaceC0827va<? super T> b;
    public final InterfaceC0827va<? super Throwable> c;

    public C0899xa(InterfaceC0827va<? super T> interfaceC0827va, InterfaceC0827va<? super Throwable> interfaceC0827va2) {
        this.b = interfaceC0827va;
        this.c = interfaceC0827va2;
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        EnumC0973zc.a(this);
    }

    @Override // defpackage.Ws
    public final void onError(Throwable th) {
        lazySet(EnumC0973zc.DISPOSED);
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            C0505mb.J(th2);
            C0916xr.b(new P9(th, th2));
        }
    }

    @Override // defpackage.Ws
    public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        EnumC0973zc.e(this, interfaceC0865wc);
    }

    @Override // defpackage.Ws
    public final void onSuccess(T t) {
        lazySet(EnumC0973zc.DISPOSED);
        try {
            this.b.accept(t);
        } catch (Throwable th) {
            C0505mb.J(th);
            C0916xr.b(th);
        }
    }
}
