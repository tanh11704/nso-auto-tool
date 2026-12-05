package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: xy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualLayout.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0923xy extends Sg {
    public int u0 = 0;
    public int v0 = 0;
    public int w0 = 0;
    public int x0 = 0;
    public int y0 = 0;
    public int z0 = 0;
    public boolean A0 = false;
    public int B0 = 0;
    public int C0 = 0;
    public final C0965z4.a D0 = new C0965z4.a();
    public C0965z4.b E0 = null;

    @Override // defpackage.Sg
    public final void S() {
        for (int i = 0; i < this.t0; i++) {
            C0648qa c0648qa = this.s0[i];
            if (c0648qa != null) {
                c0648qa.H = true;
            }
        }
    }

    public final void U(int i, int i2, int i3, int i4, C0648qa c0648qa) {
        C0965z4.b bVar;
        C0648qa c0648qa2;
        while (true) {
            bVar = this.E0;
            if (bVar != null || (c0648qa2 = this.V) == null) {
                break;
            } else {
                this.E0 = ((C0683ra) c0648qa2).w0;
            }
        }
        C0965z4.a aVar = this.D0;
        aVar.a = i;
        aVar.b = i3;
        aVar.c = i2;
        aVar.d = i4;
        ((ConstraintLayout.b) bVar).b(c0648qa, aVar);
        c0648qa.O(aVar.e);
        c0648qa.L(aVar.f);
        c0648qa.F = aVar.h;
        c0648qa.I(aVar.g);
    }

    public void T(int i, int i2, int i3, int i4) {
    }
}
