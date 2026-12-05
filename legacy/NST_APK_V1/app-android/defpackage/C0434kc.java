package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: kc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Direct.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0434kc {
    public static final C0965z4.a a = new C0965z4.a();

    public static boolean a(C0648qa c0648qa) {
        int[] iArr = c0648qa.r0;
        int i = iArr[0];
        int i2 = iArr[1];
        C0648qa c0648qa2 = c0648qa.V;
        C0683ra c0683ra = c0648qa2 != null ? (C0683ra) c0648qa2 : null;
        if (c0683ra != null) {
            int i3 = c0683ra.r0[0];
        }
        if (c0683ra != null) {
            int i4 = c0683ra.r0[1];
        }
        boolean z = i == 1 || c0648qa.A() || i == 2 || (i == 3 && c0648qa.s == 0 && c0648qa.Y == 0.0f && c0648qa.t(0)) || (i == 3 && c0648qa.s == 1 && c0648qa.u(0, c0648qa.q()));
        boolean z2 = i2 == 1 || c0648qa.B() || i2 == 2 || (i2 == 3 && c0648qa.t == 0 && c0648qa.Y == 0.0f && c0648qa.t(1)) || (i2 == 3 && c0648qa.t == 1 && c0648qa.u(1, c0648qa.k()));
        if (c0648qa.Y <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static void b(int i, C0965z4.b bVar, C0648qa c0648qa, boolean z) {
        C0540na c0540na;
        C0540na c0540na2;
        C0540na c0540na3;
        C0540na c0540na4;
        if (c0648qa.n) {
            return;
        }
        if (!(c0648qa instanceof C0683ra) && c0648qa.z() && a(c0648qa)) {
            C0683ra.V(c0648qa, bVar, new C0965z4.a());
        }
        C0540na c0540naI = c0648qa.i(2);
        C0540na c0540naI2 = c0648qa.i(4);
        int iD = c0540naI.d();
        int iD2 = c0540naI2.d();
        HashSet<C0540na> hashSet = c0540naI.a;
        char c = 0;
        if (hashSet != null && c0540naI.c) {
            Iterator<C0540na> it = hashSet.iterator();
            while (it.hasNext()) {
                C0540na next = it.next();
                C0648qa c0648qa2 = next.d;
                int i2 = i + 1;
                boolean zA = a(c0648qa2);
                if (c0648qa2.z() && zA) {
                    C0683ra.V(c0648qa2, bVar, new C0965z4.a());
                }
                C0540na c0540na5 = c0648qa2.K;
                C0540na c0540na6 = c0648qa2.M;
                boolean z2 = (next == c0540na5 && (c0540na4 = c0540na6.f) != null && c0540na4.c) || (next == c0540na6 && (c0540na3 = c0540na5.f) != null && c0540na3.c);
                int i3 = c0648qa2.r0[c];
                if (i3 != 3 || zA) {
                    if (!c0648qa2.z()) {
                        if (next == c0540na5 && c0540na6.f == null) {
                            int iE = c0540na5.e() + iD;
                            c0648qa2.J(iE, c0648qa2.q() + iE);
                            b(i2, bVar, c0648qa2, z);
                        } else if (next == c0540na6 && c0540na5.f == null) {
                            int iE2 = iD - c0540na6.e();
                            c0648qa2.J(iE2 - c0648qa2.q(), iE2);
                            b(i2, bVar, c0648qa2, z);
                        } else if (z2 && !c0648qa2.x()) {
                            c(i2, bVar, c0648qa2, z);
                        }
                    }
                } else if (i3 == 3 && c0648qa2.w >= 0 && c0648qa2.v >= 0 && ((c0648qa2.i0 == 8 || (c0648qa2.s == 0 && c0648qa2.Y == 0.0f)) && !c0648qa2.x() && !c0648qa2.H && z2 && !c0648qa2.x())) {
                    d(i2, c0648qa, bVar, c0648qa2, z);
                }
                c = 0;
            }
        }
        if (c0648qa instanceof Bg) {
            return;
        }
        HashSet<C0540na> hashSet2 = c0540naI2.a;
        if (hashSet2 != null && c0540naI2.c) {
            Iterator<C0540na> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C0540na next2 = it2.next();
                C0648qa c0648qa3 = next2.d;
                int i4 = i + 1;
                boolean zA2 = a(c0648qa3);
                if (c0648qa3.z() && zA2) {
                    C0683ra.V(c0648qa3, bVar, new C0965z4.a());
                }
                C0540na c0540na7 = c0648qa3.K;
                C0540na c0540na8 = c0648qa3.M;
                boolean z3 = (next2 == c0540na7 && (c0540na2 = c0540na8.f) != null && c0540na2.c) || (next2 == c0540na8 && (c0540na = c0540na7.f) != null && c0540na.c);
                int i5 = c0648qa3.r0[0];
                if (i5 != 3 || zA2) {
                    if (!c0648qa3.z()) {
                        if (next2 == c0540na7 && c0540na8.f == null) {
                            int iE3 = c0540na7.e() + iD2;
                            c0648qa3.J(iE3, c0648qa3.q() + iE3);
                            b(i4, bVar, c0648qa3, z);
                        } else if (next2 == c0540na8 && c0540na7.f == null) {
                            int iE4 = iD2 - c0540na8.e();
                            c0648qa3.J(iE4 - c0648qa3.q(), iE4);
                            b(i4, bVar, c0648qa3, z);
                        } else if (z3 && !c0648qa3.x()) {
                            c(i4, bVar, c0648qa3, z);
                        }
                    }
                } else if (i5 == 3 && c0648qa3.w >= 0 && c0648qa3.v >= 0) {
                    if (c0648qa3.i0 != 8) {
                        if (c0648qa3.s == 0) {
                            if (c0648qa3.Y == 0.0f) {
                            }
                        }
                    }
                    if (!c0648qa3.x() && !c0648qa3.H && z3 && !c0648qa3.x()) {
                        d(i4, c0648qa, bVar, c0648qa3, z);
                    }
                }
            }
        }
        c0648qa.n = true;
    }

    public static void c(int i, C0965z4.b bVar, C0648qa c0648qa, boolean z) {
        float f = c0648qa.f0;
        C0540na c0540na = c0648qa.K;
        int iD = c0540na.f.d();
        C0540na c0540na2 = c0648qa.M;
        int iD2 = c0540na2.f.d();
        int iE = c0540na.e() + iD;
        int iE2 = iD2 - c0540na2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = c0648qa.q();
        int i2 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i2 = (iD - iD2) - iQ;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iD;
        int i4 = i3 + iQ;
        if (iD > iD2) {
            i4 = i3 - iQ;
        }
        c0648qa.J(i3, i4);
        b(i + 1, bVar, c0648qa, z);
    }

    public static void d(int i, C0648qa c0648qa, C0965z4.b bVar, C0648qa c0648qa2, boolean z) {
        float f = c0648qa2.f0;
        C0540na c0540na = c0648qa2.K;
        int iE = c0540na.e() + c0540na.f.d();
        C0540na c0540na2 = c0648qa2.M;
        int iD = c0540na2.f.d() - c0540na2.e();
        if (iD >= iE) {
            int iQ = c0648qa2.q();
            if (c0648qa2.i0 != 8) {
                int i2 = c0648qa2.s;
                if (i2 == 2) {
                    iQ = (int) (c0648qa2.f0 * 0.5f * (c0648qa instanceof C0683ra ? c0648qa.q() : c0648qa.V.q()));
                } else if (i2 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(c0648qa2.v, iQ);
                int i3 = c0648qa2.w;
                if (i3 > 0) {
                    iQ = Math.min(i3, iQ);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iQ)) + 0.5f));
            c0648qa2.J(i4, iQ + i4);
            b(i + 1, bVar, c0648qa2, z);
        }
    }

    public static void e(int i, C0965z4.b bVar, C0648qa c0648qa) {
        float f = c0648qa.g0;
        C0540na c0540na = c0648qa.L;
        int iD = c0540na.f.d();
        C0540na c0540na2 = c0648qa.N;
        int iD2 = c0540na2.f.d();
        int iE = c0540na.e() + iD;
        int iE2 = iD2 - c0540na2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = c0648qa.k();
        int i2 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i2 = (iD - iD2) - iK;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iD + i3;
        int i5 = i4 + iK;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iK;
        }
        c0648qa.K(i4, i5);
        g(i + 1, bVar, c0648qa);
    }

    public static void f(int i, C0648qa c0648qa, C0965z4.b bVar, C0648qa c0648qa2) {
        float f = c0648qa2.g0;
        C0540na c0540na = c0648qa2.L;
        int iE = c0540na.e() + c0540na.f.d();
        C0540na c0540na2 = c0648qa2.N;
        int iD = c0540na2.f.d() - c0540na2.e();
        if (iD >= iE) {
            int iK = c0648qa2.k();
            if (c0648qa2.i0 != 8) {
                int i2 = c0648qa2.t;
                if (i2 == 2) {
                    iK = (int) (f * 0.5f * (c0648qa instanceof C0683ra ? c0648qa.k() : c0648qa.V.k()));
                } else if (i2 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(c0648qa2.y, iK);
                int i3 = c0648qa2.z;
                if (i3 > 0) {
                    iK = Math.min(i3, iK);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iK)) + 0.5f));
            c0648qa2.K(i4, iK + i4);
            g(i + 1, bVar, c0648qa2);
        }
    }

    public static void g(int i, C0965z4.b bVar, C0648qa c0648qa) {
        C0540na c0540na;
        C0540na c0540na2;
        C0540na c0540na3;
        C0540na c0540na4;
        C0540na c0540na5;
        if (c0648qa.o) {
            return;
        }
        if (!(c0648qa instanceof C0683ra) && c0648qa.z() && a(c0648qa)) {
            C0683ra.V(c0648qa, bVar, new C0965z4.a());
        }
        C0540na c0540naI = c0648qa.i(3);
        C0540na c0540naI2 = c0648qa.i(5);
        int iD = c0540naI.d();
        int iD2 = c0540naI2.d();
        HashSet<C0540na> hashSet = c0540naI.a;
        if (hashSet != null && c0540naI.c) {
            Iterator<C0540na> it = hashSet.iterator();
            while (it.hasNext()) {
                C0540na next = it.next();
                C0648qa c0648qa2 = next.d;
                int i2 = i + 1;
                boolean zA = a(c0648qa2);
                if (c0648qa2.z() && zA) {
                    C0683ra.V(c0648qa2, bVar, new C0965z4.a());
                }
                C0540na c0540na6 = c0648qa2.L;
                C0540na c0540na7 = c0648qa2.N;
                boolean z = (next == c0540na6 && (c0540na5 = c0540na7.f) != null && c0540na5.c) || (next == c0540na7 && (c0540na4 = c0540na6.f) != null && c0540na4.c);
                int i3 = c0648qa2.r0[1];
                if (i3 != 3 || zA) {
                    if (!c0648qa2.z()) {
                        if (next == c0540na6 && c0540na7.f == null) {
                            int iE = c0540na6.e() + iD;
                            c0648qa2.K(iE, c0648qa2.k() + iE);
                            g(i2, bVar, c0648qa2);
                        } else if (next == c0540na7 && c0540na6.f == null) {
                            int iE2 = iD - c0540na7.e();
                            c0648qa2.K(iE2 - c0648qa2.k(), iE2);
                            g(i2, bVar, c0648qa2);
                        } else if (z && !c0648qa2.y()) {
                            e(i2, bVar, c0648qa2);
                        }
                    }
                } else if (i3 == 3 && c0648qa2.z >= 0 && c0648qa2.y >= 0 && (c0648qa2.i0 == 8 || (c0648qa2.t == 0 && c0648qa2.Y == 0.0f))) {
                    if (!c0648qa2.y() && !c0648qa2.H && z && !c0648qa2.y()) {
                        f(i2, c0648qa, bVar, c0648qa2);
                    }
                }
            }
        }
        if (c0648qa instanceof Bg) {
            return;
        }
        HashSet<C0540na> hashSet2 = c0540naI2.a;
        if (hashSet2 != null && c0540naI2.c) {
            Iterator<C0540na> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                C0540na next2 = it2.next();
                C0648qa c0648qa3 = next2.d;
                int i4 = i + 1;
                boolean zA2 = a(c0648qa3);
                if (c0648qa3.z() && zA2) {
                    C0683ra.V(c0648qa3, bVar, new C0965z4.a());
                }
                C0540na c0540na8 = c0648qa3.L;
                C0540na c0540na9 = c0648qa3.N;
                boolean z2 = (next2 == c0540na8 && (c0540na3 = c0540na9.f) != null && c0540na3.c) || (next2 == c0540na9 && (c0540na2 = c0540na8.f) != null && c0540na2.c);
                int i5 = c0648qa3.r0[1];
                if (i5 != 3 || zA2) {
                    if (!c0648qa3.z()) {
                        if (next2 == c0540na8 && c0540na9.f == null) {
                            int iE3 = c0540na8.e() + iD2;
                            c0648qa3.K(iE3, c0648qa3.k() + iE3);
                            g(i4, bVar, c0648qa3);
                        } else if (next2 == c0540na9 && c0540na8.f == null) {
                            int iE4 = iD2 - c0540na9.e();
                            c0648qa3.K(iE4 - c0648qa3.k(), iE4);
                            g(i4, bVar, c0648qa3);
                        } else if (z2 && !c0648qa3.y()) {
                            e(i4, bVar, c0648qa3);
                        }
                    }
                } else if (i5 == 3 && c0648qa3.z >= 0 && c0648qa3.y >= 0) {
                    if (c0648qa3.i0 != 8) {
                        if (c0648qa3.t == 0) {
                            if (c0648qa3.Y == 0.0f) {
                            }
                        }
                    }
                    if (!c0648qa3.y() && !c0648qa3.H && z2 && !c0648qa3.y()) {
                        f(i4, c0648qa, bVar, c0648qa3);
                    }
                }
            }
        }
        C0540na c0540naI3 = c0648qa.i(6);
        if (c0540naI3.a != null && c0540naI3.c) {
            int iD3 = c0540naI3.d();
            for (C0540na c0540na10 : c0540naI3.a) {
                C0648qa c0648qa4 = c0540na10.d;
                int i6 = i + 1;
                boolean zA3 = a(c0648qa4);
                if (c0648qa4.z() && zA3) {
                    C0683ra.V(c0648qa4, bVar, new C0965z4.a());
                }
                if (c0648qa4.r0[1] != 3 || zA3) {
                    if (!c0648qa4.z() && c0540na10 == (c0540na = c0648qa4.O)) {
                        int iE5 = c0540na10.e() + iD3;
                        if (c0648qa4.F) {
                            int i7 = iE5 - c0648qa4.c0;
                            int i8 = c0648qa4.X + i7;
                            c0648qa4.b0 = i7;
                            c0648qa4.L.l(i7);
                            c0648qa4.N.l(i8);
                            c0540na.l(iE5);
                            c0648qa4.m = true;
                        }
                        g(i6, bVar, c0648qa4);
                    }
                }
            }
        }
        c0648qa.o = true;
    }
}
