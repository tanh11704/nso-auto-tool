package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gj {
    public static boolean p = false;
    public static int q = 1000;
    public final Ap c;
    public C0569o3[] f;
    public final C0391j5 l;
    public C0569o3 o;
    public boolean a = false;
    public int b = 0;
    public int d = 32;
    public int e = 32;
    public boolean g = false;
    public boolean[] h = new boolean[32];
    public int i = 1;
    public int j = 0;
    public int k = 32;
    public C0487lt[] m = new C0487lt[q];
    public int n = 0;

    /* JADX INFO: compiled from: LinearSystem.java */
    public interface a {
        C0487lt a(boolean[] zArr);
    }

    public Gj() {
        this.f = null;
        this.f = new C0569o3[32];
        s();
        C0391j5 c0391j5 = new C0391j5(0);
        this.l = c0391j5;
        this.c = new Ap(c0391j5);
        this.o = new C0569o3(c0391j5);
    }

    public static int n(Object obj) {
        C0487lt c0487lt = ((C0540na) obj).i;
        if (c0487lt != null) {
            return (int) (c0487lt.f + 0.5f);
        }
        return 0;
    }

    public final C0487lt a(int i) {
        C0437kf c0437kf = (C0437kf) this.l.b;
        int i2 = c0437kf.a;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = (Object[]) c0437kf.b;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            c0437kf.a = i3;
            obj = obj2;
        }
        C0487lt c0487lt = (C0487lt) obj;
        if (c0487lt == null) {
            c0487lt = new C0487lt(i);
            c0487lt.m = i;
        } else {
            c0487lt.c();
            c0487lt.m = i;
        }
        int i4 = this.n;
        int i5 = q;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            q = i6;
            this.m = (C0487lt[]) Arrays.copyOf(this.m, i6);
        }
        C0487lt[] c0487ltArr = this.m;
        int i7 = this.n;
        this.n = i7 + 1;
        c0487ltArr[i7] = c0487lt;
        return c0487lt;
    }

    public final void b(C0487lt c0487lt, C0487lt c0487lt2, int i, float f, C0487lt c0487lt3, C0487lt c0487lt4, int i2, int i3) {
        C0569o3 c0569o3L = l();
        if (c0487lt2 == c0487lt3) {
            c0569o3L.d.j(c0487lt, 1.0f);
            c0569o3L.d.j(c0487lt4, 1.0f);
            c0569o3L.d.j(c0487lt2, -2.0f);
        } else if (f == 0.5f) {
            c0569o3L.d.j(c0487lt, 1.0f);
            c0569o3L.d.j(c0487lt2, -1.0f);
            c0569o3L.d.j(c0487lt3, -1.0f);
            c0569o3L.d.j(c0487lt4, 1.0f);
            if (i > 0 || i2 > 0) {
                c0569o3L.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            c0569o3L.d.j(c0487lt, -1.0f);
            c0569o3L.d.j(c0487lt2, 1.0f);
            c0569o3L.b = i;
        } else if (f >= 1.0f) {
            c0569o3L.d.j(c0487lt4, -1.0f);
            c0569o3L.d.j(c0487lt3, 1.0f);
            c0569o3L.b = -i2;
        } else {
            float f2 = 1.0f - f;
            c0569o3L.d.j(c0487lt, f2 * 1.0f);
            c0569o3L.d.j(c0487lt2, f2 * (-1.0f));
            c0569o3L.d.j(c0487lt3, (-1.0f) * f);
            c0569o3L.d.j(c0487lt4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                c0569o3L.b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            c0569o3L.b(this, i3);
        }
        c(c0569o3L);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x019b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    public final void c(C0569o3 c0569o3) {
        boolean z;
        boolean z2;
        C0487lt c0487ltF;
        ArrayList<C0487lt> arrayList;
        if (this.j + 1 >= this.k || this.i + 1 >= this.e) {
            o();
        }
        if (c0569o3.e) {
            z = false;
        } else {
            if (this.f.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int iD = c0569o3.d.d();
                    int i = 0;
                    while (true) {
                        arrayList = c0569o3.c;
                        if (i >= iD) {
                            break;
                        }
                        C0487lt c0487ltF2 = c0569o3.d.f(i);
                        if (c0487ltF2.d != -1 || c0487ltF2.g) {
                            arrayList.add(c0487ltF2);
                        }
                        i++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            C0487lt c0487lt = arrayList.get(i2);
                            if (c0487lt.g) {
                                c0569o3.h(this, c0487lt, true);
                            } else {
                                c0569o3.i(this, this.f[c0487lt.d], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (c0569o3.a != null && c0569o3.d.d() == 0) {
                    c0569o3.e = true;
                    this.a = true;
                }
            }
            if (c0569o3.e()) {
                return;
            }
            float f = c0569o3.b;
            if (f < 0.0f) {
                c0569o3.b = f * (-1.0f);
                c0569o3.d.k();
            }
            int iD2 = c0569o3.d.d();
            C0487lt c0487lt2 = null;
            C0487lt c0487lt3 = null;
            float f2 = 0.0f;
            boolean z4 = false;
            float f3 = 0.0f;
            boolean z5 = false;
            for (int i3 = 0; i3 < iD2; i3++) {
                float fA = c0569o3.d.a(i3);
                C0487lt c0487ltF3 = c0569o3.d.f(i3);
                if (c0487ltF3.m == 1) {
                    if (c0487lt2 == null) {
                        if (c0487ltF3.l <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c0487lt2 = c0487ltF3;
                        f2 = fA;
                    } else if (f2 > fA) {
                        if (c0487ltF3.l <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c0487lt2 = c0487ltF3;
                        f2 = fA;
                    } else if (!z4 && c0487ltF3.l <= 1) {
                        c0487lt2 = c0487ltF3;
                        f2 = fA;
                        z4 = true;
                    }
                } else if (c0487lt2 == null && fA < 0.0f) {
                    if (c0487lt3 == null) {
                        if (c0487ltF3.l <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c0487lt3 = c0487ltF3;
                        f3 = fA;
                    } else if (f3 > fA) {
                        if (c0487ltF3.l <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c0487lt3 = c0487ltF3;
                        f3 = fA;
                    } else if (!z5 && c0487ltF3.l <= 1) {
                        c0487lt3 = c0487ltF3;
                        f3 = fA;
                        z5 = true;
                    }
                }
            }
            if (c0487lt2 == null) {
                c0487lt2 = c0487lt3;
            }
            if (c0487lt2 == null) {
                z2 = true;
            } else {
                c0569o3.g(c0487lt2);
                z2 = false;
            }
            if (c0569o3.d.d() == 0) {
                c0569o3.e = true;
            }
            if (z2) {
                if (this.i + 1 >= this.e) {
                    o();
                }
                C0487lt c0487ltA = a(3);
                int i4 = this.b + 1;
                this.b = i4;
                this.i++;
                c0487ltA.c = i4;
                C0391j5 c0391j5 = this.l;
                ((C0487lt[]) c0391j5.c)[i4] = c0487ltA;
                c0569o3.a = c0487ltA;
                int i5 = this.j;
                h(c0569o3);
                if (this.j == i5 + 1) {
                    C0569o3 c0569o4 = this.o;
                    c0569o4.getClass();
                    c0569o4.a = null;
                    c0569o4.d.clear();
                    for (int i6 = 0; i6 < c0569o3.d.d(); i6++) {
                        c0569o4.d.g(c0569o3.d.f(i6), c0569o3.d.a(i6), true);
                    }
                    r(this.o);
                    if (c0487ltA.d == -1) {
                        if (c0569o3.a == c0487ltA && (c0487ltF = c0569o3.f(null, c0487ltA)) != null) {
                            c0569o3.g(c0487ltF);
                        }
                        if (!c0569o3.e) {
                            c0569o3.a.e(this, c0569o3);
                        }
                        ((C0437kf) c0391j5.a).a(c0569o3);
                        this.j--;
                    }
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            C0487lt c0487lt4 = c0569o3.a;
            if (c0487lt4 == null) {
                return;
            }
            if (c0487lt4.m != 1 && c0569o3.b < 0.0f) {
                return;
            }
        }
        if (z) {
            return;
        }
        h(c0569o3);
    }

    public final void d(C0487lt c0487lt, int i) {
        int i2 = c0487lt.d;
        if (i2 == -1) {
            c0487lt.d(this, i);
            for (int i3 = 0; i3 < this.b + 1; i3++) {
                C0487lt c0487lt2 = ((C0487lt[]) this.l.c)[i3];
            }
            return;
        }
        if (i2 == -1) {
            C0569o3 c0569o3L = l();
            c0569o3L.a = c0487lt;
            float f = i;
            c0487lt.f = f;
            c0569o3L.b = f;
            c0569o3L.e = true;
            c(c0569o3L);
            return;
        }
        C0569o3 c0569o3 = this.f[i2];
        if (c0569o3.e) {
            c0569o3.b = i;
            return;
        }
        if (c0569o3.d.d() == 0) {
            c0569o3.e = true;
            c0569o3.b = i;
            return;
        }
        C0569o3 c0569o3L2 = l();
        if (i < 0) {
            c0569o3L2.b = i * (-1);
            c0569o3L2.d.j(c0487lt, 1.0f);
        } else {
            c0569o3L2.b = i;
            c0569o3L2.d.j(c0487lt, -1.0f);
        }
        c(c0569o3L2);
    }

    public final void e(C0487lt c0487lt, C0487lt c0487lt2, int i, int i2) {
        if (i2 == 8 && c0487lt2.g && c0487lt.d == -1) {
            c0487lt.d(this, c0487lt2.f + i);
            return;
        }
        C0569o3 c0569o3L = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            c0569o3L.b = i;
        }
        if (z) {
            c0569o3L.d.j(c0487lt, 1.0f);
            c0569o3L.d.j(c0487lt2, -1.0f);
        } else {
            c0569o3L.d.j(c0487lt, -1.0f);
            c0569o3L.d.j(c0487lt2, 1.0f);
        }
        if (i2 != 8) {
            c0569o3L.b(this, i2);
        }
        c(c0569o3L);
    }

    public final void f(C0487lt c0487lt, C0487lt c0487lt2, int i, int i2) {
        C0569o3 c0569o3L = l();
        C0487lt c0487ltM = m();
        c0487ltM.e = 0;
        c0569o3L.c(c0487lt, c0487lt2, c0487ltM, i);
        if (i2 != 8) {
            c0569o3L.d.j(j(i2), (int) (c0569o3L.d.b(c0487ltM) * (-1.0f)));
        }
        c(c0569o3L);
    }

    public final void g(C0487lt c0487lt, C0487lt c0487lt2, int i, int i2) {
        C0569o3 c0569o3L = l();
        C0487lt c0487ltM = m();
        c0487ltM.e = 0;
        c0569o3L.d(c0487lt, c0487lt2, c0487ltM, i);
        if (i2 != 8) {
            c0569o3L.d.j(j(i2), (int) (c0569o3L.d.b(c0487ltM) * (-1.0f)));
        }
        c(c0569o3L);
    }

    public final void h(C0569o3 c0569o3) {
        int i;
        if (c0569o3.e) {
            c0569o3.a.d(this, c0569o3.b);
        } else {
            C0569o3[] c0569o3Arr = this.f;
            int i2 = this.j;
            c0569o3Arr[i2] = c0569o3;
            C0487lt c0487lt = c0569o3.a;
            c0487lt.d = i2;
            this.j = i2 + 1;
            c0487lt.e(this, c0569o3);
        }
        if (this.a) {
            int i3 = 0;
            while (i3 < this.j) {
                if (this.f[i3] == null) {
                    System.out.println("WTF");
                }
                C0569o3 c0569o4 = this.f[i3];
                if (c0569o4 != null && c0569o4.e) {
                    c0569o4.a.d(this, c0569o4.b);
                    ((C0437kf) this.l.a).a(c0569o4);
                    this.f[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.j;
                        if (i4 >= i) {
                            break;
                        }
                        C0569o3[] c0569o3Arr2 = this.f;
                        int i6 = i4 - 1;
                        C0569o3 c0569o5 = c0569o3Arr2[i4];
                        c0569o3Arr2[i6] = c0569o5;
                        C0487lt c0487lt2 = c0569o5.a;
                        if (c0487lt2.d == i4) {
                            c0487lt2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f[i5] = null;
                    }
                    this.j = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.j; i++) {
            C0569o3 c0569o3 = this.f[i];
            c0569o3.a.f = c0569o3.b;
        }
    }

    public final C0487lt j(int i) {
        if (this.i + 1 >= this.e) {
            o();
        }
        C0487lt c0487ltA = a(4);
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        c0487ltA.c = i2;
        c0487ltA.e = i;
        ((C0487lt[]) this.l.c)[i2] = c0487ltA;
        Ap ap = this.c;
        ap.h.a = c0487ltA;
        float[] fArr = c0487ltA.i;
        Arrays.fill(fArr, 0.0f);
        fArr[c0487ltA.e] = 1.0f;
        ap.j(c0487ltA);
        return c0487ltA;
    }

    public final C0487lt k(Object obj) {
        C0487lt c0487lt = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            o();
        }
        if (obj instanceof C0540na) {
            C0540na c0540na = (C0540na) obj;
            c0487lt = c0540na.i;
            if (c0487lt == null) {
                c0540na.k();
                c0487lt = c0540na.i;
            }
            int i = c0487lt.c;
            C0391j5 c0391j5 = this.l;
            if (i == -1 || i > this.b || ((C0487lt[]) c0391j5.c)[i] == null) {
                if (i != -1) {
                    c0487lt.c();
                }
                int i2 = this.b + 1;
                this.b = i2;
                this.i++;
                c0487lt.c = i2;
                c0487lt.m = 1;
                ((C0487lt[]) c0391j5.c)[i2] = c0487lt;
            }
        }
        return c0487lt;
    }

    public final C0569o3 l() {
        Object obj;
        C0391j5 c0391j5 = this.l;
        C0437kf c0437kf = (C0437kf) c0391j5.a;
        int i = c0437kf.a;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = (Object[]) c0437kf.b;
            obj = objArr[i2];
            objArr[i2] = null;
            c0437kf.a = i2;
        } else {
            obj = null;
        }
        C0569o3 c0569o3 = (C0569o3) obj;
        if (c0569o3 == null) {
            return new C0569o3(c0391j5);
        }
        c0569o3.a = null;
        c0569o3.d.clear();
        c0569o3.b = 0.0f;
        c0569o3.e = false;
        return c0569o3;
    }

    public final C0487lt m() {
        if (this.i + 1 >= this.e) {
            o();
        }
        C0487lt c0487ltA = a(3);
        int i = this.b + 1;
        this.b = i;
        this.i++;
        c0487ltA.c = i;
        ((C0487lt[]) this.l.c)[i] = c0487ltA;
        return c0487ltA;
    }

    public final void o() {
        int i = this.d * 2;
        this.d = i;
        this.f = (C0569o3[]) Arrays.copyOf(this.f, i);
        C0391j5 c0391j5 = this.l;
        c0391j5.c = (C0487lt[]) Arrays.copyOf((C0487lt[]) c0391j5.c, this.d);
        int i2 = this.d;
        this.h = new boolean[i2];
        this.e = i2;
        this.k = i2;
    }

    public final void p() {
        Ap ap = this.c;
        if (ap.e()) {
            i();
            return;
        }
        if (!this.g) {
            q(ap);
            return;
        }
        for (int i = 0; i < this.j; i++) {
            if (!this.f[i].e) {
                q(ap);
                return;
            }
        }
        i();
    }

    public final void q(a aVar) {
        for (int i = 0; i < this.j; i++) {
            C0569o3 c0569o3 = this.f[i];
            int i2 = 1;
            if (c0569o3.a.m != 1) {
                float f = 0.0f;
                if (c0569o3.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = 0;
                        int i5 = -1;
                        int i6 = -1;
                        int i7 = 0;
                        while (i4 < this.j) {
                            C0569o3 c0569o4 = this.f[i4];
                            if (c0569o4.a.m != i2 && !c0569o4.e && c0569o4.b < f) {
                                int iD = c0569o4.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    C0487lt c0487ltF = c0569o4.d.f(i8);
                                    float fB = c0569o4.d.b(c0487ltF);
                                    if (fB > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = c0487ltF.h[i9] / fB;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i6 = c0487ltF.c;
                                                i5 = i4;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i4++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i5 != -1) {
                            C0569o3 c0569o5 = this.f[i5];
                            c0569o5.a.d = -1;
                            c0569o5.g(((C0487lt[]) this.l.c)[i6]);
                            C0487lt c0487lt = c0569o5.a;
                            c0487lt.d = i5;
                            c0487lt.e(this, c0569o5);
                        } else {
                            z = true;
                        }
                        if (i3 > this.i / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        r(aVar);
        i();
    }

    public final void r(a aVar) {
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.i * 2) {
                return;
            }
            C0487lt c0487lt = ((C0569o3) aVar).a;
            if (c0487lt != null) {
                this.h[c0487lt.c] = true;
            }
            C0487lt c0487ltA = aVar.a(this.h);
            if (c0487ltA != null) {
                boolean[] zArr = this.h;
                int i3 = c0487ltA.c;
                if (zArr[i3]) {
                    return;
                } else {
                    zArr[i3] = true;
                }
            }
            if (c0487ltA != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.j; i5++) {
                    C0569o3 c0569o3 = this.f[i5];
                    if (c0569o3.a.m != 1 && !c0569o3.e && c0569o3.d.c(c0487ltA)) {
                        float fB = c0569o3.d.b(c0487ltA);
                        if (fB < 0.0f) {
                            float f2 = (-c0569o3.b) / fB;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    C0569o3 c0569o4 = this.f[i4];
                    c0569o4.a.d = -1;
                    c0569o4.g(c0487ltA);
                    C0487lt c0487lt2 = c0569o4.a;
                    c0487lt2.d = i4;
                    c0487lt2.e(this, c0569o4);
                }
            } else {
                z = true;
            }
        }
    }

    public final void s() {
        for (int i = 0; i < this.j; i++) {
            C0569o3 c0569o3 = this.f[i];
            if (c0569o3 != null) {
                ((C0437kf) this.l.a).a(c0569o3);
            }
            this.f[i] = null;
        }
    }

    public final void t() {
        C0391j5 c0391j5;
        int i = 0;
        while (true) {
            c0391j5 = this.l;
            C0487lt[] c0487ltArr = (C0487lt[]) c0391j5.c;
            if (i >= c0487ltArr.length) {
                break;
            }
            C0487lt c0487lt = c0487ltArr[i];
            if (c0487lt != null) {
                c0487lt.c();
            }
            i++;
        }
        C0437kf c0437kf = (C0437kf) c0391j5.b;
        C0487lt[] c0487ltArr2 = this.m;
        int length = this.n;
        c0437kf.getClass();
        if (length > c0487ltArr2.length) {
            length = c0487ltArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            C0487lt c0487lt2 = c0487ltArr2[i2];
            int i3 = c0437kf.a;
            Object[] objArr = (Object[]) c0437kf.b;
            if (i3 < objArr.length) {
                objArr[i3] = c0487lt2;
                c0437kf.a = i3 + 1;
            }
        }
        this.n = 0;
        Arrays.fill((C0487lt[]) c0391j5.c, (Object) null);
        this.b = 0;
        Ap ap = this.c;
        ap.g = 0;
        ap.b = 0.0f;
        this.i = 1;
        for (int i4 = 0; i4 < this.j; i4++) {
            C0569o3 c0569o3 = this.f[i4];
        }
        s();
        this.j = 0;
        this.o = new C0569o3(c0391j5);
    }
}
