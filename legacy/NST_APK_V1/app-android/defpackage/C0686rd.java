package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: rd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmptyCompletableObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0686rd extends AtomicReference implements C9, InterfaceC0865wc {
    public final /* synthetic */ int b;

    public /* synthetic */ C0686rd(int i) {
        this.b = i;
    }

    @Override // defpackage.C9
    public void a() {
        lazySet(EnumC0973zc.DISPOSED);
    }

    public boolean b() {
        return EnumC0973zc.b((InterfaceC0865wc) get());
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        switch (this.b) {
            case 0:
                EnumC0973zc.a(this);
                break;
            default:
                EnumC0973zc.a(this);
                break;
        }
    }

    @Override // defpackage.C9
    public void onError(Throwable th) {
        lazySet(EnumC0973zc.DISPOSED);
        C0916xr.b(new Mn(th));
    }

    @Override // defpackage.C9
    public void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        EnumC0973zc.e(this, interfaceC0865wc);
    }

    public C0686rd(C0686rd c0686rd) {
        this.b = 1;
        lazySet(c0686rd);
    }
}
