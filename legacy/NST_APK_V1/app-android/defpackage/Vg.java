package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vg extends Ky {
    public static final int[] k = new int[2];

    public Vg(C0648qa c0648qa) {
        super(c0648qa);
        this.h.e = 4;
        this.i.e = 5;
        this.f = 0;
    }

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x026b  */
    /* JADX WARN: Code duplicated, block: B:120:0x027a  */
    @Override // defpackage.Ky, defpackage.Qb
    public final void a(Qb qb) {
        int iG;
        int i;
        int iG2;
        float f;
        float f2;
        float f3;
        int i2;
        if (P5.s(this.j) == 3) {
            C0648qa c0648qa = this.b;
            l(c0648qa.K, c0648qa.M, 0);
            return;
        }
        C0398jc c0398jc = this.e;
        boolean z = c0398jc.j;
        Sb sb = this.h;
        Sb sb2 = this.i;
        if (!z && this.d == 3) {
            C0648qa c0648qa2 = this.b;
            int i3 = c0648qa2.s;
            if (i3 == 2) {
                C0648qa c0648qa3 = c0648qa2.V;
                if (c0648qa3 != null) {
                    C0398jc c0398jc2 = c0648qa3.d.e;
                    if (c0398jc2.j) {
                        c0398jc.d((int) ((c0398jc2.g * c0648qa2.x) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = c0648qa2.t;
                if (i4 == 0 || i4 == 3) {
                    C0958yx c0958yx = c0648qa2.e;
                    Sb sb3 = c0958yx.h;
                    Sb sb4 = c0958yx.i;
                    boolean z2 = c0648qa2.K.f != null;
                    boolean z3 = c0648qa2.L.f != null;
                    boolean z4 = c0648qa2.M.f != null;
                    boolean z5 = c0648qa2.N.f != null;
                    int i5 = c0648qa2.Z;
                    if (z2 && z3 && z4 && z5) {
                        float f4 = c0648qa2.Y;
                        boolean z6 = sb3.j;
                        int[] iArr = k;
                        if (z6 && sb4.j) {
                            if (sb.c && sb2.c) {
                                m(iArr, ((Sb) sb.l.get(0)).g + sb.f, ((Sb) sb2.l.get(0)).g - sb2.f, sb3.g + sb3.f, sb4.g - sb4.f, f4, i5);
                                c0398jc.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z7 = sb.j;
                        ArrayList arrayList = sb3.l;
                        if (z7 && sb2.j) {
                            if (!sb3.c || !sb4.c) {
                                return;
                            }
                            m(iArr, sb.g + sb.f, sb2.g - sb2.f, ((Sb) arrayList.get(0)).g + sb3.f, ((Sb) sb4.l.get(0)).g - sb4.f, f4, i5);
                            c0398jc.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!sb.c || !sb2.c || !sb3.c || !sb4.c) {
                            return;
                        }
                        m(iArr, ((Sb) sb.l.get(0)).g + sb.f, ((Sb) sb2.l.get(0)).g - sb2.f, ((Sb) arrayList.get(0)).g + sb3.f, ((Sb) sb4.l.get(0)).g - sb4.f, f4, i5);
                        c0398jc.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!sb.c || !sb2.c) {
                            return;
                        }
                        float f5 = c0648qa2.Y;
                        int i6 = ((Sb) sb.l.get(0)).g + sb.f;
                        int i7 = ((Sb) sb2.l.get(0)).g - sb2.f;
                        if (i5 == -1 || i5 == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i8 = (int) ((iG3 * f5) + 0.5f);
                            int iG4 = g(i8, 1);
                            if (i8 != iG4) {
                                iG3 = (int) ((iG4 / f5) + 0.5f);
                            }
                            c0398jc.d(iG3);
                            this.b.e.e.d(iG4);
                        } else if (i5 == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i9 = (int) ((iG5 / f5) + 0.5f);
                            int iG6 = g(i9, 1);
                            if (i9 != iG6) {
                                iG5 = (int) ((iG6 * f5) + 0.5f);
                            }
                            c0398jc.d(iG5);
                            this.b.e.e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!sb3.c || !sb4.c) {
                            return;
                        }
                        float f6 = c0648qa2.Y;
                        int i10 = ((Sb) sb3.l.get(0)).g + sb3.f;
                        int i11 = ((Sb) sb4.l.get(0)).g - sb4.f;
                        if (i5 == -1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f6) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f6) + 0.5f);
                            }
                            c0398jc.d(iG2);
                            this.b.e.e.d(iG);
                        } else if (i5 == 0) {
                            int iG7 = g(i11 - i10, 1);
                            int i12 = (int) ((iG7 * f6) + 0.5f);
                            int iG8 = g(i12, 0);
                            if (i12 != iG8) {
                                iG7 = (int) ((iG8 / f6) + 0.5f);
                            }
                            c0398jc.d(iG8);
                            this.b.e.e.d(iG7);
                        } else if (i5 == 1) {
                            iG = g(i11 - i10, 1);
                            i = (int) ((iG / f6) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f6) + 0.5f);
                            }
                            c0398jc.d(iG2);
                            this.b.e.e.d(iG);
                        }
                    }
                } else {
                    int i13 = c0648qa2.Z;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f3 = c0648qa2.e.e.g / c0648qa2.Y;
                            i2 = (int) (f3 + 0.5f);
                        } else if (i13 != 1) {
                            i2 = 0;
                        } else {
                            f = c0648qa2.e.e.g;
                            f2 = c0648qa2.Y;
                        }
                        c0398jc.d(i2);
                    } else {
                        f = c0648qa2.e.e.g;
                        f2 = c0648qa2.Y;
                    }
                    f3 = f * f2;
                    i2 = (int) (f3 + 0.5f);
                    c0398jc.d(i2);
                }
            }
        }
        if (sb.c && sb2.c) {
            if (sb.j && sb2.j && c0398jc.j) {
                return;
            }
            if (!c0398jc.j && this.d == 3) {
                C0648qa c0648qa4 = this.b;
                if (c0648qa4.s == 0 && !c0648qa4.x()) {
                    Sb sb5 = (Sb) sb.l.get(0);
                    Sb sb6 = (Sb) sb2.l.get(0);
                    int i14 = sb5.g + sb.f;
                    int i15 = sb6.g + sb2.f;
                    sb.d(i14);
                    sb2.d(i15);
                    c0398jc.d(i15 - i14);
                    return;
                }
            }
            if (!c0398jc.j && this.d == 3 && this.a == 1 && sb.l.size() > 0 && sb2.l.size() > 0) {
                int iMin = Math.min((((Sb) sb2.l.get(0)).g + sb2.f) - (((Sb) sb.l.get(0)).g + sb.f), c0398jc.m);
                C0648qa c0648qa5 = this.b;
                int i16 = c0648qa5.w;
                int iMax = Math.max(c0648qa5.v, iMin);
                if (i16 > 0) {
                    iMax = Math.min(i16, iMax);
                }
                c0398jc.d(iMax);
            }
            if (c0398jc.j) {
                Sb sb7 = (Sb) sb.l.get(0);
                Sb sb8 = (Sb) sb2.l.get(0);
                int i17 = sb7.g;
                int i18 = sb.f + i17;
                int i19 = sb8.g;
                int i20 = sb2.f + i19;
                float f7 = this.b.f0;
                if (sb7 == sb8) {
                    f7 = 0.5f;
                } else {
                    i17 = i18;
                    i19 = i20;
                }
                sb.d((int) ((((i19 - i17) - c0398jc.g) * f7) + i17 + 0.5f));
                sb2.d(sb.g + c0398jc.g);
            }
        }
    }

    @Override // defpackage.Ky
    public final void d() {
        C0648qa c0648qa;
        C0648qa c0648qa2;
        int i;
        C0648qa c0648qa3;
        C0648qa c0648qa4;
        int i2;
        C0648qa c0648qa5 = this.b;
        boolean z = c0648qa5.a;
        C0398jc c0398jc = this.e;
        if (z) {
            c0398jc.d(c0648qa5.q());
        }
        boolean z2 = c0398jc.j;
        Sb sb = this.i;
        Sb sb2 = this.h;
        if (!z2) {
            C0648qa c0648qa6 = this.b;
            int i3 = c0648qa6.r0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (c0648qa4 = c0648qa6.V) != null && ((i2 = c0648qa4.r0[0]) == 1 || i2 == 4)) {
                    int iQ = (c0648qa4.q() - this.b.K.e()) - this.b.M.e();
                    Ky.b(sb2, c0648qa4.d.h, this.b.K.e());
                    Ky.b(sb, c0648qa4.d.i, -this.b.M.e());
                    c0398jc.d(iQ);
                    return;
                }
                if (i3 == 1) {
                    c0398jc.d(c0648qa6.q());
                }
            }
        } else if (this.d == 4 && (c0648qa2 = (c0648qa = this.b).V) != null && ((i = c0648qa2.r0[0]) == 1 || i == 4)) {
            Ky.b(sb2, c0648qa2.d.h, c0648qa.K.e());
            Ky.b(sb, c0648qa2.d.i, -this.b.M.e());
            return;
        }
        if (c0398jc.j) {
            C0648qa c0648qa7 = this.b;
            if (c0648qa7.a) {
                C0540na[] c0540naArr = c0648qa7.S;
                C0540na c0540na = c0540naArr[0];
                C0540na c0540na2 = c0540na.f;
                if (c0540na2 != null && c0540naArr[1].f != null) {
                    if (c0648qa7.x()) {
                        sb2.f = this.b.S[0].e();
                        sb.f = -this.b.S[1].e();
                        return;
                    }
                    Sb sbH = Ky.h(this.b.S[0]);
                    if (sbH != null) {
                        Ky.b(sb2, sbH, this.b.S[0].e());
                    }
                    Sb sbH2 = Ky.h(this.b.S[1]);
                    if (sbH2 != null) {
                        Ky.b(sb, sbH2, -this.b.S[1].e());
                    }
                    sb2.b = true;
                    sb.b = true;
                    return;
                }
                if (c0540na2 != null) {
                    Sb sbH3 = Ky.h(c0540na);
                    if (sbH3 != null) {
                        Ky.b(sb2, sbH3, this.b.S[0].e());
                        Ky.b(sb, sb2, c0398jc.g);
                        return;
                    }
                    return;
                }
                C0540na c0540na3 = c0540naArr[1];
                if (c0540na3.f != null) {
                    Sb sbH4 = Ky.h(c0540na3);
                    if (sbH4 != null) {
                        Ky.b(sb, sbH4, -this.b.S[1].e());
                        Ky.b(sb2, sb, -c0398jc.g);
                        return;
                    }
                    return;
                }
                if ((c0648qa7 instanceof Sg) || c0648qa7.V == null || c0648qa7.i(7).f != null) {
                    return;
                }
                C0648qa c0648qa8 = this.b;
                Ky.b(sb2, c0648qa8.V.d.h, c0648qa8.r());
                Ky.b(sb, sb2, c0398jc.g);
                return;
            }
        }
        if (this.d == 3) {
            C0648qa c0648qa9 = this.b;
            int i4 = c0648qa9.s;
            if (i4 == 2) {
                C0648qa c0648qa10 = c0648qa9.V;
                if (c0648qa10 != null) {
                    C0398jc c0398jc2 = c0648qa10.e.e;
                    c0398jc.l.add(c0398jc2);
                    c0398jc2.k.add(c0398jc);
                    c0398jc.b = true;
                    c0398jc.k.add(sb2);
                    c0398jc.k.add(sb);
                }
            } else if (i4 == 3) {
                if (c0648qa9.t == 3) {
                    sb2.a = this;
                    sb.a = this;
                    C0958yx c0958yx = c0648qa9.e;
                    c0958yx.h.a = this;
                    c0958yx.i.a = this;
                    c0398jc.a = this;
                    if (c0648qa9.y()) {
                        c0398jc.l.add(this.b.e.e);
                        this.b.e.e.k.add(c0398jc);
                        C0958yx c0958yx2 = this.b.e;
                        c0958yx2.e.a = this;
                        c0398jc.l.add(c0958yx2.h);
                        c0398jc.l.add(this.b.e.i);
                        this.b.e.h.k.add(c0398jc);
                        this.b.e.i.k.add(c0398jc);
                    } else if (this.b.x()) {
                        this.b.e.e.l.add(c0398jc);
                        c0398jc.k.add(this.b.e.e);
                    } else {
                        this.b.e.e.l.add(c0398jc);
                    }
                } else {
                    C0398jc c0398jc3 = c0648qa9.e.e;
                    c0398jc.l.add(c0398jc3);
                    c0398jc3.k.add(c0398jc);
                    this.b.e.h.k.add(c0398jc);
                    this.b.e.i.k.add(c0398jc);
                    c0398jc.b = true;
                    c0398jc.k.add(sb2);
                    c0398jc.k.add(sb);
                    sb2.l.add(c0398jc);
                    sb.l.add(c0398jc);
                }
            }
        }
        C0648qa c0648qa11 = this.b;
        C0540na[] c0540naArr2 = c0648qa11.S;
        C0540na c0540na4 = c0540naArr2[0];
        C0540na c0540na5 = c0540na4.f;
        if (c0540na5 != null && c0540naArr2[1].f != null) {
            if (c0648qa11.x()) {
                sb2.f = this.b.S[0].e();
                sb.f = -this.b.S[1].e();
                return;
            }
            Sb sbH5 = Ky.h(this.b.S[0]);
            Sb sbH6 = Ky.h(this.b.S[1]);
            if (sbH5 != null) {
                sbH5.b(this);
            }
            if (sbH6 != null) {
                sbH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (c0540na5 != null) {
            Sb sbH7 = Ky.h(c0540na4);
            if (sbH7 != null) {
                Ky.b(sb2, sbH7, this.b.S[0].e());
                c(sb, sb2, 1, c0398jc);
                return;
            }
            return;
        }
        C0540na c0540na6 = c0540naArr2[1];
        if (c0540na6.f != null) {
            Sb sbH8 = Ky.h(c0540na6);
            if (sbH8 != null) {
                Ky.b(sb, sbH8, -this.b.S[1].e());
                c(sb2, sb, -1, c0398jc);
                return;
            }
            return;
        }
        if ((c0648qa11 instanceof Sg) || (c0648qa3 = c0648qa11.V) == null) {
            return;
        }
        Ky.b(sb2, c0648qa3.d.h, c0648qa11.r());
        c(sb, sb2, 1, c0398jc);
    }

    @Override // defpackage.Ky
    public final void e() {
        Sb sb = this.h;
        if (sb.j) {
            this.b.a0 = sb.g;
        }
    }

    @Override // defpackage.Ky
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.Ky
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void n() {
        this.g = false;
        Sb sb = this.h;
        sb.c();
        sb.j = false;
        Sb sb2 = this.i;
        sb2.c();
        sb2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.j0;
    }
}
