package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: HelperWidget.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Sg extends C0648qa {
    public C0648qa[] s0 = new C0648qa[4];
    public int t0 = 0;

    public final void R(int i, Jy jy, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.t0; i2++) {
            C0648qa c0648qa = this.s0[i2];
            ArrayList<C0648qa> arrayList2 = jy.a;
            if (!arrayList2.contains(c0648qa)) {
                arrayList2.add(c0648qa);
            }
        }
        for (int i3 = 0; i3 < this.t0; i3++) {
            C0977zg.a(this.s0[i3], i, arrayList, jy);
        }
    }

    public void S() {
    }
}
