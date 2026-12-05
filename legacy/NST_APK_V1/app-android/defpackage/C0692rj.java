package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: rj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LambdaObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0692rj<T> extends AtomicReference<InterfaceC0865wc> implements Fn<T>, InterfaceC0865wc {
    public final InterfaceC0827va<? super T> b;
    public final InterfaceC0827va<? super Throwable> c;
    public final InterfaceC0673r0 d;
    public final InterfaceC0827va<? super InterfaceC0865wc> e;

    public C0692rj(C0062a3 c0062a3) {
        C0689rg.e eVar = C0689rg.e;
        C0689rg.a aVar = C0689rg.c;
        C0689rg.b bVar = C0689rg.d;
        this.b = c0062a3;
        this.c = eVar;
        this.d = aVar;
        this.e = bVar;
    }

    @Override // defpackage.Fn
    public final void a() {
        if (d()) {
            return;
        }
        lazySet(EnumC0973zc.DISPOSED);
        try {
            this.d.run();
        } catch (Throwable th) {
            C0505mb.J(th);
            C0916xr.b(th);
        }
    }

    @Override // defpackage.Fn
    public final void b(T t) {
        if (d()) {
            return;
        }
        try {
            this.b.accept(t);
        } catch (Throwable th) {
            C0505mb.J(th);
            get().c();
            onError(th);
        }
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        EnumC0973zc.a(this);
    }

    public final boolean d() {
        return get() == EnumC0973zc.DISPOSED;
    }

    @Override // defpackage.Fn
    public final void onError(Throwable th) {
        if (d()) {
            C0916xr.b(th);
            return;
        }
        lazySet(EnumC0973zc.DISPOSED);
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            C0505mb.J(th2);
            C0916xr.b(new P9(th, th2));
        }
    }

    @Override // defpackage.Fn
    public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        if (EnumC0973zc.e(this, interfaceC0865wc)) {
            try {
                this.e.accept(this);
            } catch (Throwable th) {
                C0505mb.J(th);
                interfaceC0865wc.c();
                onError(th);
            }
        }
    }
}
