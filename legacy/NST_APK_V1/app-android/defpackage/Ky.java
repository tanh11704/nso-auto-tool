package defpackage;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Ky implements Qb {
    public int a;
    public C0648qa b;
    public C0844vr c;
    public int d;
    public final C0398jc e = new C0398jc(this);
    public int f = 0;
    public boolean g = false;
    public final Sb h = new Sb(this);
    public final Sb i = new Sb(this);
    public int j = 1;

    public Ky(C0648qa c0648qa) {
        this.b = c0648qa;
    }

    public static void b(Sb sb, Sb sb2, int i) {
        sb.l.add(sb2);
        sb.f = i;
        sb2.k.add(sb);
    }

    public static Sb h(C0540na c0540na) {
        C0540na c0540na2 = c0540na.f;
        if (c0540na2 == null) {
            return null;
        }
        int iS = P5.s(c0540na2.e);
        C0648qa c0648qa = c0540na2.d;
        if (iS == 1) {
            return c0648qa.d.h;
        }
        if (iS == 2) {
            return c0648qa.e.h;
        }
        if (iS == 3) {
            return c0648qa.d.i;
        }
        if (iS == 4) {
            return c0648qa.e.i;
        }
        if (iS != 5) {
            return null;
        }
        return c0648qa.e.k;
    }

    public static Sb i(C0540na c0540na, int i) {
        C0540na c0540na2 = c0540na.f;
        if (c0540na2 == null) {
            return null;
        }
        C0648qa c0648qa = c0540na2.d;
        Ky ky = i == 0 ? c0648qa.d : c0648qa.e;
        int iS = P5.s(c0540na2.e);
        if (iS == 1 || iS == 2) {
            return ky.h;
        }
        if (iS == 3 || iS == 4) {
            return ky.i;
        }
        return null;
    }

    public final void c(Sb sb, Sb sb2, int i, C0398jc c0398jc) {
        sb.l.add(sb2);
        sb.l.add(this.e);
        sb.h = i;
        sb.i = c0398jc;
        sb2.k.add(sb);
        c0398jc.k.add(sb);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            C0648qa c0648qa = this.b;
            int i3 = c0648qa.w;
            iMax = Math.max(c0648qa.v, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            C0648qa c0648qa2 = this.b;
            int i4 = c0648qa2.z;
            iMax = Math.max(c0648qa2.y, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public long j() {
        C0398jc c0398jc = this.e;
        if (c0398jc.j) {
            return c0398jc.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    public final void l(C0540na c0540na, C0540na c0540na2, int i) {
        C0398jc c0398jc;
        float f;
        int i2;
        Sb sbH = h(c0540na);
        Sb sbH2 = h(c0540na2);
        if (sbH.j && sbH2.j) {
            int iE = c0540na.e() + sbH.g;
            int iE2 = sbH2.g - c0540na2.e();
            int i3 = iE2 - iE;
            C0398jc c0398jc2 = this.e;
            if (!c0398jc2.j && this.d == 3) {
                int i4 = this.a;
                if (i4 == 0) {
                    c0398jc2.d(g(i3, i));
                } else if (i4 == 1) {
                    c0398jc2.d(Math.min(g(c0398jc2.m, i), i3));
                } else if (i4 == 2) {
                    C0648qa c0648qa = this.b;
                    C0648qa c0648qa2 = c0648qa.V;
                    if (c0648qa2 != null) {
                        C0398jc c0398jc3 = (i == 0 ? c0648qa2.d : c0648qa2.e).e;
                        if (c0398jc3.j) {
                            c0398jc2.d(g((int) ((c0398jc3.g * (i == 0 ? c0648qa.x : c0648qa.A)) + 0.5f), i));
                        }
                    }
                } else if (i4 == 3) {
                    C0648qa c0648qa3 = this.b;
                    Ky ky = c0648qa3.d;
                    if (ky.d == 3 && ky.a == 3) {
                        C0958yx c0958yx = c0648qa3.e;
                        if (c0958yx.d != 3 || c0958yx.a != 3) {
                            if (i == 0) {
                                ky = c0648qa3.e;
                            }
                            c0398jc = ky.e;
                            if (c0398jc.j) {
                                f = c0648qa3.Y;
                                if (i == 1) {
                                    i2 = (int) ((c0398jc.g / f) + 0.5f);
                                } else {
                                    i2 = (int) ((f * c0398jc.g) + 0.5f);
                                }
                                c0398jc2.d(i2);
                            }
                        }
                    } else {
                        if (i == 0) {
                            ky = c0648qa3.e;
                        }
                        c0398jc = ky.e;
                        if (c0398jc.j) {
                            f = c0648qa3.Y;
                            if (i == 1) {
                                i2 = (int) ((c0398jc.g / f) + 0.5f);
                            } else {
                                i2 = (int) ((f * c0398jc.g) + 0.5f);
                            }
                            c0398jc2.d(i2);
                        }
                    }
                }
            }
            if (c0398jc2.j) {
                int i5 = c0398jc2.g;
                Sb sb = this.i;
                Sb sb2 = this.h;
                if (i5 == i3) {
                    sb2.d(iE);
                    sb.d(iE2);
                    return;
                }
                C0648qa c0648qa4 = this.b;
                float f2 = i == 0 ? c0648qa4.f0 : c0648qa4.g0;
                if (sbH == sbH2) {
                    iE = sbH.g;
                    iE2 = sbH2.g;
                    f2 = 0.5f;
                }
                sb2.d((int) ((((iE2 - iE) - i5) * f2) + iE + 0.5f));
                sb.d(sb2.g + c0398jc2.g);
            }
        }
    }

    @Override // defpackage.Qb
    public void a(Qb qb) {
    }
}
