package defpackage;

/* JADX INFO: renamed from: p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0606p4 extends Sg {
    public int u0 = 0;
    public boolean v0 = true;
    public int w0 = 0;
    public boolean x0 = false;

    @Override // defpackage.C0648qa
    public final boolean A() {
        return this.x0;
    }

    @Override // defpackage.C0648qa
    public final boolean B() {
        return this.x0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.t0;
            if (i4 >= i) {
                break;
            }
            C0648qa c0648qa = this.s0[i4];
            if ((this.v0 || c0648qa.c()) && ((((i2 = this.u0) == 0 || i2 == 1) && !c0648qa.A()) || (((i3 = this.u0) == 2 || i3 == 3) && !c0648qa.B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.t0; i5++) {
            C0648qa c0648qa2 = this.s0[i5];
            if (this.v0 || c0648qa2.c()) {
                if (!z2) {
                    int i6 = this.u0;
                    if (i6 == 0) {
                        iMax = c0648qa2.i(2).d();
                    } else if (i6 == 1) {
                        iMax = c0648qa2.i(4).d();
                    } else if (i6 == 2) {
                        iMax = c0648qa2.i(3).d();
                    } else if (i6 == 3) {
                        iMax = c0648qa2.i(5).d();
                    }
                    z2 = true;
                }
                int i7 = this.u0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, c0648qa2.i(2).d());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, c0648qa2.i(4).d());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, c0648qa2.i(3).d());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, c0648qa2.i(5).d());
                }
            }
        }
        int i8 = iMax + this.w0;
        int i9 = this.u0;
        if (i9 == 0 || i9 == 1) {
            J(i8, i8);
        } else {
            K(i8, i8);
        }
        this.x0 = true;
        return true;
    }

    public final int U() {
        int i = this.u0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.C0648qa
    public final void b(Gj gj, boolean z) {
        boolean z2;
        int i;
        int i2;
        C0540na[] c0540naArr = this.S;
        C0540na c0540na = this.K;
        c0540naArr[0] = c0540na;
        C0540na c0540na2 = this.L;
        int i3 = 2;
        c0540naArr[2] = c0540na2;
        C0540na c0540na3 = this.M;
        c0540naArr[1] = c0540na3;
        C0540na c0540na4 = this.N;
        c0540naArr[3] = c0540na4;
        for (C0540na c0540na5 : c0540naArr) {
            c0540na5.i = gj.k(c0540na5);
        }
        int i4 = this.u0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        C0540na c0540na6 = c0540naArr[i4];
        if (!this.x0) {
            T();
        }
        if (this.x0) {
            this.x0 = false;
            int i5 = this.u0;
            if (i5 == 0 || i5 == 1) {
                gj.d(c0540na.i, this.a0);
                gj.d(c0540na3.i, this.a0);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    gj.d(c0540na2.i, this.b0);
                    gj.d(c0540na4.i, this.b0);
                    return;
                }
                return;
            }
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.t0) {
                z2 = false;
                break;
            }
            C0648qa c0648qa = this.s0[i6];
            if ((this.v0 || c0648qa.c()) && ((((i2 = this.u0) == 0 || i2 == 1) && c0648qa.r0[0] == 3 && c0648qa.K.f != null && c0648qa.M.f != null) || ((i2 == 2 || i2 == 3) && c0648qa.r0[1] == 3 && c0648qa.L.f != null && c0648qa.N.f != null))) {
                z2 = true;
                break;
            }
            i6++;
        }
        boolean z3 = c0540na.g() || c0540na3.g();
        boolean z4 = c0540na2.g() || c0540na4.g();
        int i7 = (z2 || !(((i = this.u0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.t0) {
            C0648qa c0648qa2 = this.s0[i8];
            if (this.v0 || c0648qa2.c()) {
                C0487lt c0487ltK = gj.k(c0648qa2.S[this.u0]);
                int i9 = this.u0;
                C0540na c0540na7 = c0648qa2.S[i9];
                c0540na7.i = c0487ltK;
                C0540na c0540na8 = c0540na7.f;
                int i10 = (c0540na8 == null || c0540na8.d != this) ? 0 : c0540na7.g;
                if (i9 == 0 || i9 == i3) {
                    C0487lt c0487lt = c0540na6.i;
                    int i11 = this.w0 - i10;
                    C0569o3 c0569o3L = gj.l();
                    C0487lt c0487ltM = gj.m();
                    c0487ltM.e = 0;
                    c0569o3L.d(c0487lt, c0487ltK, c0487ltM, i11);
                    gj.c(c0569o3L);
                } else {
                    C0487lt c0487lt2 = c0540na6.i;
                    int i12 = this.w0 + i10;
                    C0569o3 c0569o3L2 = gj.l();
                    C0487lt c0487ltM2 = gj.m();
                    c0487ltM2.e = 0;
                    c0569o3L2.c(c0487lt2, c0487ltK, c0487ltM2, i12);
                    gj.c(c0569o3L2);
                }
                gj.e(c0540na6.i, c0487ltK, this.w0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.u0;
        if (i13 == 0) {
            gj.e(c0540na3.i, c0540na.i, 0, 8);
            gj.e(c0540na.i, this.V.M.i, 0, 4);
            gj.e(c0540na.i, this.V.K.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            gj.e(c0540na.i, c0540na3.i, 0, 8);
            gj.e(c0540na.i, this.V.K.i, 0, 4);
            gj.e(c0540na.i, this.V.M.i, 0, 0);
        } else if (i13 == 2) {
            gj.e(c0540na4.i, c0540na2.i, 0, 8);
            gj.e(c0540na2.i, this.V.N.i, 0, 4);
            gj.e(c0540na2.i, this.V.L.i, 0, 0);
        } else if (i13 == 3) {
            gj.e(c0540na2.i, c0540na4.i, 0, 8);
            gj.e(c0540na2.i, this.V.L.i, 0, 4);
            gj.e(c0540na2.i, this.V.N.i, 0, 0);
        }
    }

    @Override // defpackage.C0648qa
    public final boolean c() {
        return true;
    }

    @Override // defpackage.C0648qa
    public final String toString() {
        String strD = Yt.d(new StringBuilder("[Barrier] "), this.j0, " {");
        for (int i = 0; i < this.t0; i++) {
            C0648qa c0648qa = this.s0[i];
            if (i > 0) {
                strD = V0.q(strD, ", ");
            }
            strD = strD + c0648qa.j0;
        }
        return V0.q(strD, "}");
    }
}
