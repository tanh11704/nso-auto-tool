package defpackage;

/* JADX INFO: renamed from: yx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0958yx extends Ky {
    public final Sb k;
    public C0821v4 l;

    public C0958yx(C0648qa c0648qa) {
        super(c0648qa);
        Sb sb = new Sb(this);
        this.k = sb;
        this.l = null;
        this.h.e = 6;
        this.i.e = 7;
        sb.e = 8;
        this.f = 1;
    }

    @Override // defpackage.Ky, defpackage.Qb
    public final void a(Qb qb) {
        float f;
        float f2;
        float f3;
        int i;
        if (P5.s(this.j) == 3) {
            C0648qa c0648qa = this.b;
            l(c0648qa.L, c0648qa.N, 1);
            return;
        }
        C0398jc c0398jc = this.e;
        if (c0398jc.c && !c0398jc.j && this.d == 3) {
            C0648qa c0648qa2 = this.b;
            int i2 = c0648qa2.t;
            if (i2 == 2) {
                C0648qa c0648qa3 = c0648qa2.V;
                if (c0648qa3 != null) {
                    C0398jc c0398jc2 = c0648qa3.e.e;
                    if (c0398jc2.j) {
                        c0398jc.d((int) ((c0398jc2.g * c0648qa2.A) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                C0398jc c0398jc3 = c0648qa2.d.e;
                if (c0398jc3.j) {
                    int i3 = c0648qa2.Z;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = c0398jc3.g * c0648qa2.Y;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = c0398jc3.g;
                            f2 = c0648qa2.Y;
                        }
                        c0398jc.d(i);
                    } else {
                        f = c0398jc3.g;
                        f2 = c0648qa2.Y;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    c0398jc.d(i);
                }
            }
        }
        Sb sb = this.h;
        if (sb.c) {
            Sb sb2 = this.i;
            if (sb2.c) {
                if (sb.j && sb2.j && c0398jc.j) {
                    return;
                }
                if (!c0398jc.j && this.d == 3) {
                    C0648qa c0648qa4 = this.b;
                    if (c0648qa4.s == 0 && !c0648qa4.y()) {
                        Sb sb3 = (Sb) sb.l.get(0);
                        Sb sb4 = (Sb) sb2.l.get(0);
                        int i4 = sb3.g + sb.f;
                        int i5 = sb4.g + sb2.f;
                        sb.d(i4);
                        sb2.d(i5);
                        c0398jc.d(i5 - i4);
                        return;
                    }
                }
                if (!c0398jc.j && this.d == 3 && this.a == 1 && sb.l.size() > 0 && sb2.l.size() > 0) {
                    Sb sb5 = (Sb) sb.l.get(0);
                    int i6 = (((Sb) sb2.l.get(0)).g + sb2.f) - (sb5.g + sb.f);
                    int i7 = c0398jc.m;
                    if (i6 < i7) {
                        c0398jc.d(i6);
                    } else {
                        c0398jc.d(i7);
                    }
                }
                if (c0398jc.j && sb.l.size() > 0 && sb2.l.size() > 0) {
                    Sb sb6 = (Sb) sb.l.get(0);
                    Sb sb7 = (Sb) sb2.l.get(0);
                    int i8 = sb6.g;
                    int i9 = sb.f + i8;
                    int i10 = sb7.g;
                    int i11 = sb2.f + i10;
                    float f4 = this.b.g0;
                    if (sb6 == sb7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    sb.d((int) ((((i10 - i8) - c0398jc.g) * f4) + i8 + 0.5f));
                    sb2.d(sb.g + c0398jc.g);
                }
            }
        }
    }

    @Override // defpackage.Ky
    public final void d() {
        C0648qa c0648qa;
        C0648qa c0648qa2;
        C0648qa c0648qa3;
        C0648qa c0648qa4;
        C0648qa c0648qa5 = this.b;
        boolean z = c0648qa5.a;
        C0398jc c0398jc = this.e;
        if (z) {
            c0398jc.d(c0648qa5.k());
        }
        boolean z2 = c0398jc.j;
        Sb sb = this.i;
        Sb sb2 = this.h;
        if (!z2) {
            C0648qa c0648qa6 = this.b;
            this.d = c0648qa6.r0[1];
            if (c0648qa6.F) {
                this.l = new C0821v4(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (c0648qa4 = this.b.V) != null && c0648qa4.r0[1] == 1) {
                    int iK = (c0648qa4.k() - this.b.L.e()) - this.b.N.e();
                    Ky.b(sb2, c0648qa4.e.h, this.b.L.e());
                    Ky.b(sb, c0648qa4.e.i, -this.b.N.e());
                    c0398jc.d(iK);
                    return;
                }
                if (i == 1) {
                    c0398jc.d(this.b.k());
                }
            }
        } else if (this.d == 4 && (c0648qa2 = (c0648qa = this.b).V) != null && c0648qa2.r0[1] == 1) {
            Ky.b(sb2, c0648qa2.e.h, c0648qa.L.e());
            Ky.b(sb, c0648qa2.e.i, -this.b.N.e());
            return;
        }
        boolean z3 = c0398jc.j;
        Sb sb3 = this.k;
        if (z3) {
            C0648qa c0648qa7 = this.b;
            if (c0648qa7.a) {
                C0540na[] c0540naArr = c0648qa7.S;
                C0540na c0540na = c0540naArr[2];
                C0540na c0540na2 = c0540na.f;
                if (c0540na2 != null && c0540naArr[3].f != null) {
                    if (c0648qa7.y()) {
                        sb2.f = this.b.S[2].e();
                        sb.f = -this.b.S[3].e();
                    } else {
                        Sb sbH = Ky.h(this.b.S[2]);
                        if (sbH != null) {
                            Ky.b(sb2, sbH, this.b.S[2].e());
                        }
                        Sb sbH2 = Ky.h(this.b.S[3]);
                        if (sbH2 != null) {
                            Ky.b(sb, sbH2, -this.b.S[3].e());
                        }
                        sb2.b = true;
                        sb.b = true;
                    }
                    C0648qa c0648qa8 = this.b;
                    if (c0648qa8.F) {
                        Ky.b(sb3, sb2, c0648qa8.c0);
                        return;
                    }
                    return;
                }
                if (c0540na2 != null) {
                    Sb sbH3 = Ky.h(c0540na);
                    if (sbH3 != null) {
                        Ky.b(sb2, sbH3, this.b.S[2].e());
                        Ky.b(sb, sb2, c0398jc.g);
                        C0648qa c0648qa9 = this.b;
                        if (c0648qa9.F) {
                            Ky.b(sb3, sb2, c0648qa9.c0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C0540na c0540na3 = c0540naArr[3];
                if (c0540na3.f != null) {
                    Sb sbH4 = Ky.h(c0540na3);
                    if (sbH4 != null) {
                        Ky.b(sb, sbH4, -this.b.S[3].e());
                        Ky.b(sb2, sb, -c0398jc.g);
                    }
                    C0648qa c0648qa10 = this.b;
                    if (c0648qa10.F) {
                        Ky.b(sb3, sb2, c0648qa10.c0);
                        return;
                    }
                    return;
                }
                C0540na c0540na4 = c0540naArr[4];
                if (c0540na4.f != null) {
                    Sb sbH5 = Ky.h(c0540na4);
                    if (sbH5 != null) {
                        Ky.b(sb3, sbH5, 0);
                        Ky.b(sb2, sb3, -this.b.c0);
                        Ky.b(sb, sb2, c0398jc.g);
                        return;
                    }
                    return;
                }
                if ((c0648qa7 instanceof Sg) || c0648qa7.V == null || c0648qa7.i(7).f != null) {
                    return;
                }
                C0648qa c0648qa11 = this.b;
                Ky.b(sb2, c0648qa11.V.e.h, c0648qa11.s());
                Ky.b(sb, sb2, c0398jc.g);
                C0648qa c0648qa12 = this.b;
                if (c0648qa12.F) {
                    Ky.b(sb3, sb2, c0648qa12.c0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            c0398jc.b(this);
        } else {
            C0648qa c0648qa13 = this.b;
            int i2 = c0648qa13.t;
            if (i2 == 2) {
                C0648qa c0648qa14 = c0648qa13.V;
                if (c0648qa14 != null) {
                    C0398jc c0398jc2 = c0648qa14.e.e;
                    c0398jc.l.add(c0398jc2);
                    c0398jc2.k.add(c0398jc);
                    c0398jc.b = true;
                    c0398jc.k.add(sb2);
                    c0398jc.k.add(sb);
                }
            } else if (i2 == 3 && !c0648qa13.y()) {
                C0648qa c0648qa15 = this.b;
                if (c0648qa15.s != 3) {
                    C0398jc c0398jc3 = c0648qa15.d.e;
                    c0398jc.l.add(c0398jc3);
                    c0398jc3.k.add(c0398jc);
                    c0398jc.b = true;
                    c0398jc.k.add(sb2);
                    c0398jc.k.add(sb);
                }
            }
        }
        C0648qa c0648qa16 = this.b;
        C0540na[] c0540naArr2 = c0648qa16.S;
        C0540na c0540na5 = c0540naArr2[2];
        C0540na c0540na6 = c0540na5.f;
        if (c0540na6 != null && c0540naArr2[3].f != null) {
            if (c0648qa16.y()) {
                sb2.f = this.b.S[2].e();
                sb.f = -this.b.S[3].e();
            } else {
                Sb sbH6 = Ky.h(this.b.S[2]);
                Sb sbH7 = Ky.h(this.b.S[3]);
                if (sbH6 != null) {
                    sbH6.b(this);
                }
                if (sbH7 != null) {
                    sbH7.b(this);
                }
                this.j = 4;
            }
            if (this.b.F) {
                c(sb3, sb2, 1, this.l);
            }
        } else if (c0540na6 != null) {
            Sb sbH8 = Ky.h(c0540na5);
            if (sbH8 != null) {
                Ky.b(sb2, sbH8, this.b.S[2].e());
                c(sb, sb2, 1, c0398jc);
                if (this.b.F) {
                    c(sb3, sb2, 1, this.l);
                }
                if (this.d == 3) {
                    C0648qa c0648qa17 = this.b;
                    if (c0648qa17.Y > 0.0f) {
                        Vg vg = c0648qa17.d;
                        if (vg.d == 3) {
                            vg.e.k.add(c0398jc);
                            c0398jc.l.add(this.b.d.e);
                            c0398jc.a = this;
                        }
                    }
                }
            }
        } else {
            C0540na c0540na7 = c0540naArr2[3];
            if (c0540na7.f != null) {
                Sb sbH9 = Ky.h(c0540na7);
                if (sbH9 != null) {
                    Ky.b(sb, sbH9, -this.b.S[3].e());
                    c(sb2, sb, -1, c0398jc);
                    if (this.b.F) {
                        c(sb3, sb2, 1, this.l);
                    }
                }
            } else {
                C0540na c0540na8 = c0540naArr2[4];
                if (c0540na8.f != null) {
                    Sb sbH10 = Ky.h(c0540na8);
                    if (sbH10 != null) {
                        Ky.b(sb3, sbH10, 0);
                        c(sb2, sb3, -1, this.l);
                        c(sb, sb2, 1, c0398jc);
                    }
                } else if (!(c0648qa16 instanceof Sg) && (c0648qa3 = c0648qa16.V) != null) {
                    Ky.b(sb2, c0648qa3.e.h, c0648qa16.s());
                    c(sb, sb2, 1, c0398jc);
                    if (this.b.F) {
                        c(sb3, sb2, 1, this.l);
                    }
                    if (this.d == 3) {
                        C0648qa c0648qa18 = this.b;
                        if (c0648qa18.Y > 0.0f) {
                            Vg vg2 = c0648qa18.d;
                            if (vg2.d == 3) {
                                vg2.e.k.add(c0398jc);
                                c0398jc.l.add(this.b.d.e);
                                c0398jc.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (c0398jc.l.size() == 0) {
            c0398jc.c = true;
        }
    }

    @Override // defpackage.Ky
    public final void e() {
        Sb sb = this.h;
        if (sb.j) {
            this.b.b0 = sb.g;
        }
    }

    @Override // defpackage.Ky
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.Ky
    public final boolean k() {
        return this.d != 3 || this.b.t == 0;
    }

    public final void m() {
        this.g = false;
        Sb sb = this.h;
        sb.c();
        sb.j = false;
        Sb sb2 = this.i;
        sb2.c();
        sb2.j = false;
        Sb sb3 = this.k;
        sb3.c();
        sb3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.j0;
    }
}
