package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rb {
    public final C0683ra a;
    public final C0683ra d;
    public C0965z4.b f;
    public final C0965z4.a g;
    public final ArrayList<C0844vr> h;
    public boolean b = true;
    public boolean c = true;
    public final ArrayList<Ky> e = new ArrayList<>();

    public Rb(C0683ra c0683ra) {
        new ArrayList();
        this.f = null;
        this.g = new C0965z4.a();
        this.h = new ArrayList<>();
        this.a = c0683ra;
        this.d = c0683ra;
    }

    public final void a(Sb sb, int i, int i2, ArrayList arrayList, C0844vr c0844vr) {
        Ky ky = sb.d;
        if (ky.c == null) {
            C0683ra c0683ra = this.a;
            if (ky == c0683ra.d || ky == c0683ra.e) {
                return;
            }
            if (c0844vr == null) {
                c0844vr = new C0844vr(ky);
                arrayList.add(c0844vr);
            }
            ky.c = c0844vr;
            c0844vr.b.add(ky);
            Sb sb2 = ky.h;
            for (Qb qb : sb2.k) {
                if (qb instanceof Sb) {
                    a((Sb) qb, i, 0, arrayList, c0844vr);
                }
            }
            Sb sb3 = ky.i;
            for (Qb qb2 : sb3.k) {
                if (qb2 instanceof Sb) {
                    a((Sb) qb2, i, 1, arrayList, c0844vr);
                }
            }
            if (i == 1 && (ky instanceof C0958yx)) {
                for (Qb qb3 : ((C0958yx) ky).k.k) {
                    if (qb3 instanceof Sb) {
                        a((Sb) qb3, i, 2, arrayList, c0844vr);
                    }
                }
            }
            Iterator it = sb2.l.iterator();
            while (it.hasNext()) {
                a((Sb) it.next(), i, 0, arrayList, c0844vr);
            }
            Iterator it2 = sb3.l.iterator();
            while (it2.hasNext()) {
                a((Sb) it2.next(), i, 1, arrayList, c0844vr);
            }
            if (i == 1 && (ky instanceof C0958yx)) {
                Iterator it3 = ((C0958yx) ky).k.l.iterator();
                while (it3.hasNext()) {
                    a((Sb) it3.next(), i, 2, arrayList, c0844vr);
                }
            }
        }
    }

    public final void b(C0683ra c0683ra) {
        int iQ;
        int i;
        int iK;
        for (C0648qa c0648qa : c0683ra.s0) {
            int[] iArr = c0648qa.r0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            if (c0648qa.i0 == 8) {
                c0648qa.a = true;
            } else {
                float f = c0648qa.x;
                if (f < 1.0f && i2 == 3) {
                    c0648qa.s = 2;
                }
                float f2 = c0648qa.A;
                if (f2 < 1.0f && i3 == 3) {
                    c0648qa.t = 2;
                }
                if (c0648qa.Y > 0.0f) {
                    if (i2 == 3 && (i3 == 2 || i3 == 1)) {
                        c0648qa.s = 3;
                    } else if (i3 == 3 && (i2 == 2 || i2 == 1)) {
                        c0648qa.t = 3;
                    } else if (i2 == 3 && i3 == 3) {
                        if (c0648qa.s == 0) {
                            c0648qa.s = 3;
                        }
                        if (c0648qa.t == 0) {
                            c0648qa.t = 3;
                        }
                    }
                }
                C0540na c0540na = c0648qa.M;
                C0540na c0540na2 = c0648qa.K;
                if (i2 == 3 && c0648qa.s == 1 && (c0540na2.f == null || c0540na.f == null)) {
                    i2 = 2;
                }
                C0540na c0540na3 = c0648qa.N;
                C0540na c0540na4 = c0648qa.L;
                int i4 = (i3 == 3 && c0648qa.t == 1 && (c0540na4.f == null || c0540na3.f == null)) ? 2 : i3;
                Vg vg = c0648qa.d;
                vg.d = i2;
                int i5 = c0648qa.s;
                vg.a = i5;
                C0958yx c0958yx = c0648qa.e;
                c0958yx.d = i4;
                int i6 = c0648qa.t;
                c0958yx.a = i6;
                if ((i2 == 4 || i2 == 1 || i2 == 2) && (i4 == 4 || i4 == 1 || i4 == 2)) {
                    int iQ2 = c0648qa.q();
                    if (i2 == 4) {
                        iQ = (c0683ra.q() - c0540na2.g) - c0540na.g;
                        i2 = 1;
                    } else {
                        iQ = iQ2;
                    }
                    int iK2 = c0648qa.k();
                    if (i4 == 4) {
                        iK = (c0683ra.k() - c0540na4.g) - c0540na3.g;
                        i = 1;
                    } else {
                        i = i4;
                        iK = iK2;
                    }
                    f(i2, iQ, i, iK, c0648qa);
                    c0648qa.d.e.d(c0648qa.q());
                    c0648qa.e.e.d(c0648qa.k());
                    c0648qa.a = true;
                } else {
                    int[] iArr2 = c0683ra.r0;
                    C0540na[] c0540naArr = c0648qa.S;
                    if (i2 == 3 && (i4 == 2 || i4 == 1)) {
                        if (i5 == 3) {
                            if (i4 == 2) {
                                f(2, 0, 2, 0, c0648qa);
                            }
                            int iK3 = c0648qa.k();
                            f(1, (int) ((iK3 * c0648qa.Y) + 0.5f), 1, iK3, c0648qa);
                            c0648qa.d.e.d(c0648qa.q());
                            c0648qa.e.e.d(c0648qa.k());
                            c0648qa.a = true;
                        } else if (i5 == 1) {
                            f(2, 0, i4, 0, c0648qa);
                            c0648qa.d.e.m = c0648qa.q();
                        } else if (i5 == 2) {
                            int i7 = iArr2[0];
                            if (i7 == 1 || i7 == 4) {
                                f(1, (int) ((f * c0683ra.q()) + 0.5f), i4, c0648qa.k(), c0648qa);
                                c0648qa.d.e.d(c0648qa.q());
                                c0648qa.e.e.d(c0648qa.k());
                                c0648qa.a = true;
                            }
                        } else if (c0540naArr[0].f == null || c0540naArr[1].f == null) {
                            f(2, 0, i4, 0, c0648qa);
                            c0648qa.d.e.d(c0648qa.q());
                            c0648qa.e.e.d(c0648qa.k());
                            c0648qa.a = true;
                        }
                    }
                    if (i4 == 3 && (i2 == 2 || i2 == 1)) {
                        if (i6 == 3) {
                            if (i2 == 2) {
                                f(2, 0, 2, 0, c0648qa);
                            }
                            int iQ3 = c0648qa.q();
                            float f3 = c0648qa.Y;
                            if (c0648qa.Z == -1) {
                                f3 = 1.0f / f3;
                            }
                            f(1, iQ3, 1, (int) ((iQ3 * f3) + 0.5f), c0648qa);
                            c0648qa.d.e.d(c0648qa.q());
                            c0648qa.e.e.d(c0648qa.k());
                            c0648qa.a = true;
                        } else if (i6 == 1) {
                            f(i2, 0, 2, 0, c0648qa);
                            c0648qa.e.e.m = c0648qa.k();
                        } else if (i6 == 2) {
                            int i8 = iArr2[1];
                            if (i8 == 1 || i8 == 4) {
                                f(i2, c0648qa.q(), 1, (int) ((f2 * c0683ra.k()) + 0.5f), c0648qa);
                                c0648qa.d.e.d(c0648qa.q());
                                c0648qa.e.e.d(c0648qa.k());
                                c0648qa.a = true;
                            }
                        } else if (c0540naArr[2].f == null || c0540naArr[3].f == null) {
                            f(2, 0, i4, 0, c0648qa);
                            c0648qa.d.e.d(c0648qa.q());
                            c0648qa.e.e.d(c0648qa.k());
                            c0648qa.a = true;
                        }
                    }
                    if (i2 == 3 && i4 == 3) {
                        if (i5 == 1 || i6 == 1) {
                            f(2, 0, 2, 0, c0648qa);
                            c0648qa.d.e.m = c0648qa.q();
                            c0648qa.e.e.m = c0648qa.k();
                        } else if (i6 == 2 && i5 == 2 && iArr2[0] == 1 && iArr2[1] == 1) {
                            f(1, (int) ((f * c0683ra.q()) + 0.5f), 1, (int) ((f2 * c0683ra.k()) + 0.5f), c0648qa);
                            c0648qa.d.e.d(c0648qa.q());
                            c0648qa.e.e.d(c0648qa.k());
                            c0648qa.a = true;
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        ArrayList<Ky> arrayList = this.e;
        arrayList.clear();
        C0683ra c0683ra = this.d;
        c0683ra.d.f();
        c0683ra.e.f();
        arrayList.add(c0683ra.d);
        arrayList.add(c0683ra.e);
        HashSet hashSet = null;
        for (C0648qa c0648qa : c0683ra.s0) {
            if (c0648qa instanceof Bg) {
                arrayList.add(new Cg((Bg) c0648qa));
            } else {
                if (c0648qa.x()) {
                    if (c0648qa.b == null) {
                        c0648qa.b = new C0717s8(c0648qa, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c0648qa.b);
                } else {
                    arrayList.add(c0648qa.d);
                }
                if (c0648qa.y()) {
                    if (c0648qa.c == null) {
                        c0648qa.c = new C0717s8(c0648qa, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c0648qa.c);
                } else {
                    arrayList.add(c0648qa.e);
                }
                if (c0648qa instanceof Sg) {
                    arrayList.add(new Rg(c0648qa));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<Ky> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (Ky ky : arrayList) {
            if (ky.b != c0683ra) {
                ky.d();
            }
        }
        ArrayList<C0844vr> arrayList2 = this.h;
        arrayList2.clear();
        C0683ra c0683ra2 = this.a;
        e(c0683ra2.d, 0, arrayList2);
        e(c0683ra2.e, 1, arrayList2);
        this.b = false;
    }

    public final int d(C0683ra c0683ra, int i) {
        ArrayList<C0844vr> arrayList;
        int i2;
        int i3;
        long j;
        float f;
        long j2;
        ArrayList<C0844vr> arrayList2 = this.h;
        int size = arrayList2.size();
        int i4 = 0;
        long jMax = 0;
        while (i4 < size) {
            Ky ky = arrayList2.get(i4).a;
            if (!(ky instanceof C0717s8) ? !(i != 0 ? (ky instanceof C0958yx) : (ky instanceof Vg)) : ((C0717s8) ky).f != i) {
                Sb sb = (i == 0 ? c0683ra.d : c0683ra.e).h;
                Sb sb2 = (i == 0 ? c0683ra.d : c0683ra.e).i;
                boolean zContains = ky.h.l.contains(sb);
                Sb sb3 = ky.i;
                boolean zContains2 = sb3.l.contains(sb2);
                long j3 = ky.j();
                Sb sb4 = ky.h;
                if (zContains && zContains2) {
                    long jB = C0844vr.b(sb4, 0L);
                    ArrayList<C0844vr> arrayList3 = arrayList2;
                    i2 = size;
                    long jA = C0844vr.a(sb3, 0L);
                    long j4 = jB - j3;
                    int i5 = sb3.f;
                    arrayList = arrayList3;
                    i3 = i4;
                    if (j4 >= (-i5)) {
                        j4 += (long) i5;
                    }
                    long j5 = (-jA) - j3;
                    long j6 = sb4.f;
                    long j7 = j5 - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    C0648qa c0648qa = ky.b;
                    if (i == 0) {
                        f = c0648qa.f0;
                    } else if (i == 1) {
                        f = c0648qa.g0;
                    } else {
                        c0648qa.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j2 = (long) ((j4 / (1.0f - f)) + (j7 / f));
                    } else {
                        j2 = 0;
                    }
                    float f2 = j2;
                    j = (((long) sb4.f) + ((((long) ((f2 * f) + 0.5f)) + j3) + ((long) V0.l(1.0f, f, f2, 0.5f)))) - ((long) sb3.f);
                } else {
                    arrayList = arrayList2;
                    i2 = size;
                    i3 = i4;
                    if (zContains) {
                        j = Math.max(C0844vr.b(sb4, sb4.f), ((long) sb4.f) + j3);
                    } else if (zContains2) {
                        j = Math.max(-C0844vr.a(sb3, sb3.f), ((long) (-sb3.f)) + j3);
                    } else {
                        j = (ky.j() + ((long) sb4.f)) - ((long) sb3.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i2 = size;
                i3 = i4;
                j = 0;
            }
            jMax = Math.max(jMax, j);
            i4 = i3 + 1;
            size = i2;
            arrayList2 = arrayList;
        }
        return (int) jMax;
    }

    public final void e(Ky ky, int i, ArrayList<C0844vr> arrayList) {
        Sb sb;
        Iterator it = ky.h.k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            sb = ky.i;
            if (!zHasNext) {
                break;
            }
            Qb qb = (Qb) it.next();
            if (qb instanceof Sb) {
                a((Sb) qb, i, 0, arrayList, null);
            } else if (qb instanceof Ky) {
                a(((Ky) qb).h, i, 0, arrayList, null);
            }
        }
        for (Qb qb2 : sb.k) {
            if (qb2 instanceof Sb) {
                a((Sb) qb2, i, 1, arrayList, null);
            } else if (qb2 instanceof Ky) {
                a(((Ky) qb2).i, i, 1, arrayList, null);
            }
        }
        if (i == 1) {
            for (Qb qb3 : ((C0958yx) ky).k.k) {
                if (qb3 instanceof Sb) {
                    a((Sb) qb3, i, 2, arrayList, null);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4, C0648qa c0648qa) {
        C0965z4.a aVar = this.g;
        aVar.a = i;
        aVar.b = i3;
        aVar.c = i2;
        aVar.d = i4;
        ((ConstraintLayout.b) this.f).b(c0648qa, aVar);
        c0648qa.O(aVar.e);
        c0648qa.L(aVar.f);
        c0648qa.F = aVar.h;
        c0648qa.I(aVar.g);
    }

    public final void g() {
        C0821v4 c0821v4;
        for (C0648qa c0648qa : this.a.s0) {
            if (!c0648qa.a) {
                int[] iArr = c0648qa.r0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = c0648qa.s;
                int i4 = c0648qa.t;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                C0398jc c0398jc = c0648qa.d.e;
                boolean z3 = c0398jc.j;
                C0398jc c0398jc2 = c0648qa.e.e;
                boolean z4 = c0398jc2.j;
                if (z3 && z4) {
                    f(1, c0398jc.g, 1, c0398jc2.g, c0648qa);
                    c0648qa.a = true;
                } else if (z3 && z) {
                    f(1, c0398jc.g, 2, c0398jc2.g, c0648qa);
                    if (i2 == 3) {
                        c0648qa.e.e.m = c0648qa.k();
                    } else {
                        c0648qa.e.e.d(c0648qa.k());
                        c0648qa.a = true;
                    }
                } else if (z4 && z2) {
                    f(2, c0398jc.g, 1, c0398jc2.g, c0648qa);
                    if (i == 3) {
                        c0648qa.d.e.m = c0648qa.q();
                    } else {
                        c0648qa.d.e.d(c0648qa.q());
                        c0648qa.a = true;
                    }
                }
                if (c0648qa.a && (c0821v4 = c0648qa.e.l) != null) {
                    c0821v4.d(c0648qa.c0);
                }
            }
        }
    }
}
