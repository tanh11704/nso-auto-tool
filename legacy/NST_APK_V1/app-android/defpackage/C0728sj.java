package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: sj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LambdaSubscriber.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0728sj<T> extends AtomicReference<InterfaceC0095au> implements We<T>, InterfaceC0095au, InterfaceC0865wc {
    public final InterfaceC0827va<? super T> b;
    public final InterfaceC0827va<? super Throwable> c;
    public final InterfaceC0673r0 d;
    public final InterfaceC0827va<? super InterfaceC0095au> e;

    public C0728sj(R2 r2, S2 s2) {
        C0689rg.a aVar = C0689rg.c;
        Re re = Re.INSTANCE;
        this.b = r2;
        this.c = s2;
        this.d = aVar;
        this.e = re;
    }

    @Override // defpackage.We
    public final void a() {
        InterfaceC0095au interfaceC0095au = get();
        EnumC0132bu enumC0132bu = EnumC0132bu.CANCELLED;
        if (interfaceC0095au != enumC0132bu) {
            lazySet(enumC0132bu);
            try {
                this.d.run();
            } catch (Throwable th) {
                C0505mb.J(th);
                C0916xr.b(th);
            }
        }
    }

    @Override // defpackage.We
    public final void b(T t) {
        if (e()) {
            return;
        }
        try {
            this.b.accept(t);
        } catch (Throwable th) {
            C0505mb.J(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        EnumC0132bu.a(this);
    }

    @Override // defpackage.InterfaceC0095au
    public final void cancel() {
        EnumC0132bu.a(this);
    }

    @Override // defpackage.InterfaceC0095au
    public final void d(long j) {
        get().d(j);
    }

    public final boolean e() {
        return get() == EnumC0132bu.CANCELLED;
    }

    @Override // defpackage.We
    public final void i(InterfaceC0095au interfaceC0095au) {
        if (EnumC0132bu.b(this, interfaceC0095au)) {
            try {
                this.e.accept(this);
            } catch (Throwable th) {
                C0505mb.J(th);
                interfaceC0095au.cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.We
    public final void onError(Throwable th) {
        InterfaceC0095au interfaceC0095au = get();
        EnumC0132bu enumC0132bu = EnumC0132bu.CANCELLED;
        if (interfaceC0095au == enumC0132bu) {
            C0916xr.b(th);
            return;
        }
        lazySet(enumC0132bu);
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            C0505mb.J(th2);
            C0916xr.b(new P9(th, th2));
        }
    }
}
