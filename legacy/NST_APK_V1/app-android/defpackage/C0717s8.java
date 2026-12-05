package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: s8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0717s8 extends Ky {
    public final ArrayList<Ky> k;
    public int l;

    public C0717s8(C0648qa c0648qa, int i) {
        C0648qa c0648qa2;
        super(c0648qa);
        this.k = new ArrayList<>();
        this.f = i;
        C0648qa c0648qa3 = this.b;
        C0648qa c0648qaM = c0648qa3.m(i);
        while (true) {
            C0648qa c0648qa4 = c0648qaM;
            c0648qa2 = c0648qa3;
            c0648qa3 = c0648qa4;
            if (c0648qa3 == null) {
                break;
            } else {
                c0648qaM = c0648qa3.m(this.f);
            }
        }
        this.b = c0648qa2;
        int i2 = this.f;
        Ky ky = i2 == 0 ? c0648qa2.d : i2 == 1 ? c0648qa2.e : null;
        ArrayList<Ky> arrayList = this.k;
        arrayList.add(ky);
        C0648qa c0648qaL = c0648qa2.l(this.f);
        while (c0648qaL != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? c0648qaL.d : i3 == 1 ? c0648qaL.e : null);
            c0648qaL = c0648qaL.l(this.f);
        }
        for (Ky ky2 : arrayList) {
            int i4 = this.f;
            if (i4 == 0) {
                ky2.b.b = this;
            } else if (i4 == 1) {
                ky2.b.c = this;
            }
        }
        if (this.f == 0 && ((C0683ra) this.b.V).x0 && arrayList.size() > 1) {
            this.b = ((Ky) V0.n(arrayList, 1)).b;
        }
        this.l = this.f == 0 ? this.b.k0 : this.b.l0;
    }

    /* JADX WARN: Code duplicated, block: B:295:0x00e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0153  */
    @Override // defpackage.Ky, defpackage.Qb
    public final void a(Qb qb) {
        int i;
        int i2;
        ArrayList<Ky> arrayList;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        boolean z;
        ArrayList<Ky> arrayList2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f2;
        Sb sb = this.h;
        if (sb.j) {
            Sb sb2 = this.i;
            if (sb2.j) {
                C0648qa c0648qa = this.b.V;
                boolean z2 = c0648qa instanceof C0683ra ? ((C0683ra) c0648qa).x0 : false;
                int i15 = sb2.g - sb.g;
                ArrayList<Ky> arrayList3 = this.k;
                int size = arrayList3.size();
                int i16 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i16 >= size) {
                        i16 = -1;
                        break;
                    } else if (arrayList3.get(i16).b.i0 != 8) {
                        break;
                    } else {
                        i16++;
                    }
                }
                int i17 = size - 1;
                for (int i18 = i17; i18 >= 0; i18--) {
                    if (arrayList3.get(i18).b.i0 != 8) {
                        i = i18;
                        break;
                    }
                }
                int i19 = 0;
                while (true) {
                    if (i19 >= 2) {
                        arrayList = arrayList3;
                        i3 = i16;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        f = 0.0f;
                        break;
                    }
                    int i20 = 0;
                    i6 = 0;
                    int i21 = 0;
                    int i22 = 0;
                    f = 0.0f;
                    while (i20 < size) {
                        Ky ky = arrayList3.get(i20);
                        C0648qa c0648qa2 = ky.b;
                        ArrayList<Ky> arrayList4 = arrayList3;
                        if (c0648qa2.i0 == i2) {
                            i13 = i16;
                        } else {
                            i22++;
                            if (i20 > 0 && i20 >= i16) {
                                i6 += ky.h.f;
                            }
                            C0398jc c0398jc = ky.e;
                            int i23 = c0398jc.g;
                            i13 = i16;
                            boolean z3 = ky.d != 3;
                            if (z3) {
                                int i24 = this.f;
                                if (i24 == 0 && !c0648qa2.d.e.j) {
                                    return;
                                }
                                if (i24 == 1 && !c0648qa2.e.e.j) {
                                    return;
                                }
                            } else {
                                if (ky.a == 1 && i19 == 0) {
                                    i14 = c0398jc.m;
                                    i21++;
                                } else {
                                    if (c0398jc.j) {
                                        i14 = i23;
                                    }
                                    if (z3) {
                                        i6 += i14;
                                    } else {
                                        i21++;
                                        f2 = c0648qa2.m0[this.f];
                                        if (f2 >= 0.0f) {
                                            f += f2;
                                        }
                                    }
                                    if (i20 >= i17 && i20 < i) {
                                        i6 += -ky.i.f;
                                    }
                                }
                                z3 = true;
                                if (z3) {
                                    i21++;
                                    f2 = c0648qa2.m0[this.f];
                                    if (f2 >= 0.0f) {
                                        f += f2;
                                    }
                                } else {
                                    i6 += i14;
                                }
                                if (i20 >= i17) {
                                }
                            }
                            i14 = i23;
                            if (z3) {
                                i21++;
                                f2 = c0648qa2.m0[this.f];
                                if (f2 >= 0.0f) {
                                    f += f2;
                                }
                            } else {
                                i6 += i14;
                            }
                            if (i20 >= i17) {
                            }
                        }
                        i20++;
                        arrayList3 = arrayList4;
                        i16 = i13;
                        i2 = 8;
                    }
                    arrayList = arrayList3;
                    i3 = i16;
                    if (i6 < i15 || i21 == 0) {
                        i4 = i21;
                        i5 = i22;
                        break;
                    } else {
                        i19++;
                        arrayList3 = arrayList;
                        i16 = i3;
                        i2 = 8;
                    }
                }
                int i25 = sb.g;
                if (z2) {
                    i25 = sb2.g;
                }
                if (i6 > i15) {
                    i25 = z2 ? i25 + ((int) (((i6 - i15) / 2.0f) + 0.5f)) : i25 - ((int) (((i6 - i15) / 2.0f) + 0.5f));
                }
                if (i4 > 0) {
                    float f3 = i15 - i6;
                    int i26 = (int) ((f3 / i4) + 0.5f);
                    int i27 = 0;
                    int i28 = 0;
                    while (i27 < size) {
                        ArrayList<Ky> arrayList5 = arrayList;
                        Ky ky2 = arrayList5.get(i27);
                        int i29 = i26;
                        C0648qa c0648qa3 = ky2.b;
                        int i30 = i6;
                        int i31 = i25;
                        if (c0648qa3.i0 != 8 && ky2.d == 3) {
                            C0398jc c0398jc2 = ky2.e;
                            if (c0398jc2.j) {
                                z2 = z2;
                            } else {
                                int i32 = f > 0.0f ? (int) (((c0648qa3.m0[this.f] * f3) / f) + 0.5f) : i29;
                                if (this.f == 0) {
                                    i11 = c0648qa3.w;
                                    i12 = c0648qa3.v;
                                } else {
                                    i11 = c0648qa3.z;
                                    i12 = c0648qa3.y;
                                }
                                int iMax = Math.max(i12, ky2.a == 1 ? Math.min(i32, c0398jc2.m) : i32);
                                if (i11 > 0) {
                                    iMax = Math.min(i11, iMax);
                                }
                                if (iMax != i32) {
                                    i28++;
                                    i32 = iMax;
                                }
                                c0398jc2.d(i32);
                            }
                        } else {
                            z2 = z2;
                        }
                        i27++;
                        i26 = i29;
                        i6 = i30;
                        i25 = i31;
                        z2 = z2;
                        f3 = f3;
                        arrayList = arrayList5;
                    }
                    i7 = i25;
                    z = z2;
                    arrayList2 = arrayList;
                    int i33 = i6;
                    if (i28 > 0) {
                        i4 -= i28;
                        int i34 = 0;
                        i6 = 0;
                        while (i34 < size) {
                            Ky ky3 = arrayList2.get(i34);
                            if (ky3.b.i0 == 8) {
                                i10 = i3;
                            } else {
                                i10 = i3;
                                if (i34 > 0 && i34 >= i10) {
                                    i6 += ky3.h.f;
                                }
                                i6 += ky3.e.g;
                                if (i34 < i17 && i34 < i) {
                                    i6 += -ky3.i.f;
                                }
                            }
                            i34++;
                            i3 = i10;
                        }
                        i8 = i3;
                    } else {
                        i8 = i3;
                        i6 = i33;
                    }
                    i9 = 2;
                    if (this.l == 2 && i28 == 0) {
                        this.l = 0;
                    }
                } else {
                    i7 = i25;
                    z = z2;
                    arrayList2 = arrayList;
                    i8 = i3;
                    i9 = 2;
                }
                if (i6 > i15) {
                    this.l = i9;
                }
                if (i5 > 0 && i4 == 0 && i8 == i) {
                    this.l = i9;
                }
                int i35 = this.l;
                if (i35 == 1) {
                    int i36 = i5 > 1 ? (i15 - i6) / (i5 - 1) : i5 == 1 ? (i15 - i6) / 2 : 0;
                    if (i4 > 0) {
                        i36 = 0;
                    }
                    int i37 = i7;
                    for (int i38 = 0; i38 < size; i38++) {
                        Ky ky4 = arrayList2.get(z ? size - (i38 + 1) : i38);
                        int i39 = ky4.b.i0;
                        Sb sb3 = ky4.i;
                        Sb sb4 = ky4.h;
                        if (i39 == 8) {
                            sb4.d(i37);
                            sb3.d(i37);
                        } else {
                            if (i38 > 0) {
                                i37 = z ? i37 - i36 : i37 + i36;
                            }
                            if (i38 > 0 && i38 >= i8) {
                                i37 = z ? i37 - sb4.f : i37 + sb4.f;
                            }
                            if (z) {
                                sb3.d(i37);
                            } else {
                                sb4.d(i37);
                            }
                            C0398jc c0398jc3 = ky4.e;
                            int i40 = c0398jc3.g;
                            if (ky4.d == 3 && ky4.a == 1) {
                                i40 = c0398jc3.m;
                            }
                            i37 = z ? i37 - i40 : i37 + i40;
                            if (z) {
                                sb4.d(i37);
                            } else {
                                sb3.d(i37);
                            }
                            ky4.g = true;
                            if (i38 < i17 && i38 < i) {
                                i37 = z ? i37 - (-sb3.f) : i37 + (-sb3.f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 0) {
                    int i41 = (i15 - i6) / (i5 + 1);
                    if (i4 > 0) {
                        i41 = 0;
                    }
                    int i42 = i7;
                    for (int i43 = 0; i43 < size; i43++) {
                        Ky ky5 = arrayList2.get(z ? size - (i43 + 1) : i43);
                        int i44 = ky5.b.i0;
                        Sb sb5 = ky5.i;
                        Sb sb6 = ky5.h;
                        if (i44 == 8) {
                            sb6.d(i42);
                            sb5.d(i42);
                        } else {
                            int i45 = z ? i42 - i41 : i42 + i41;
                            if (i43 > 0 && i43 >= i8) {
                                i45 = z ? i45 - sb6.f : i45 + sb6.f;
                            }
                            if (z) {
                                sb5.d(i45);
                            } else {
                                sb6.d(i45);
                            }
                            C0398jc c0398jc4 = ky5.e;
                            int iMin = c0398jc4.g;
                            if (ky5.d == 3 && ky5.a == 1) {
                                iMin = Math.min(iMin, c0398jc4.m);
                            }
                            i42 = z ? i45 - iMin : i45 + iMin;
                            if (z) {
                                sb6.d(i42);
                            } else {
                                sb5.d(i42);
                            }
                            if (i43 < i17 && i43 < i) {
                                i42 = z ? i42 - (-sb5.f) : i42 + (-sb5.f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 2) {
                    float f4 = this.f == 0 ? this.b.f0 : this.b.g0;
                    if (z) {
                        f4 = 1.0f - f4;
                    }
                    int i46 = (int) (((i15 - i6) * f4) + 0.5f);
                    if (i46 < 0 || i4 > 0) {
                        i46 = 0;
                    }
                    int i47 = z ? i7 - i46 : i7 + i46;
                    for (int i48 = 0; i48 < size; i48++) {
                        Ky ky6 = arrayList2.get(z ? size - (i48 + 1) : i48);
                        int i49 = ky6.b.i0;
                        Sb sb7 = ky6.i;
                        Sb sb8 = ky6.h;
                        if (i49 == 8) {
                            sb8.d(i47);
                            sb7.d(i47);
                        } else {
                            if (i48 > 0 && i48 >= i8) {
                                i47 = z ? i47 - sb8.f : i47 + sb8.f;
                            }
                            if (z) {
                                sb7.d(i47);
                            } else {
                                sb8.d(i47);
                            }
                            C0398jc c0398jc5 = ky6.e;
                            int i50 = c0398jc5.g;
                            if (ky6.d == 3 && ky6.a == 1) {
                                i50 = c0398jc5.m;
                            }
                            i47 = z ? i47 - i50 : i47 + i50;
                            if (z) {
                                sb8.d(i47);
                            } else {
                                sb7.d(i47);
                            }
                            if (i48 < i17 && i48 < i) {
                                i47 = z ? i47 - (-sb7.f) : i47 + (-sb7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.Ky
    public final void d() {
        ArrayList<Ky> arrayList = this.k;
        Iterator<Ky> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C0648qa c0648qa = arrayList.get(0).b;
        C0648qa c0648qa2 = arrayList.get(size - 1).b;
        int i = this.f;
        Sb sb = this.i;
        Sb sb2 = this.h;
        if (i == 0) {
            C0540na c0540na = c0648qa.K;
            C0540na c0540na2 = c0648qa2.M;
            Sb sbI = Ky.i(c0540na, 0);
            int iE = c0540na.e();
            C0648qa c0648qaM = m();
            if (c0648qaM != null) {
                iE = c0648qaM.K.e();
            }
            if (sbI != null) {
                Ky.b(sb2, sbI, iE);
            }
            Sb sbI2 = Ky.i(c0540na2, 0);
            int iE2 = c0540na2.e();
            C0648qa c0648qaN = n();
            if (c0648qaN != null) {
                iE2 = c0648qaN.M.e();
            }
            if (sbI2 != null) {
                Ky.b(sb, sbI2, -iE2);
            }
        } else {
            C0540na c0540na3 = c0648qa.L;
            C0540na c0540na4 = c0648qa2.N;
            Sb sbI3 = Ky.i(c0540na3, 1);
            int iE3 = c0540na3.e();
            C0648qa c0648qaM2 = m();
            if (c0648qaM2 != null) {
                iE3 = c0648qaM2.L.e();
            }
            if (sbI3 != null) {
                Ky.b(sb2, sbI3, iE3);
            }
            Sb sbI4 = Ky.i(c0540na4, 1);
            int iE4 = c0540na4.e();
            C0648qa c0648qaN2 = n();
            if (c0648qaN2 != null) {
                iE4 = c0648qaN2.N.e();
            }
            if (sbI4 != null) {
                Ky.b(sb, sbI4, -iE4);
            }
        }
        sb2.a = this;
        sb.a = this;
    }

    @Override // defpackage.Ky
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList<Ky> arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            arrayList.get(i).e();
            i++;
        }
    }

    @Override // defpackage.Ky
    public final void f() {
        this.c = null;
        Iterator<Ky> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // defpackage.Ky
    public final long j() {
        ArrayList<Ky> arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Ky ky = arrayList.get(i);
            j = ((long) ky.i.f) + ky.j() + j + ((long) ky.h.f);
        }
        return j;
    }

    @Override // defpackage.Ky
    public final boolean k() {
        ArrayList<Ky> arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!arrayList.get(i).k()) {
                return false;
            }
        }
        return true;
    }

    public final C0648qa m() {
        int i = 0;
        while (true) {
            ArrayList<Ky> arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            C0648qa c0648qa = arrayList.get(i).b;
            if (c0648qa.i0 != 8) {
                return c0648qa;
            }
            i++;
        }
    }

    public final C0648qa n() {
        ArrayList<Ky> arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0648qa c0648qa = arrayList.get(size).b;
            if (c0648qa.i0 != 8) {
                return c0648qa;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        for (Ky ky : this.k) {
            sb.append("<");
            sb.append(ky);
            sb.append("> ");
        }
        return sb.toString();
    }
}
