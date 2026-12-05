package androidx.lifecycle;

import defpackage.Cj;
import defpackage.Gr;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
final class SavedStateHandleController implements d {
    public final String a;
    public boolean b = false;
    public final Gr c;

    public SavedStateHandleController(String str, Gr gr) {
        this.a = str;
        this.c = gr;
    }

    @Override // androidx.lifecycle.d
    public final void d(Cj cj, c.b bVar) {
        if (bVar == c.b.ON_DESTROY) {
            this.b = false;
            cj.getLifecycle().c(this);
        }
    }
}
