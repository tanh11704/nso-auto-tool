package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: qc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0650qc<T> extends Xr<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(C0650qc.class, "_decision");
    private volatile /* synthetic */ int _decision;

    @Override // defpackage.Xr, defpackage.Qi
    public final void f(Object obj) {
        g(obj);
    }

    @Override // defpackage.Xr, defpackage.Qi
    public final void g(Object obj) {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                Ga gaY = C0505mb.y(null);
                if (obj instanceof F9) {
                    obj = C0509mf.n(((F9) obj).a);
                }
                C0548ni.w(gaY, obj);
                return;
            }
        } while (!c.compareAndSet(this, 0, 2));
    }
}
