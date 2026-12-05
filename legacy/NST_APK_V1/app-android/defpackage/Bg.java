package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Bg extends C0648qa {
    public float s0 = -1.0f;
    public int t0 = -1;
    public int u0 = -1;
    public C0540na v0 = this.L;
    public int w0 = 0;
    public boolean x0;

    public Bg() {
        this.T.clear();
        this.T.add(this.v0);
        int length = this.S.length;
        for (int i = 0; i < length; i++) {
            this.S[i] = this.v0;
        }
    }

    @Override // defpackage.C0648qa
    public final boolean A() {
        return this.x0;
    }

    @Override // defpackage.C0648qa
    public final boolean B() {
        return this.x0;
    }

    @Override // defpackage.C0648qa
    public final void Q(Gj gj, boolean z) {
        if (this.V == null) {
            return;
        }
        C0540na c0540na = this.v0;
        gj.getClass();
        int iN = Gj.n(c0540na);
        if (this.w0 == 1) {
            this.a0 = iN;
            this.b0 = 0;
            L(this.V.k());
            O(0);
            return;
        }
        this.a0 = 0;
        this.b0 = iN;
        O(this.V.q());
        L(0);
    }

    public final void R(int i) {
        this.v0.l(i);
        this.x0 = true;
    }

    public final void S(int i) {
        if (this.w0 == i) {
            return;
        }
        this.w0 = i;
        ArrayList<C0540na> arrayList = this.T;
        arrayList.clear();
        if (this.w0 == 1) {
            this.v0 = this.K;
        } else {
            this.v0 = this.L;
        }
        arrayList.add(this.v0);
        C0540na[] c0540naArr = this.S;
        int length = c0540naArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c0540naArr[i2] = this.v0;
        }
    }

    @Override // defpackage.C0648qa
    public final void b(Gj gj, boolean z) {
        C0683ra c0683ra = (C0683ra) this.V;
        if (c0683ra == null) {
            return;
        }
        Object objI = c0683ra.i(2);
        Object objI2 = c0683ra.i(4);
        C0648qa c0648qa = this.V;
        boolean z2 = c0648qa != null && c0648qa.r0[0] == 2;
        if (this.w0 == 0) {
            objI = c0683ra.i(3);
            objI2 = c0683ra.i(5);
            C0648qa c0648qa2 = this.V;
            z2 = c0648qa2 != null && c0648qa2.r0[1] == 2;
        }
        if (this.x0) {
            C0540na c0540na = this.v0;
            if (c0540na.c) {
                C0487lt c0487ltK = gj.k(c0540na);
                gj.d(c0487ltK, this.v0.d());
                if (this.t0 != -1) {
                    if (z2) {
                        gj.f(gj.k(objI2), c0487ltK, 0, 5);
                    }
                } else if (this.u0 != -1 && z2) {
                    C0487lt c0487ltK2 = gj.k(objI2);
                    gj.f(c0487ltK, gj.k(objI), 0, 5);
                    gj.f(c0487ltK2, c0487ltK, 0, 5);
                }
                this.x0 = false;
                return;
            }
        }
        if (this.t0 != -1) {
            C0487lt c0487ltK3 = gj.k(this.v0);
            gj.e(c0487ltK3, gj.k(objI), this.t0, 8);
            if (z2) {
                gj.f(gj.k(objI2), c0487ltK3, 0, 5);
                return;
            }
            return;
        }
        if (this.u0 != -1) {
            C0487lt c0487ltK4 = gj.k(this.v0);
            C0487lt c0487ltK5 = gj.k(objI2);
            gj.e(c0487ltK4, c0487ltK5, -this.u0, 8);
            if (z2) {
                gj.f(c0487ltK4, gj.k(objI), 0, 5);
                gj.f(c0487ltK5, c0487ltK4, 0, 5);
                return;
            }
            return;
        }
        if (this.s0 != -1.0f) {
            C0487lt c0487ltK6 = gj.k(this.v0);
            C0487lt c0487ltK7 = gj.k(objI2);
            float f = this.s0;
            C0569o3 c0569o3L = gj.l();
            c0569o3L.d.j(c0487ltK6, -1.0f);
            c0569o3L.d.j(c0487ltK7, f);
            gj.c(c0569o3L);
        }
    }

    @Override // defpackage.C0648qa
    public final boolean c() {
        return true;
    }

    @Override // defpackage.C0648qa
    public final C0540na i(int i) {
        int iS = P5.s(i);
        if (iS != 1) {
            if (iS != 2) {
                if (iS != 3) {
                    if (iS != 4) {
                        return null;
                    }
                }
            }
            if (this.w0 == 0) {
                return this.v0;
            }
            return null;
        }
        if (this.w0 == 1) {
            return this.v0;
        }
        return null;
    }
}
