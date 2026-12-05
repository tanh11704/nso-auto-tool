package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fi extends Oi {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(Fi.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;
    public final Uf<Throwable, C0505mb> f;

    public Fi(Pi pi) {
        this.f = pi;
    }

    @Override // defpackage.Uf
    public final /* bridge */ /* synthetic */ C0505mb d(Throwable th) {
        n(th);
        return C0505mb.p;
    }

    @Override // defpackage.H9
    public final void n(Throwable th) {
        if (g.compareAndSet(this, 0, 1)) {
            this.f.d(th);
        }
    }
}
