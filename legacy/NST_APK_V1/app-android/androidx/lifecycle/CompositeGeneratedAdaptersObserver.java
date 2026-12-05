package androidx.lifecycle;

import defpackage.Cj;
import java.util.HashMap;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class CompositeGeneratedAdaptersObserver implements d {
    public final b[] a;

    public CompositeGeneratedAdaptersObserver(b[] bVarArr) {
        this.a = bVarArr;
    }

    @Override // androidx.lifecycle.d
    public final void d(Cj cj, c.b bVar) {
        new HashMap();
        b[] bVarArr = this.a;
        for (b bVar2 : bVarArr) {
            bVar2.a();
        }
        for (b bVar3 : bVarArr) {
            bVar3.a();
        }
    }
}
