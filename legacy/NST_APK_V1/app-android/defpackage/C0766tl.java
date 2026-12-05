package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: tl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaybeCallbackObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0766tl<T> extends AtomicReference<InterfaceC0865wc> implements InterfaceC0838vl<T>, InterfaceC0865wc {
    public final InterfaceC0827va<? super T> b;
    public final InterfaceC0827va<? super Throwable> c;
    public final InterfaceC0673r0 d;

    public C0766tl(R2 r2, S2 s2) {
        C0689rg.a aVar = C0689rg.c;
        this.b = r2;
        this.c = s2;
        this.d = aVar;
    }

    @Override // defpackage.InterfaceC0838vl
    public final void a() {
        lazySet(EnumC0973zc.DISPOSED);
        try {
            this.d.run();
        } catch (Throwable th) {
            C0505mb.J(th);
            C0916xr.b(th);
        }
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        EnumC0973zc.a(this);
    }

    @Override // defpackage.InterfaceC0838vl
    public final void onError(Throwable th) {
        lazySet(EnumC0973zc.DISPOSED);
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            C0505mb.J(th2);
            C0916xr.b(new P9(th, th2));
        }
    }

    @Override // defpackage.InterfaceC0838vl
    public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        EnumC0973zc.e(this, interfaceC0865wc);
    }

    @Override // defpackage.InterfaceC0838vl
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
