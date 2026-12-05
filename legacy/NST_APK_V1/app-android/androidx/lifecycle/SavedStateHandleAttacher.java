package androidx.lifecycle;

import defpackage.Cj;
import defpackage.Ir;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class SavedStateHandleAttacher implements d {
    public final Ir a;

    public SavedStateHandleAttacher(Ir ir) {
        this.a = ir;
    }

    @Override // androidx.lifecycle.d
    public final void d(Cj cj, c.b bVar) {
        if (bVar != c.b.ON_CREATE) {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + bVar).toString());
        }
        cj.getLifecycle().c(this);
        Ir ir = this.a;
        if (ir.b) {
            return;
        }
        ir.c = ir.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        ir.b = true;
    }
}
