package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Flow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ke extends C0923xy {
    public C0648qa[] c1;
    public int F0 = -1;
    public int G0 = -1;
    public int H0 = -1;
    public int I0 = -1;
    public int J0 = -1;
    public int K0 = -1;
    public float L0 = 0.5f;
    public float M0 = 0.5f;
    public float N0 = 0.5f;
    public float O0 = 0.5f;
    public float P0 = 0.5f;
    public float Q0 = 0.5f;
    public int R0 = 0;
    public int S0 = 0;
    public int T0 = 2;
    public int U0 = 2;
    public int V0 = 0;
    public int W0 = -1;
    public int X0 = 0;
    public final ArrayList<a> Y0 = new ArrayList<>();
    public C0648qa[] Z0 = null;
    public C0648qa[] a1 = null;
    public int[] b1 = null;
    public int d1 = 0;

    /* JADX INFO: compiled from: Flow.java */
    public class a {
        public int a;
        public C0540na d;
        public C0540na e;
        public C0540na f;
        public C0540na g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int q;
        public C0648qa b = null;
        public int c = 0;
        public int l = 0;
        public int m = 0;
        public int n = 0;
        public int o = 0;
        public int p = 0;

        public a(int i, C0540na c0540na, C0540na c0540na2, C0540na c0540na3, C0540na c0540na4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = c0540na;
            this.e = c0540na2;
            this.f = c0540na3;
            this.g = c0540na4;
            this.h = Ke.this.y0;
            this.i = Ke.this.u0;
            this.j = Ke.this.z0;
            this.k = Ke.this.v0;
            this.q = i2;
        }

        public final void a(C0648qa c0648qa) {
            int i = this.a;
            Ke ke = Ke.this;
            if (i == 0) {
                int iW = ke.W(c0648qa, this.q);
                if (c0648qa.r0[0] == 3) {
                    this.p++;
                    iW = 0;
                }
                this.l = iW + (c0648qa.i0 != 8 ? ke.R0 : 0) + this.l;
                int iV = ke.V(c0648qa, this.q);
                if (this.b == null || this.c < iV) {
                    this.b = c0648qa;
                    this.c = iV;
                    this.m = iV;
                }
            } else {
                int iW2 = ke.W(c0648qa, this.q);
                int iV2 = ke.V(c0648qa, this.q);
                if (c0648qa.r0[1] == 3) {
                    this.p++;
                    iV2 = 0;
                }
                this.m = iV2 + (c0648qa.i0 != 8 ? ke.S0 : 0) + this.m;
                if (this.b == null || this.c < iW2) {
                    this.b = c0648qa;
                    this.c = iW2;
                    this.l = iW2;
                }
            }
            this.o++;
        }

        public final void b(int i, boolean z, boolean z2) {
            Ke ke;
            int i2;
            int i3;
            C0648qa c0648qa;
            int i4;
            float f;
            int i5;
            int i6;
            int i7 = this.o;
            int i8 = 0;
            while (true) {
                ke = Ke.this;
                if (i8 >= i7 || (i6 = this.n + i8) >= ke.d1) {
                    break;
                }
                C0648qa c0648qa2 = ke.c1[i6];
                if (c0648qa2 != null) {
                    c0648qa2.D();
                }
                i8++;
            }
            if (i7 == 0 || this.b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = this.n + (z ? (i7 - 1) - i11 : i11);
                if (i12 >= ke.d1) {
                    break;
                }
                C0648qa c0648qa3 = ke.c1[i12];
                if (c0648qa3 != null && c0648qa3.i0 == 0) {
                    if (i9 == -1) {
                        i9 = i11;
                    }
                    i10 = i11;
                }
            }
            if (this.a != 0) {
                C0648qa c0648qa4 = this.b;
                c0648qa4.k0 = ke.F0;
                int i13 = this.h;
                if (i > 0) {
                    i13 += ke.R0;
                }
                C0540na c0540na = c0648qa4.K;
                C0540na c0540na2 = c0648qa4.M;
                if (z) {
                    c0540na2.a(this.f, i13);
                    if (z2) {
                        c0540na.a(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.d.K.a(c0540na2, 0);
                    }
                } else {
                    c0540na.a(this.d, i13);
                    if (z2) {
                        c0540na2.a(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.d.M.a(c0540na, 0);
                    }
                }
                C0648qa c0648qa5 = null;
                for (int i14 = 0; i14 < i7; i14++) {
                    int i15 = this.n + i14;
                    if (i15 >= ke.d1) {
                        return;
                    }
                    C0648qa c0648qa6 = ke.c1[i15];
                    if (c0648qa6 != null) {
                        C0540na c0540na3 = c0648qa6.L;
                        if (i14 == 0) {
                            c0648qa6.f(c0540na3, this.e, this.i);
                            int i16 = ke.G0;
                            float f2 = ke.M0;
                            if (this.n == 0) {
                                i3 = ke.I0;
                                i2 = -1;
                                if (i3 != -1) {
                                    f2 = ke.O0;
                                }
                                c0648qa6.l0 = i3;
                                c0648qa6.g0 = f2;
                            } else {
                                i2 = -1;
                            }
                            if (!z2 || (i3 = ke.K0) == i2) {
                                i3 = i16;
                            } else {
                                f2 = ke.Q0;
                            }
                            c0648qa6.l0 = i3;
                            c0648qa6.g0 = f2;
                        }
                        if (i14 == i7 - 1) {
                            c0648qa6.f(c0648qa6.N, this.g, this.k);
                        }
                        if (c0648qa5 != null) {
                            int i17 = ke.S0;
                            C0540na c0540na4 = c0648qa5.N;
                            c0540na3.a(c0540na4, i17);
                            if (i14 == i9) {
                                int i18 = this.i;
                                if (c0540na3.h()) {
                                    c0540na3.h = i18;
                                }
                            }
                            c0540na4.a(c0540na3, 0);
                            if (i14 == i10 + 1) {
                                int i19 = this.k;
                                if (c0540na4.h()) {
                                    c0540na4.h = i19;
                                }
                            }
                        }
                        if (c0648qa6 != c0648qa4) {
                            C0540na c0540na5 = c0648qa6.M;
                            C0540na c0540na6 = c0648qa6.K;
                            if (z) {
                                int i20 = ke.T0;
                                if (i20 == 0) {
                                    c0540na5.a(c0540na2, 0);
                                } else if (i20 == 1) {
                                    c0540na6.a(c0540na, 0);
                                } else if (i20 == 2) {
                                    c0540na6.a(c0540na, 0);
                                    c0540na5.a(c0540na2, 0);
                                }
                            } else {
                                int i21 = ke.T0;
                                if (i21 == 0) {
                                    c0540na6.a(c0540na, 0);
                                } else if (i21 == 1) {
                                    c0540na5.a(c0540na2, 0);
                                } else if (i21 == 2) {
                                    if (z3) {
                                        c0540na6.a(this.d, this.h);
                                        c0540na5.a(this.f, this.j);
                                    } else {
                                        c0540na6.a(c0540na, 0);
                                        c0540na5.a(c0540na2, 0);
                                    }
                                }
                            }
                        }
                        c0648qa5 = c0648qa6;
                    }
                }
                return;
            }
            C0648qa c0648qa7 = this.b;
            c0648qa7.l0 = ke.G0;
            int i22 = this.i;
            if (i > 0) {
                i22 += ke.S0;
            }
            C0540na c0540na7 = this.e;
            C0540na c0540na8 = c0648qa7.L;
            c0540na8.a(c0540na7, i22);
            C0540na c0540na9 = c0648qa7.N;
            if (z2) {
                c0540na9.a(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.N.a(c0540na8, 0);
            }
            if (ke.U0 != 3 || c0648qa7.F) {
                c0648qa = c0648qa7;
                break;
            }
            int i23 = 0;
            while (true) {
                if (i23 < i7) {
                    int i24 = this.n + (z ? (i7 - 1) - i23 : i23);
                    if (i24 < ke.d1) {
                        c0648qa = ke.c1[i24];
                        if (c0648qa.F) {
                            break;
                        } else {
                            i23++;
                        }
                    }
                }
                c0648qa = c0648qa7;
                break;
            }
            C0648qa c0648qa8 = null;
            int i25 = 0;
            while (i25 < i7) {
                int i26 = z ? (i7 - 1) - i25 : i25;
                int i27 = this.n + i26;
                if (i27 >= ke.d1) {
                    return;
                }
                C0648qa c0648qa9 = ke.c1[i27];
                if (c0648qa9 == null) {
                    i7 = i7;
                } else {
                    C0540na c0540na10 = c0648qa9.K;
                    if (i25 == 0) {
                        c0648qa9.f(c0540na10, this.d, this.h);
                    }
                    if (i26 == 0) {
                        int i28 = ke.F0;
                        float f3 = z ? 1.0f - ke.L0 : ke.L0;
                        if (this.n == 0 && (i5 = ke.H0) != -1) {
                            f = z ? 1.0f - ke.N0 : ke.N0;
                            i4 = i5;
                        } else if (!z2 || (i4 = ke.J0) == -1) {
                            i4 = i28;
                            f = f3;
                        } else {
                            f = z ? 1.0f - ke.P0 : ke.P0;
                        }
                        c0648qa9.k0 = i4;
                        c0648qa9.f0 = f;
                    }
                    if (i25 == i7 - 1) {
                        c0648qa9.f(c0648qa9.M, this.f, this.j);
                    }
                    if (c0648qa8 != null) {
                        int i29 = ke.R0;
                        C0540na c0540na11 = c0648qa8.M;
                        c0540na10.a(c0540na11, i29);
                        if (i25 == i9) {
                            int i30 = this.h;
                            if (c0540na10.h()) {
                                c0540na10.h = i30;
                            }
                        }
                        c0540na11.a(c0540na10, 0);
                        if (i25 == i10 + 1) {
                            int i31 = this.j;
                            if (c0540na11.h()) {
                                c0540na11.h = i31;
                            }
                        }
                    }
                    if (c0648qa9 != c0648qa7) {
                        int i32 = ke.U0;
                        if (i32 == 3 && c0648qa.F && c0648qa9 != c0648qa && c0648qa9.F) {
                            c0648qa9.O.a(c0648qa.O, 0);
                        } else {
                            C0540na c0540na12 = c0648qa9.L;
                            if (i32 != 0) {
                                C0540na c0540na13 = c0648qa9.N;
                                if (i32 == 1) {
                                    c0540na13.a(c0540na9, 0);
                                } else if (z3) {
                                    c0540na12.a(this.e, this.i);
                                    c0540na13.a(this.g, this.k);
                                } else {
                                    c0540na12.a(c0540na8, 0);
                                    c0540na13.a(c0540na9, 0);
                                }
                            } else {
                                c0540na12.a(c0540na8, 0);
                            }
                        }
                    }
                    c0648qa8 = c0648qa9;
                }
                i25++;
                i7 = i7;
            }
        }

        public final int c() {
            return this.a == 1 ? this.m - Ke.this.S0 : this.m;
        }

        public final int d() {
            return this.a == 0 ? this.l - Ke.this.R0 : this.l;
        }

        public final void e(int i) {
            Ke ke;
            int i2;
            int i3 = this.p;
            if (i3 == 0) {
                return;
            }
            int i4 = this.o;
            int i5 = i / i3;
            int i6 = 0;
            while (true) {
                ke = Ke.this;
                if (i6 >= i4 || (i2 = this.n + i6) >= ke.d1) {
                    break;
                }
                C0648qa c0648qa = ke.c1[i2];
                if (this.a == 0) {
                    if (c0648qa != null) {
                        int[] iArr = c0648qa.r0;
                        if (iArr[0] == 3 && c0648qa.s == 0) {
                            ke.U(1, i5, iArr[1], c0648qa.k(), c0648qa);
                        }
                    }
                } else if (c0648qa != null) {
                    int[] iArr2 = c0648qa.r0;
                    if (iArr2[1] == 3 && c0648qa.t == 0) {
                        ke.U(iArr2[0], c0648qa.q(), 1, i5, c0648qa);
                    }
                }
                i6++;
            }
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i7 = this.o;
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = this.n + i8;
                if (i9 >= ke.d1) {
                    return;
                }
                C0648qa c0648qa2 = ke.c1[i9];
                if (this.a == 0) {
                    int iQ = c0648qa2.q();
                    int i10 = ke.R0;
                    if (c0648qa2.i0 == 8) {
                        i10 = 0;
                    }
                    this.l = iQ + i10 + this.l;
                    int iV = ke.V(c0648qa2, this.q);
                    if (this.b == null || this.c < iV) {
                        this.b = c0648qa2;
                        this.c = iV;
                        this.m = iV;
                    }
                } else {
                    int iW = ke.W(c0648qa2, this.q);
                    int iV2 = ke.V(c0648qa2, this.q);
                    int i11 = ke.S0;
                    if (c0648qa2.i0 == 8) {
                        i11 = 0;
                    }
                    this.m = iV2 + i11 + this.m;
                    if (this.b == null || this.c < iW) {
                        this.b = c0648qa2;
                        this.c = iW;
                        this.l = iW;
                    }
                }
            }
        }

        public final void f(int i, C0540na c0540na, C0540na c0540na2, C0540na c0540na3, C0540na c0540na4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = c0540na;
            this.e = c0540na2;
            this.f = c0540na3;
            this.g = c0540na4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:282:0x049d  */
    /* JADX WARN: Code duplicated, block: B:399:0x0770  */
    /* JADX WARN: Code duplicated, block: B:402:0x0776 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x0778  */
    /* JADX WARN: Code duplicated, block: B:404:0x077f  */
    /* JADX WARN: Code duplicated, block: B:407:0x0784  */
    /* JADX WARN: Code duplicated, block: B:409:0x0788  */
    /* JADX WARN: Code duplicated, block: B:410:0x078b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:411:0x078d  */
    /* JADX WARN: Code duplicated, block: B:412:0x0794 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x0796  */
    /* JADX WARN: Code duplicated, block: B:414:0x0798  */
    /* JADX WARN: Code duplicated, block: B:417:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:418:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0109  */
    @Override // defpackage.C0923xy
    public final void T(int i, int i2, int i3, int i4) {
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int i8;
        int i9;
        a aVar;
        char c;
        char c2;
        int iMin;
        int i10;
        int i11;
        int iMin2;
        boolean z;
        int i12;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        int[] iArr3;
        C0648qa c0648qa;
        int i16;
        int i17;
        int iCeil;
        int iCeil2;
        Object obj;
        C0648qa c0648qa2;
        int i18;
        int i19;
        C0648qa[] c0648qaArr;
        int i20;
        ArrayList<a> arrayList;
        int i21;
        C0540na c0540na;
        C0540na c0540na2;
        int i22;
        int i23;
        int i24;
        if (this.t0 > 0) {
            C0648qa c0648qa3 = this.V;
            C0965z4.b bVar = c0648qa3 != null ? ((C0683ra) c0648qa3).w0 : null;
            if (bVar == null) {
                this.B0 = 0;
                this.C0 = 0;
                this.A0 = false;
                return;
            }
            for (int i25 = 0; i25 < this.t0; i25++) {
                C0648qa c0648qa4 = this.s0[i25];
                if (c0648qa4 != null && !(c0648qa4 instanceof Bg)) {
                    int iJ = c0648qa4.j(0);
                    int iJ2 = c0648qa4.j(1);
                    if (iJ != 3 || c0648qa4.s == 1 || iJ2 != 3 || c0648qa4.t == 1) {
                        if (iJ == 3) {
                            iJ = 2;
                        }
                        if (iJ2 == 3) {
                            iJ2 = 2;
                        }
                        C0965z4.a aVar2 = this.D0;
                        aVar2.a = iJ;
                        aVar2.b = iJ2;
                        aVar2.c = c0648qa4.q();
                        aVar2.d = c0648qa4.k();
                        ((ConstraintLayout.b) bVar).b(c0648qa4, aVar2);
                        c0648qa4.O(aVar2.e);
                        c0648qa4.L(aVar2.f);
                        c0648qa4.I(aVar2.g);
                    }
                }
            }
        }
        int i26 = this.y0;
        int i27 = this.z0;
        int i28 = this.u0;
        int i29 = this.v0;
        int[] iArr4 = new int[2];
        int i30 = (i2 - i26) - i27;
        int i31 = this.X0;
        if (i31 == 1) {
            i30 = (i4 - i28) - i29;
        }
        if (i31 == 0) {
            if (this.F0 == -1) {
                this.F0 = 0;
            }
            if (this.G0 == -1) {
                this.G0 = 0;
            }
        } else {
            if (this.F0 == -1) {
                this.F0 = 0;
            }
            if (this.G0 == -1) {
                this.G0 = 0;
            }
        }
        C0648qa[] c0648qaArr2 = this.s0;
        int i32 = 0;
        int i33 = 0;
        while (true) {
            i5 = this.t0;
            if (i32 >= i5) {
                break;
            }
            if (this.s0[i32].i0 == 8) {
                i33++;
            }
            i32++;
        }
        if (i33 > 0) {
            c0648qaArr2 = new C0648qa[i5 - i33];
            int i34 = 0;
            i5 = 0;
            while (i34 < this.t0) {
                C0648qa c0648qa5 = this.s0[i34];
                int i35 = i30;
                if (c0648qa5.i0 != 8) {
                    c0648qaArr2[i5] = c0648qa5;
                    i5++;
                }
                i34++;
                i30 = i35;
            }
        }
        int i36 = i30;
        C0648qa[] c0648qaArr3 = c0648qaArr2;
        this.c1 = c0648qaArr3;
        this.d1 = i5;
        int i37 = this.V0;
        ArrayList<a> arrayList2 = this.Y0;
        if (i37 == 0) {
            iArr = iArr4;
            i6 = i29;
            i7 = i28;
            i8 = i27;
            i9 = i26;
            int i38 = this.X0;
            if (i5 != 0) {
                if (arrayList2.size() == 0) {
                    aVar = new a(i38, this.K, this.L, this.M, this.N, i36);
                    arrayList2.add(aVar);
                } else {
                    aVar = arrayList2.get(0);
                    aVar.c = 0;
                    aVar.b = null;
                    aVar.l = 0;
                    aVar.m = 0;
                    aVar.n = 0;
                    aVar.o = 0;
                    aVar.p = 0;
                    aVar.f(i38, this.K, this.L, this.M, this.N, this.y0, this.u0, this.z0, this.v0, i36);
                }
                for (int i39 = 0; i39 < i5; i39++) {
                    aVar.a(c0648qaArr3[i39]);
                }
                c = 0;
                iArr[0] = aVar.d();
                c2 = 1;
                iArr[1] = aVar.c();
            }
            iMin = iArr[c] + i9 + i8;
            i10 = iArr[c2] + i7 + i6;
            if (i == 1073741824) {
                if (i == Integer.MIN_VALUE) {
                    iMin = Math.min(iMin, i2);
                } else {
                    i11 = i3;
                    if (i != 0) {
                        iMin = 0;
                    }
                }
                if (i11 == 1073741824) {
                    iMin2 = i4;
                } else if (i11 == Integer.MIN_VALUE) {
                    iMin2 = Math.min(i10, i4);
                } else if (i11 == 0) {
                    iMin2 = i10;
                } else {
                    iMin2 = 0;
                }
                this.B0 = iMin;
                this.C0 = iMin2;
                O(iMin);
                L(iMin2);
                if (this.t0 > 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.A0 = z;
            }
            iMin = i2;
            i11 = i3;
            if (i11 == 1073741824) {
                iMin2 = i4;
            } else if (i11 == Integer.MIN_VALUE) {
                iMin2 = Math.min(i10, i4);
            } else if (i11 == 0) {
                iMin2 = i10;
            } else {
                iMin2 = 0;
            }
            this.B0 = iMin;
            this.C0 = iMin2;
            O(iMin);
            L(iMin2);
            if (this.t0 > 0) {
                z = true;
            } else {
                z = false;
            }
            this.A0 = z;
        }
        C0540na c0540na3 = this.L;
        C0540na c0540na4 = this.K;
        C0540na c0540na5 = this.M;
        C0540na c0540na6 = this.N;
        int[] iArr5 = this.r0;
        if (i37 == 1) {
            iArr = iArr4;
            i6 = i29;
            i7 = i28;
            i8 = i27;
            i9 = i26;
            ArrayList<a> arrayList3 = arrayList2;
            int i40 = this.X0;
            if (i5 != 0) {
                arrayList3.clear();
                a aVar3 = new a(i40, this.K, this.L, this.M, this.N, i36);
                arrayList3.add(aVar3);
                if (i40 == 0) {
                    i13 = 0;
                    int i41 = 0;
                    int i42 = 0;
                    while (i42 < i5) {
                        C0648qa c0648qa6 = c0648qaArr3[i42];
                        int iW = W(c0648qa6, i36);
                        if (c0648qa6.r0[0] == 3) {
                            i13++;
                        }
                        int i43 = i13;
                        boolean z2 = (i41 == i36 || (this.R0 + i41) + iW > i36) && aVar3.b != null;
                        if (!z2 && i42 > 0 && (i17 = this.W0) > 0 && i42 % i17 == 0) {
                            z2 = true;
                        }
                        if (z2) {
                            int i44 = i40;
                            iArr3 = iArr5;
                            c0648qa = c0648qa6;
                            i15 = i40;
                            i16 = i42;
                            aVar3 = new a(i44, this.K, this.L, this.M, this.N, i36);
                            aVar3.n = i16;
                            arrayList3.add(aVar3);
                        } else {
                            i15 = i40;
                            iArr3 = iArr5;
                            c0648qa = c0648qa6;
                            i16 = i42;
                            if (i16 > 0) {
                                i41 = this.R0 + iW + i41;
                            }
                            aVar3.a(c0648qa);
                            i42 = i16 + 1;
                            i13 = i43;
                            iArr5 = iArr3;
                            i40 = i15;
                        }
                        i41 = iW;
                        aVar3.a(c0648qa);
                        i42 = i16 + 1;
                        i13 = i43;
                        iArr5 = iArr3;
                        i40 = i15;
                    }
                    i12 = i40;
                    iArr2 = iArr5;
                } else {
                    i12 = i40;
                    iArr2 = iArr5;
                    i13 = 0;
                    int i45 = 0;
                    int i46 = 0;
                    while (i46 < i5) {
                        C0648qa c0648qa7 = c0648qaArr3[i46];
                        int iV = V(c0648qa7, i36);
                        if (c0648qa7.r0[1] == 3) {
                            i13++;
                        }
                        int i47 = i13;
                        boolean z3 = (i45 == i36 || (this.S0 + i45) + iV > i36) && aVar3.b != null;
                        if (!z3 && i46 > 0 && (i14 = this.W0) > 0 && i46 % i14 == 0) {
                            z3 = true;
                        }
                        if (z3) {
                            aVar3 = new a(i12, this.K, this.L, this.M, this.N, i36);
                            aVar3.n = i46;
                            arrayList3.add(aVar3);
                        } else {
                            if (i46 > 0) {
                                i45 = this.S0 + iV + i45;
                            }
                            aVar3.a(c0648qa7);
                            i46++;
                            i13 = i47;
                        }
                        i45 = iV;
                        aVar3.a(c0648qa7);
                        i46++;
                        i13 = i47;
                    }
                }
                int size = arrayList3.size();
                int i48 = this.y0;
                int i49 = this.u0;
                int i50 = this.z0;
                int i51 = this.v0;
                boolean z4 = iArr2[0] == 2 || iArr2[1] == 2;
                if (i13 > 0 && z4) {
                    for (int i52 = 0; i52 < size; i52++) {
                        a aVar4 = arrayList3.get(i52);
                        if (i12 == 0) {
                            aVar4.e(i36 - aVar4.d());
                        } else {
                            aVar4.e(i36 - aVar4.c());
                        }
                    }
                }
                int i53 = i49;
                C0540na c0540na7 = c0540na4;
                C0540na c0540na8 = c0540na5;
                C0540na c0540na9 = c0540na6;
                int i54 = 0;
                int i55 = 0;
                int i56 = 0;
                int i57 = i48;
                C0540na c0540na10 = c0540na3;
                while (i54 < size) {
                    a aVar5 = arrayList3.get(i54);
                    if (i12 == 0) {
                        if (i54 < size - 1) {
                            c0540na9 = arrayList3.get(i54 + 1).b.L;
                            i51 = 0;
                        } else {
                            i51 = this.v0;
                            c0540na9 = c0540na6;
                        }
                        C0540na c0540na11 = aVar5.b.N;
                        aVar5.f(i12, c0540na7, c0540na10, c0540na8, c0540na9, i57, i53, i50, i51, i36);
                        int iMax = Math.max(i55, aVar5.d());
                        int iC = aVar5.c() + i56;
                        if (i54 > 0) {
                            iC += this.S0;
                        }
                        size = size;
                        i55 = iMax;
                        i56 = iC;
                        c0540na10 = c0540na11;
                        arrayList3 = arrayList3;
                        i53 = 0;
                    } else {
                        ArrayList<a> arrayList4 = arrayList3;
                        if (i54 < size - 1) {
                            arrayList3 = arrayList4;
                            c0540na8 = arrayList3.get(i54 + 1).b.K;
                            i50 = 0;
                        } else {
                            arrayList3 = arrayList4;
                            i50 = this.z0;
                            c0540na8 = c0540na5;
                        }
                        C0540na c0540na12 = aVar5.b.M;
                        aVar5.f(i12, c0540na7, c0540na10, c0540na8, c0540na9, i57, i53, i50, i51, i36);
                        int iD = aVar5.d() + i55;
                        int iMax2 = Math.max(i56, aVar5.c());
                        if (i54 > 0) {
                            iD += this.R0;
                        }
                        i55 = iD;
                        c0540na7 = c0540na12;
                        i56 = iMax2;
                        i57 = 0;
                    }
                    i54++;
                    size = size;
                }
                iArr[0] = i55;
                iArr[1] = i56;
            }
        } else if (i37 == 2) {
            iArr = iArr4;
            i6 = i29;
            i7 = i28;
            i8 = i27;
            i9 = i26;
            C0648qa[] c0648qaArr4 = c0648qaArr3;
            int i58 = this.X0;
            if (i58 == 0) {
                int i59 = this.W0;
                if (i59 <= 0) {
                    int i60 = 0;
                    iCeil2 = 0;
                    for (int i61 = 0; i61 < i5; i61++) {
                        if (i61 > 0) {
                            i60 += this.R0;
                        }
                        C0648qa c0648qa8 = c0648qaArr4[i61];
                        if (c0648qa8 != null) {
                            int iW2 = W(c0648qa8, i36) + i60;
                            if (iW2 > i36) {
                                break;
                            }
                            iCeil2++;
                            i60 = iW2;
                        }
                    }
                } else {
                    iCeil2 = i59;
                }
                iCeil = 0;
            } else {
                iCeil = this.W0;
                if (iCeil <= 0) {
                    int i62 = 0;
                    int i63 = 0;
                    for (int i64 = 0; i64 < i5; i64++) {
                        if (i64 > 0) {
                            i62 += this.S0;
                        }
                        C0648qa c0648qa9 = c0648qaArr4[i64];
                        if (c0648qa9 != null) {
                            int iV2 = V(c0648qa9, i36) + i62;
                            if (iV2 > i36) {
                                break;
                            }
                            i63++;
                            i62 = iV2;
                        }
                    }
                    iCeil = i63;
                }
                iCeil2 = 0;
            }
            if (this.b1 == null) {
                this.b1 = new int[2];
            }
            boolean z5 = (iCeil == 0 && i58 == 1) || (iCeil2 == 0 && i58 == 0);
            while (!z5) {
                if (i58 == 0) {
                    iCeil = (int) Math.ceil(i5 / iCeil2);
                } else {
                    iCeil2 = (int) Math.ceil(i5 / iCeil);
                }
                C0648qa[] c0648qaArr5 = this.a1;
                if (c0648qaArr5 == null || c0648qaArr5.length < iCeil2) {
                    obj = null;
                    this.a1 = new C0648qa[iCeil2];
                } else {
                    obj = null;
                    Arrays.fill(c0648qaArr5, (Object) null);
                }
                C0648qa[] c0648qaArr6 = this.Z0;
                if (c0648qaArr6 == null || c0648qaArr6.length < iCeil) {
                    this.Z0 = new C0648qa[iCeil];
                } else {
                    Arrays.fill(c0648qaArr6, obj);
                }
                for (int i65 = 0; i65 < iCeil2; i65++) {
                    int i66 = 0;
                    while (i66 < iCeil) {
                        int i67 = (i66 * iCeil2) + i65;
                        if (i58 == 1) {
                            i67 = (i65 * iCeil) + i66;
                        }
                        C0648qa[] c0648qaArr7 = c0648qaArr4;
                        if (i67 < c0648qaArr7.length && (c0648qa2 = c0648qaArr7[i67]) != null) {
                            int iW3 = W(c0648qa2, i36);
                            C0648qa c0648qa10 = this.a1[i65];
                            if (c0648qa10 == null || c0648qa10.q() < iW3) {
                                this.a1[i65] = c0648qa2;
                            }
                            int iV3 = V(c0648qa2, i36);
                            C0648qa c0648qa11 = this.Z0[i66];
                            if (c0648qa11 == null || c0648qa11.k() < iV3) {
                                this.Z0[i66] = c0648qa2;
                            }
                        }
                        i66++;
                        c0648qaArr4 = c0648qaArr7;
                    }
                }
                C0648qa[] c0648qaArr8 = c0648qaArr4;
                int iW4 = 0;
                for (int i68 = 0; i68 < iCeil2; i68++) {
                    C0648qa c0648qa12 = this.a1[i68];
                    if (c0648qa12 != null) {
                        if (i68 > 0) {
                            iW4 += this.R0;
                        }
                        iW4 = W(c0648qa12, i36) + iW4;
                    }
                }
                int iV4 = 0;
                for (int i69 = 0; i69 < iCeil; i69++) {
                    C0648qa c0648qa13 = this.Z0[i69];
                    if (c0648qa13 != null) {
                        if (i69 > 0) {
                            iV4 += this.S0;
                        }
                        iV4 = V(c0648qa13, i36) + iV4;
                    }
                }
                iArr[0] = iW4;
                iArr[1] = iV4;
                if (i58 == 0) {
                    if (iW4 <= i36 || iCeil2 <= 1) {
                        z5 = true;
                    } else {
                        iCeil2--;
                    }
                } else if (iV4 <= i36 || iCeil <= 1) {
                    z5 = true;
                } else {
                    iCeil--;
                }
                c0648qaArr4 = c0648qaArr8;
            }
            int[] iArr6 = this.b1;
            iArr6[0] = iCeil2;
            iArr6[1] = iCeil;
        } else if (i37 != 3) {
            iArr = iArr4;
            i6 = i29;
            i7 = i28;
            i8 = i27;
            i9 = i26;
        } else {
            int i70 = this.X0;
            if (i5 == 0) {
                iArr = iArr4;
                i6 = i29;
                i7 = i28;
                i8 = i27;
                i9 = i26;
            } else {
                arrayList2.clear();
                int i71 = i36;
                iArr = iArr4;
                i6 = i29;
                i7 = i28;
                i8 = i27;
                i9 = i26;
                a aVar6 = new a(i70, this.K, this.L, this.M, this.N, i71);
                arrayList2.add(aVar6);
                if (i70 == 0) {
                    int i72 = 0;
                    i19 = 0;
                    int i73 = 0;
                    int i74 = 0;
                    while (i74 < i5) {
                        int i75 = i72 + 1;
                        C0648qa c0648qa14 = c0648qaArr3[i74];
                        int i76 = i71;
                        int iW5 = W(c0648qa14, i76);
                        if (c0648qa14.r0[0] == 3) {
                            i19++;
                        }
                        int i77 = i19;
                        boolean z6 = (i73 == i76 || (this.R0 + i73) + iW5 > i76) && aVar6.b != null;
                        if (!z6 && i74 > 0 && (i24 = this.W0) > 0 && i75 > i24) {
                            z6 = true;
                        }
                        if (z6) {
                            i22 = i76;
                            i23 = i74;
                            a aVar7 = new a(i70, this.K, this.L, this.M, this.N, i22);
                            aVar7.n = i23;
                            arrayList2.add(aVar7);
                            aVar6 = aVar7;
                            i73 = iW5;
                            i72 = i75;
                        } else {
                            i22 = i76;
                            i23 = i74;
                            i73 = i23 > 0 ? this.R0 + iW5 + i73 : iW5;
                            i72 = 0;
                        }
                        aVar6.a(c0648qa14);
                        i74 = i23 + 1;
                        i19 = i77;
                        i71 = i22;
                    }
                    i18 = i71;
                } else {
                    int i78 = i71;
                    int i79 = 0;
                    int i80 = 0;
                    int i81 = 0;
                    while (i81 < i5) {
                        C0648qa c0648qa15 = c0648qaArr3[i81];
                        int i82 = i78;
                        int iV5 = V(c0648qa15, i82);
                        if (c0648qa15.r0[1] == 3) {
                            i79++;
                        }
                        int i83 = i79;
                        boolean z7 = (i80 == i82 || (this.S0 + i80) + iV5 > i82) && aVar6.b != null;
                        if (!z7 && i81 > 0 && (i20 = this.W0) > 0 && i20 < 0) {
                            z7 = true;
                        }
                        if (z7) {
                            c0648qaArr = c0648qaArr3;
                            a aVar8 = new a(i70, this.K, this.L, this.M, this.N, i82);
                            aVar8.n = i81;
                            arrayList2.add(aVar8);
                            aVar6 = aVar8;
                        } else {
                            c0648qaArr = c0648qaArr3;
                            if (i81 > 0) {
                                i80 = this.S0 + iV5 + i80;
                            }
                            aVar6.a(c0648qa15);
                            i81++;
                            i79 = i83;
                            c0648qaArr3 = c0648qaArr;
                            i78 = i82;
                        }
                        i80 = iV5;
                        aVar6.a(c0648qa15);
                        i81++;
                        i79 = i83;
                        c0648qaArr3 = c0648qaArr;
                        i78 = i82;
                    }
                    i18 = i78;
                    i19 = i79;
                }
                int size2 = arrayList2.size();
                int i84 = this.y0;
                int i85 = this.u0;
                int i86 = this.z0;
                int i87 = this.v0;
                boolean z8 = iArr5[0] == 2 || iArr5[1] == 2;
                if (i19 > 0 && z8) {
                    for (int i88 = 0; i88 < size2; i88++) {
                        a aVar9 = arrayList2.get(i88);
                        if (i70 == 0) {
                            aVar9.e(i18 - aVar9.d());
                        } else {
                            aVar9.e(i18 - aVar9.c());
                        }
                    }
                }
                int i89 = i85;
                C0540na c0540na13 = c0540na3;
                C0540na c0540na14 = c0540na5;
                C0540na c0540na15 = c0540na6;
                int i90 = 0;
                int i91 = 0;
                int i92 = 0;
                int i93 = i84;
                C0540na c0540na16 = c0540na4;
                while (i90 < size2) {
                    a aVar10 = arrayList2.get(i90);
                    if (i70 == 0) {
                        if (i90 < size2 - 1) {
                            c0540na15 = arrayList2.get(i90 + 1).b.L;
                            i87 = 0;
                        } else {
                            i87 = this.v0;
                            c0540na15 = c0540na6;
                        }
                        C0540na c0540na17 = aVar10.b.N;
                        aVar10.f(i70, c0540na16, c0540na13, c0540na14, c0540na15, i93, i89, i86, i87, i18);
                        int iMax3 = Math.max(i91, aVar10.d());
                        int iC2 = aVar10.c() + i92;
                        if (i90 > 0) {
                            iC2 += this.S0;
                        }
                        size2 = size2;
                        i91 = iMax3;
                        i92 = iC2;
                        c0540na2 = c0540na14;
                        c0540na13 = c0540na17;
                        arrayList = arrayList2;
                        i89 = 0;
                    } else {
                        ArrayList<a> arrayList5 = arrayList2;
                        if (i90 < size2 - 1) {
                            arrayList = arrayList5;
                            c0540na = arrayList.get(i90 + 1).b.K;
                            i21 = 0;
                        } else {
                            arrayList = arrayList5;
                            i21 = this.z0;
                            c0540na = c0540na5;
                        }
                        C0540na c0540na18 = aVar10.b.M;
                        aVar10.f(i70, c0540na16, c0540na13, c0540na, c0540na15, i93, i89, i21, i87, i18);
                        int iD2 = aVar10.d() + i91;
                        int iMax4 = Math.max(i92, aVar10.c());
                        if (i90 > 0) {
                            iD2 += this.R0;
                        }
                        i91 = iD2;
                        i92 = iMax4;
                        i93 = 0;
                        c0540na16 = c0540na18;
                        c0540na2 = c0540na;
                        i86 = i21;
                    }
                    i90++;
                    arrayList2 = arrayList;
                    c0540na14 = c0540na2;
                    size2 = size2;
                }
                iArr[0] = i91;
                iArr[1] = i92;
            }
        }
        c = 0;
        c2 = 1;
        iMin = iArr[c] + i9 + i8;
        i10 = iArr[c2] + i7 + i6;
        if (i == 1073741824) {
            if (i == Integer.MIN_VALUE) {
                iMin = Math.min(iMin, i2);
            } else {
                i11 = i3;
                if (i != 0) {
                    iMin = 0;
                }
            }
            if (i11 == 1073741824) {
                iMin2 = i4;
            } else if (i11 == Integer.MIN_VALUE) {
                iMin2 = Math.min(i10, i4);
            } else if (i11 == 0) {
                iMin2 = i10;
            } else {
                iMin2 = 0;
            }
            this.B0 = iMin;
            this.C0 = iMin2;
            O(iMin);
            L(iMin2);
            if (this.t0 > 0) {
                z = true;
            } else {
                z = false;
            }
            this.A0 = z;
        }
        iMin = i2;
        i11 = i3;
        if (i11 == 1073741824) {
            iMin2 = i4;
        } else if (i11 == Integer.MIN_VALUE) {
            iMin2 = Math.min(i10, i4);
        } else if (i11 == 0) {
            iMin2 = i10;
        } else {
            iMin2 = 0;
        }
        this.B0 = iMin;
        this.C0 = iMin2;
        O(iMin);
        L(iMin2);
        if (this.t0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.A0 = z;
    }

    public final int V(C0648qa c0648qa, int i) {
        if (c0648qa == null) {
            return 0;
        }
        int[] iArr = c0648qa.r0;
        if (iArr[1] == 3) {
            int i2 = c0648qa.t;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0648qa.A * i);
                if (i3 != c0648qa.k()) {
                    c0648qa.g = true;
                    U(iArr[0], c0648qa.q(), 1, i3, c0648qa);
                }
                return i3;
            }
            if (i2 == 1) {
                return c0648qa.k();
            }
            if (i2 == 3) {
                return (int) ((c0648qa.q() * c0648qa.Y) + 0.5f);
            }
        }
        return c0648qa.k();
    }

    public final int W(C0648qa c0648qa, int i) {
        if (c0648qa == null) {
            return 0;
        }
        int[] iArr = c0648qa.r0;
        if (iArr[0] == 3) {
            int i2 = c0648qa.s;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0648qa.x * i);
                if (i3 != c0648qa.q()) {
                    c0648qa.g = true;
                    U(1, i3, iArr[1], c0648qa.k(), c0648qa);
                }
                return i3;
            }
            if (i2 == 1) {
                return c0648qa.q();
            }
            if (i2 == 3) {
                return (int) ((c0648qa.k() * c0648qa.Y) + 0.5f);
            }
        }
        return c0648qa.q();
    }

    @Override // defpackage.C0648qa
    public final void b(Gj gj, boolean z) {
        C0648qa c0648qa;
        float f;
        int i;
        super.b(gj, z);
        C0648qa c0648qa2 = this.V;
        boolean z2 = c0648qa2 != null && ((C0683ra) c0648qa2).x0;
        int i2 = this.V0;
        ArrayList<a> arrayList = this.Y0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    arrayList.get(i3).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        arrayList.get(i4).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.b1 != null && this.a1 != null && this.Z0 != null) {
                for (int i5 = 0; i5 < this.d1; i5++) {
                    this.c1[i5].D();
                }
                int[] iArr = this.b1;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.L0;
                C0648qa c0648qa3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.L0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    C0648qa c0648qa4 = this.a1[i];
                    if (c0648qa4 != null && c0648qa4.i0 != 8) {
                        C0540na c0540na = c0648qa4.K;
                        if (i8 == 0) {
                            c0648qa4.f(c0540na, this.K, this.y0);
                            c0648qa4.k0 = this.F0;
                            c0648qa4.f0 = f;
                        }
                        if (i8 == i6 - 1) {
                            c0648qa4.f(c0648qa4.M, this.M, this.z0);
                        }
                        if (i8 > 0 && c0648qa3 != null) {
                            int i9 = this.R0;
                            C0540na c0540na2 = c0648qa3.M;
                            c0648qa4.f(c0540na, c0540na2, i9);
                            c0648qa3.f(c0540na2, c0540na, 0);
                        }
                        c0648qa3 = c0648qa4;
                    }
                    i8++;
                    f2 = f;
                }
                for (int i10 = 0; i10 < i7; i10++) {
                    C0648qa c0648qa5 = this.Z0[i10];
                    if (c0648qa5 != null && c0648qa5.i0 != 8) {
                        C0540na c0540na3 = c0648qa5.L;
                        if (i10 == 0) {
                            c0648qa5.f(c0540na3, this.L, this.u0);
                            c0648qa5.l0 = this.G0;
                            c0648qa5.g0 = this.M0;
                        }
                        if (i10 == i7 - 1) {
                            c0648qa5.f(c0648qa5.N, this.N, this.v0);
                        }
                        if (i10 > 0 && c0648qa3 != null) {
                            int i11 = this.S0;
                            C0540na c0540na4 = c0648qa3.N;
                            c0648qa5.f(c0540na3, c0540na4, i11);
                            c0648qa3.f(c0540na4, c0540na3, 0);
                        }
                        c0648qa3 = c0648qa5;
                    }
                }
                for (int i12 = 0; i12 < i6; i12++) {
                    for (int i13 = 0; i13 < i7; i13++) {
                        int i14 = (i13 * i6) + i12;
                        if (this.X0 == 1) {
                            i14 = (i12 * i7) + i13;
                        }
                        C0648qa[] c0648qaArr = this.c1;
                        if (i14 < c0648qaArr.length && (c0648qa = c0648qaArr[i14]) != null && c0648qa.i0 != 8) {
                            C0648qa c0648qa6 = this.a1[i12];
                            C0648qa c0648qa7 = this.Z0[i13];
                            if (c0648qa != c0648qa6) {
                                c0648qa.f(c0648qa.K, c0648qa6.K, 0);
                                c0648qa.f(c0648qa.M, c0648qa6.M, 0);
                            }
                            if (c0648qa != c0648qa7) {
                                c0648qa.f(c0648qa.L, c0648qa7.L, 0);
                                c0648qa.f(c0648qa.N, c0648qa7.N, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).b(0, z2, true);
        }
        this.A0 = false;
    }
}
