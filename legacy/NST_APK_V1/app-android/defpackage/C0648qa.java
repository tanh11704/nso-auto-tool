package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: renamed from: qa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintWidget.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0648qa {
    public float A;
    public int B;
    public float C;
    public final int[] D;
    public float E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final C0540na K;
    public final C0540na L;
    public final C0540na M;
    public final C0540na N;
    public final C0540na O;
    public final C0540na P;
    public final C0540na Q;
    public final C0540na R;
    public final C0540na[] S;
    public final ArrayList<C0540na> T;
    public final boolean[] U;
    public C0648qa V;
    public int W;
    public int X;
    public float Y;
    public int Z;
    public int a0;
    public C0717s8 b;
    public int b0;
    public C0717s8 c;
    public int c0;
    public int d0;
    public int e0;
    public float f0;
    public float g0;
    public Object h0;
    public int i0;
    public String j0;
    public String k;
    public int k0;
    public boolean l;
    public int l0;
    public boolean m;
    public final float[] m0;
    public boolean n;
    public final C0648qa[] n0;
    public boolean o;
    public final C0648qa[] o0;
    public int p;
    public int p0;
    public int q;
    public int q0;
    public int r;
    public final int[] r0;
    public int s;
    public int t;
    public final int[] u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;
    public boolean a = false;
    public Vg d = null;
    public C0958yx e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public final boolean h = true;
    public int i = -1;
    public int j = -1;

    public C0648qa() {
        new HashMap();
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{ReverbSourceControl.DISCONNECT, ReverbSourceControl.DISCONNECT};
        this.E = 0.0f;
        this.F = false;
        this.H = false;
        this.I = 0;
        this.J = 0;
        C0540na c0540na = new C0540na(this, 2);
        this.K = c0540na;
        C0540na c0540na2 = new C0540na(this, 3);
        this.L = c0540na2;
        C0540na c0540na3 = new C0540na(this, 4);
        this.M = c0540na3;
        C0540na c0540na4 = new C0540na(this, 5);
        this.N = c0540na4;
        C0540na c0540na5 = new C0540na(this, 6);
        this.O = c0540na5;
        C0540na c0540na6 = new C0540na(this, 8);
        this.P = c0540na6;
        C0540na c0540na7 = new C0540na(this, 9);
        this.Q = c0540na7;
        C0540na c0540na8 = new C0540na(this, 7);
        this.R = c0540na8;
        this.S = new C0540na[]{c0540na, c0540na3, c0540na2, c0540na4, c0540na5, c0540na8};
        ArrayList<C0540na> arrayList = new ArrayList<>();
        this.T = arrayList;
        this.U = new boolean[2];
        this.r0 = new int[]{1, 1};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        this.i0 = 0;
        this.j0 = null;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = new float[]{-1.0f, -1.0f};
        this.n0 = new C0648qa[]{null, null};
        this.o0 = new C0648qa[]{null, null};
        this.p0 = -1;
        this.q0 = -1;
        arrayList.add(c0540na);
        arrayList.add(c0540na2);
        arrayList.add(c0540na3);
        arrayList.add(c0540na4);
        arrayList.add(c0540na6);
        arrayList.add(c0540na7);
        arrayList.add(c0540na8);
        arrayList.add(c0540na5);
    }

    public static void G(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void H(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void o(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f) {
        sb.append(str);
        sb.append(" :  {\n");
        G(i, 0, "      size", sb);
        G(i2, 0, "      min", sb);
        G(i3, ReverbSourceControl.DISCONNECT, "      max", sb);
        G(i4, 0, "      matchMin", sb);
        G(i5, 0, "      matchDef", sb);
        H(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void p(StringBuilder sb, String str, C0540na c0540na) {
        if (c0540na.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(c0540na.f);
        sb.append("'");
        if (c0540na.h != Integer.MIN_VALUE || c0540na.g != 0) {
            sb.append(",");
            sb.append(c0540na.g);
            if (c0540na.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(c0540na.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public boolean A() {
        return this.l || (this.K.c && this.M.c);
    }

    public boolean B() {
        return this.m || (this.L.c && this.N.c);
    }

    public void C() {
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.R.j();
        this.V = null;
        this.E = 0.0f;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        int[] iArr = this.r0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.h0 = null;
        this.i0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        float[] fArr = this.m0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.p = -1;
        this.q = -1;
        int[] iArr2 = this.D;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.s = 0;
        this.t = 0;
        this.x = 1.0f;
        this.A = 1.0f;
        this.w = ReverbSourceControl.DISCONNECT;
        this.z = ReverbSourceControl.DISCONNECT;
        this.v = 0;
        this.y = 0;
        this.B = -1;
        this.C = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.H = false;
        boolean[] zArr2 = this.U;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.u;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.i = -1;
        this.j = -1;
    }

    public final void D() {
        C0648qa c0648qa = this.V;
        if (c0648qa != null && (c0648qa instanceof C0683ra)) {
            ((C0683ra) c0648qa).getClass();
        }
        ArrayList<C0540na> arrayList = this.T;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).j();
        }
    }

    public final void E() {
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        ArrayList<C0540na> arrayList = this.T;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0540na c0540na = arrayList.get(i);
            c0540na.c = false;
            c0540na.b = 0;
        }
    }

    public void F(C0391j5 c0391j5) {
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.O.k();
        this.R.k();
        this.P.k();
        this.Q.k();
    }

    public final void I(int i) {
        this.c0 = i;
        this.F = i > 0;
    }

    public final void J(int i, int i2) {
        if (this.l) {
            return;
        }
        this.K.l(i);
        this.M.l(i2);
        this.a0 = i;
        this.W = i2 - i;
        this.l = true;
    }

    public final void K(int i, int i2) {
        if (this.m) {
            return;
        }
        this.L.l(i);
        this.N.l(i2);
        this.b0 = i;
        this.X = i2 - i;
        if (this.F) {
            this.O.l(i + this.c0);
        }
        this.m = true;
    }

    public final void L(int i) {
        this.X = i;
        int i2 = this.e0;
        if (i < i2) {
            this.X = i2;
        }
    }

    public final void M(int i) {
        this.r0[0] = i;
    }

    public final void N(int i) {
        this.r0[1] = i;
    }

    public final void O(int i) {
        this.W = i;
        int i2 = this.d0;
        if (i < i2) {
            this.W = i2;
        }
    }

    public void P(boolean z, boolean z2) {
        int i;
        int i2;
        Vg vg = this.d;
        boolean z3 = z & vg.g;
        C0958yx c0958yx = this.e;
        boolean z4 = z2 & c0958yx.g;
        int i3 = vg.h.g;
        int i4 = c0958yx.h.g;
        int i5 = vg.i.g;
        int i6 = c0958yx.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.a0 = i3;
        }
        if (z4) {
            this.b0 = i4;
        }
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        int[] iArr = this.r0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.W)) {
                i8 = i2;
            }
            this.W = i8;
            int i10 = this.d0;
            if (i8 < i10) {
                this.W = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.X)) {
                i9 = i;
            }
            this.X = i9;
            int i11 = this.e0;
            if (i9 < i11) {
                this.X = i11;
            }
        }
    }

    public void Q(Gj gj, boolean z) {
        int i;
        int i2;
        C0958yx c0958yx;
        Vg vg;
        C0540na c0540na = this.K;
        gj.getClass();
        int iN = Gj.n(c0540na);
        int iN2 = Gj.n(this.L);
        int iN3 = Gj.n(this.M);
        int iN4 = Gj.n(this.N);
        if (z && (vg = this.d) != null) {
            Sb sb = vg.h;
            if (sb.j) {
                Sb sb2 = vg.i;
                if (sb2.j) {
                    iN = sb.g;
                    iN3 = sb2.g;
                }
            }
        }
        if (z && (c0958yx = this.e) != null) {
            Sb sb3 = c0958yx.h;
            if (sb3.j) {
                Sb sb4 = c0958yx.i;
                if (sb4.j) {
                    iN2 = sb3.g;
                    iN4 = sb4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.a0 = iN;
        this.b0 = iN2;
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        int[] iArr = this.r0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.W)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.X)) {
            i5 = i;
        }
        this.W = i4;
        this.X = i5;
        int i7 = this.e0;
        if (i5 < i7) {
            this.X = i7;
        }
        int i8 = this.d0;
        if (i4 < i8) {
            this.W = i8;
        }
        int i9 = this.w;
        if (i9 > 0 && i6 == 3) {
            this.W = Math.min(this.W, i9);
        }
        int i10 = this.z;
        if (i10 > 0 && iArr[1] == 3) {
            this.X = Math.min(this.X, i10);
        }
        int i11 = this.W;
        if (i4 != i11) {
            this.i = i11;
        }
        int i12 = this.X;
        if (i5 != i12) {
            this.j = i12;
        }
    }

    public final void a(C0683ra c0683ra, Gj gj, HashSet<C0648qa> hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            C0548ni.j(c0683ra, gj, this);
            hashSet.remove(this);
            b(gj, c0683ra.W(64));
        }
        if (i == 0) {
            HashSet<C0540na> hashSet2 = this.K.a;
            if (hashSet2 != null) {
                Iterator<C0540na> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().d.a(c0683ra, gj, hashSet, i, true);
                }
            }
            HashSet<C0540na> hashSet3 = this.M.a;
            if (hashSet3 != null) {
                Iterator<C0540na> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().d.a(c0683ra, gj, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<C0540na> hashSet4 = this.L.a;
        if (hashSet4 != null) {
            Iterator<C0540na> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().d.a(c0683ra, gj, hashSet, i, true);
            }
        }
        HashSet<C0540na> hashSet5 = this.N.a;
        if (hashSet5 != null) {
            Iterator<C0540na> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().d.a(c0683ra, gj, hashSet, i, true);
            }
        }
        HashSet<C0540na> hashSet6 = this.O.a;
        if (hashSet6 != null) {
            Iterator<C0540na> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().d.a(c0683ra, gj, hashSet, i, true);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void b(defpackage.Gj r60, boolean r61) {
        /*
            Method dump skipped, instruction units count: 2058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0648qa.b(Gj, boolean):void");
    }

    public boolean c() {
        return this.i0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x0208  */
    /* JADX WARN: Code duplicated, block: B:128:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0391 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x039a  */
    /* JADX WARN: Code duplicated, block: B:223:0x039e  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:229:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:232:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:235:0x0403  */
    /* JADX WARN: Code duplicated, block: B:244:0x0414  */
    /* JADX WARN: Code duplicated, block: B:245:0x0416 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x0435  */
    /* JADX WARN: Code duplicated, block: B:255:0x0439 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:263:0x044b  */
    /* JADX WARN: Code duplicated, block: B:266:0x0451  */
    /* JADX WARN: Code duplicated, block: B:267:0x0453 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:270:0x0459 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0462  */
    /* JADX WARN: Code duplicated, block: B:277:0x0466  */
    /* JADX WARN: Code duplicated, block: B:280:0x046c  */
    /* JADX WARN: Code duplicated, block: B:282:0x0470  */
    /* JADX WARN: Code duplicated, block: B:284:0x0474  */
    /* JADX WARN: Code duplicated, block: B:285:0x0476  */
    /* JADX WARN: Code duplicated, block: B:289:0x047f  */
    /* JADX WARN: Code duplicated, block: B:291:0x0485 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:297:0x049d  */
    /* JADX WARN: Code duplicated, block: B:299:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:300:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:302:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:304:0x04b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:311:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:316:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:324:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:345:0x0529  */
    /* JADX WARN: Code duplicated, block: B:353:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final void d(Gj gj, boolean z, boolean z2, boolean z3, boolean z4, C0487lt c0487lt, C0487lt c0487lt2, int i, boolean z5, C0540na c0540na, C0540na c0540na2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        boolean z12;
        boolean z13;
        int iMin;
        int i10;
        boolean z14;
        boolean z15;
        C0487lt c0487ltK;
        C0487lt c0487ltK2;
        char c;
        char c2;
        C0540na c0540na3;
        C0487lt c0487lt3;
        int i11;
        boolean z16;
        boolean z17;
        boolean z18;
        int i12;
        int i13;
        boolean z19;
        C0487lt c0487lt4;
        boolean z20;
        boolean z21;
        C0487lt c0487lt5;
        C0648qa c0648qa;
        int iMax;
        int iE;
        int iMin2;
        int i14;
        HashSet<C0540na> hashSet;
        int i15;
        int i16;
        int i17;
        boolean z22;
        boolean z23;
        int i18;
        int i19;
        int i20 = i8;
        int i21 = i9;
        C0487lt c0487ltK3 = gj.k(c0540na);
        C0487lt c0487ltK4 = gj.k(c0540na2);
        C0487lt c0487ltK5 = gj.k(c0540na.f);
        C0487lt c0487ltK6 = gj.k(c0540na2.f);
        boolean zH = c0540na.h();
        boolean zH2 = c0540na2.h();
        boolean zH3 = this.R.h();
        int i22 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i22++;
        }
        int i23 = i22;
        int i24 = z6 ? 3 : i6;
        int iS = P5.s(i);
        boolean z24 = (iS == 0 || iS == 1 || iS != 2 || i24 == 4) ? false : true;
        int i25 = this.i;
        if (i25 == -1 || !z) {
            i25 = i3;
            z12 = z24;
        } else {
            this.i = -1;
            z12 = false;
        }
        int i26 = this.j;
        if (i26 == -1 || z) {
            z13 = z12;
        } else {
            this.j = -1;
            i25 = i26;
            z13 = false;
        }
        int i27 = i25;
        if (this.i0 == 8) {
            iMin = 0;
            z13 = false;
        } else {
            iMin = i27;
        }
        if (z11) {
            if (!zH && !zH2 && !zH3) {
                gj.d(c0487ltK3, i2);
            } else if (zH && !zH2) {
                gj.e(c0487ltK3, c0487ltK5, c0540na.e(), 8);
            }
        }
        if (z13) {
            if (i23 == 2 || z6 || !(i24 == 1 || i24 == 0)) {
                if (i20 == -2) {
                    i20 = iMin;
                }
                if (i21 == -2) {
                    i21 = iMin;
                }
                if (iMin > 0 && i24 != 1) {
                    iMin = 0;
                }
                if (i20 > 0) {
                    gj.f(c0487ltK4, c0487ltK3, i20, 8);
                    iMin = Math.max(iMin, i20);
                }
                if (i21 > 0) {
                    if (!z2 || i24 != 1) {
                        gj.g(c0487ltK4, c0487ltK3, i21, 8);
                    }
                    iMin = Math.min(iMin, i21);
                }
                if (i24 == 1) {
                    if (z2) {
                        gj.e(c0487ltK4, c0487ltK3, iMin, 8);
                    } else if (z8) {
                        gj.e(c0487ltK4, c0487ltK3, iMin, 5);
                        gj.g(c0487ltK4, c0487ltK3, iMin, 8);
                    } else {
                        gj.e(c0487ltK4, c0487ltK3, iMin, 5);
                        gj.g(c0487ltK4, c0487ltK3, iMin, 8);
                    }
                } else if (i24 == 2) {
                    int i28 = c0540na.e;
                    if (i28 == 3 || i28 == 5) {
                        c0487ltK = gj.k(this.V.i(3));
                        c0487ltK2 = gj.k(this.V.i(5));
                    } else {
                        c0487ltK = gj.k(this.V.i(2));
                        c0487ltK2 = gj.k(this.V.i(4));
                    }
                    C0569o3 c0569o3L = gj.l();
                    c0569o3L.d.j(c0487ltK4, -1.0f);
                    c0569o3L.d.j(c0487ltK3, 1.0f);
                    c0569o3L.d.j(c0487ltK2, f2);
                    c0569o3L.d.j(c0487ltK, -f2);
                    gj.c(c0569o3L);
                    z15 = z4;
                    i10 = i20;
                    z14 = z2 ? false : z13;
                } else {
                    i10 = i20;
                    z14 = z13;
                    z15 = true;
                }
            } else {
                int iMax2 = Math.max(i20, iMin);
                if (i21 > 0) {
                    iMax2 = Math.min(i21, iMax2);
                }
                gj.e(c0487ltK4, c0487ltK3, iMax2, 8);
                z15 = z4;
                i10 = i20;
                z14 = false;
            }
            if (z11) {
                c = 1;
                c2 = 2;
            } else {
                if (z8) {
                    if (!zH || zH2 || zH3) {
                        if (zH || zH2) {
                            if (zH && zH2) {
                                gj.e(c0487ltK4, c0487lt3, -c0540na2.e(), 8);
                                if (z2) {
                                    c0487lt3 = c0487ltK6;
                                    gj.f(c0487ltK3, c0487lt, 0, 5);
                                }
                            } else {
                                c0487lt3 = c0487ltK6;
                                if (!zH && zH2) {
                                    C0648qa c0648qa2 = c0540na.f.d;
                                    c0540na2 = c0540na2;
                                    C0648qa c0648qa3 = c0540na2.f.d;
                                    C0648qa c0648qa4 = this.V;
                                    int i29 = 6;
                                    if (z14) {
                                        if (i24 == 0) {
                                            if (i21 != 0 || i10 != 0) {
                                                i11 = 5;
                                                z22 = true;
                                                z23 = false;
                                                z17 = true;
                                                i18 = 5;
                                            } else if (c0487ltK5.g && c0487lt3.g) {
                                                gj.e(c0487ltK3, c0487ltK5, c0540na.e(), 8);
                                                gj.e(c0487ltK4, c0487lt3, -c0540na2.e(), 8);
                                                return;
                                            } else {
                                                i11 = 8;
                                                z22 = false;
                                                z23 = true;
                                                z17 = false;
                                                i18 = 8;
                                            }
                                            if ((c0648qa2 instanceof C0606p4) || (c0648qa3 instanceof C0606p4)) {
                                                i12 = 6;
                                                i13 = 4;
                                            } else {
                                                i13 = i18;
                                                i12 = 6;
                                            }
                                            z18 = z23;
                                            z16 = z22;
                                            i24 = i24;
                                        } else {
                                            if (i24 == 2) {
                                                if ((c0648qa2 instanceof C0606p4) || (c0648qa3 instanceof C0606p4)) {
                                                    i11 = 5;
                                                    z16 = true;
                                                    z17 = true;
                                                    z18 = false;
                                                    i12 = 6;
                                                    i13 = 4;
                                                } else {
                                                    i24 = i24;
                                                    i11 = 5;
                                                    z16 = true;
                                                    z17 = true;
                                                    z18 = false;
                                                    i12 = 6;
                                                    i13 = 5;
                                                }
                                            } else if (i24 == 1) {
                                                i11 = 8;
                                                z16 = true;
                                                z17 = true;
                                                z18 = false;
                                                i12 = 6;
                                                i13 = 4;
                                            } else if (i24 == 3) {
                                                i24 = i24;
                                                if (this.B == -1) {
                                                    if (z9) {
                                                        c0487lt2 = c0487lt2;
                                                        i11 = 8;
                                                        z16 = true;
                                                        z17 = true;
                                                        z18 = true;
                                                        i12 = z2 ? 5 : 4;
                                                    } else {
                                                        c0487lt2 = c0487lt2;
                                                        i11 = 8;
                                                        z16 = true;
                                                        z17 = true;
                                                        z18 = true;
                                                        i12 = 8;
                                                    }
                                                } else if (z6) {
                                                    if (i7 == 2 || i7 == 1) {
                                                        i11 = 5;
                                                        i17 = 4;
                                                    } else {
                                                        i11 = 8;
                                                        i17 = 5;
                                                    }
                                                    i13 = i17;
                                                    z16 = true;
                                                    z17 = true;
                                                    z18 = true;
                                                    i12 = 6;
                                                } else if (i21 > 0) {
                                                    c0487lt2 = c0487lt2;
                                                    i11 = 5;
                                                    z16 = true;
                                                    z17 = true;
                                                    z18 = true;
                                                    i12 = 6;
                                                } else {
                                                    if (i21 != 0 || i10 != 0) {
                                                        i11 = 5;
                                                    } else if (z9) {
                                                        i11 = (c0648qa2 == c0648qa4 || c0648qa3 == c0648qa4) ? 5 : 4;
                                                    } else {
                                                        c0487lt2 = c0487lt2;
                                                        i11 = 5;
                                                        z16 = true;
                                                        z17 = true;
                                                        z18 = true;
                                                        i12 = 6;
                                                        i13 = 8;
                                                    }
                                                    z16 = true;
                                                    z17 = true;
                                                    z18 = true;
                                                    i12 = 6;
                                                    i13 = 4;
                                                }
                                                i13 = 5;
                                            } else {
                                                i11 = 5;
                                                z16 = false;
                                                z17 = false;
                                            }
                                            if (z17 || c0487ltK5 != c0487lt3 || c0648qa2 == c0648qa4) {
                                                z19 = true;
                                            } else {
                                                z17 = false;
                                                z19 = false;
                                            }
                                            if (z16) {
                                                if (z14 && !z7 && !z9 && c0487ltK5 == c0487lt && c0487lt3 == c0487lt2) {
                                                    z20 = false;
                                                    i16 = 8;
                                                    z19 = false;
                                                    i15 = 8;
                                                } else {
                                                    z20 = z2;
                                                    i15 = i12;
                                                    i16 = i11;
                                                }
                                                c0487lt4 = c0487ltK4;
                                                gj.b(c0487ltK3, c0487ltK5, c0540na.e(), f, c0487lt3, c0487ltK4, c0540na2.e(), i15);
                                                i11 = i16;
                                            } else {
                                                c0487lt4 = c0487ltK4;
                                                z20 = z2;
                                            }
                                            z21 = z19;
                                            if (this.i0 != 8 && ((hashSet = c0540na2.a) == null || hashSet.size() <= 0)) {
                                                return;
                                            }
                                            c0487lt5 = c0487lt3;
                                            if (z17) {
                                                if (z20 && c0487ltK5 != c0487lt5 && !z14 && ((c0648qa2 instanceof C0606p4) || (c0648qa3 instanceof C0606p4))) {
                                                    i11 = 6;
                                                }
                                                gj.f(c0487ltK3, c0487ltK5, c0540na.e(), i11);
                                                c0487ltK4 = c0487lt4;
                                                gj.g(c0487ltK4, c0487lt5, -c0540na2.e(), i11);
                                            } else {
                                                c0487ltK4 = c0487lt4;
                                            }
                                            if (z20 || !z10 || (c0648qa2 instanceof C0606p4) || (c0648qa3 instanceof C0606p4)) {
                                                c0648qa = c0648qa4;
                                            } else {
                                                c0648qa = c0648qa4;
                                                if (c0648qa3 != c0648qa) {
                                                    i11 = 6;
                                                    iMax = 6;
                                                    z21 = true;
                                                }
                                                if (z21) {
                                                    if (z18 && (!z9 || z3)) {
                                                        if (c0648qa2 != c0648qa && c0648qa3 != c0648qa) {
                                                            i29 = iMax;
                                                        }
                                                        if ((c0648qa2 instanceof Bg) || (c0648qa3 instanceof Bg)) {
                                                            i29 = 5;
                                                        }
                                                        if ((c0648qa2 instanceof C0606p4) || (c0648qa3 instanceof C0606p4)) {
                                                            i29 = 5;
                                                        }
                                                        if (z9) {
                                                            i14 = 5;
                                                        } else {
                                                            i14 = i29;
                                                        }
                                                        iMax = Math.max(i14, iMax);
                                                    }
                                                    iMin2 = iMax;
                                                    if (z20) {
                                                        iMin2 = Math.min(i11, iMin2);
                                                        if (z6 && !z9 && (c0648qa2 == c0648qa || c0648qa3 == c0648qa)) {
                                                            iMin2 = 4;
                                                        }
                                                    }
                                                    gj.e(c0487ltK3, c0487ltK5, c0540na.e(), iMin2);
                                                    gj.e(c0487ltK4, c0487lt5, -c0540na2.e(), iMin2);
                                                }
                                                if (z20) {
                                                    if (c0487lt == c0487ltK5) {
                                                        iE = c0540na.e();
                                                    } else {
                                                        iE = 0;
                                                    }
                                                    if (c0487ltK5 != c0487lt) {
                                                        gj.f(c0487ltK3, c0487lt, iE, 5);
                                                    }
                                                }
                                                if (!z20 && z14 && i4 == 0 && i10 == 0) {
                                                    if (z14 && i24 == 3) {
                                                        gj.f(c0487ltK4, c0487ltK3, 0, 8);
                                                    } else {
                                                        gj.f(c0487ltK4, c0487ltK3, 0, 5);
                                                    }
                                                }
                                            }
                                            iMax = i13;
                                            if (z21) {
                                                if (z18) {
                                                    if (c0648qa2 != c0648qa) {
                                                        i29 = iMax;
                                                    }
                                                    if (c0648qa2 instanceof Bg) {
                                                        i29 = 5;
                                                    } else {
                                                        i29 = 5;
                                                    }
                                                    if (c0648qa2 instanceof C0606p4) {
                                                        i29 = 5;
                                                    } else {
                                                        i29 = 5;
                                                    }
                                                    if (z9) {
                                                        i14 = 5;
                                                    } else {
                                                        i14 = i29;
                                                    }
                                                    iMax = Math.max(i14, iMax);
                                                }
                                                iMin2 = iMax;
                                                if (z20) {
                                                    iMin2 = Math.min(i11, iMin2);
                                                    if (z6) {
                                                        iMin2 = 4;
                                                    }
                                                }
                                                gj.e(c0487ltK3, c0487ltK5, c0540na.e(), iMin2);
                                                gj.e(c0487ltK4, c0487lt5, -c0540na2.e(), iMin2);
                                            }
                                            if (z20) {
                                                if (c0487lt == c0487ltK5) {
                                                    iE = c0540na.e();
                                                } else {
                                                    iE = 0;
                                                }
                                                if (c0487ltK5 != c0487lt) {
                                                    gj.f(c0487ltK3, c0487lt, iE, 5);
                                                }
                                            }
                                            if (!z20) {
                                            }
                                        }
                                        c0487lt2 = c0487lt2;
                                        if (z17) {
                                            z19 = true;
                                        } else {
                                            z19 = true;
                                        }
                                        if (z16) {
                                            if (z14) {
                                                z20 = z2;
                                                i15 = i12;
                                                i16 = i11;
                                            } else {
                                                z20 = z2;
                                                i15 = i12;
                                                i16 = i11;
                                            }
                                            c0487lt4 = c0487ltK4;
                                            gj.b(c0487ltK3, c0487ltK5, c0540na.e(), f, c0487lt3, c0487ltK4, c0540na2.e(), i15);
                                            i11 = i16;
                                        } else {
                                            c0487lt4 = c0487ltK4;
                                            z20 = z2;
                                        }
                                        z21 = z19;
                                        if (this.i0 != 8) {
                                        }
                                        c0487lt5 = c0487lt3;
                                        if (z17) {
                                            if (z20) {
                                                i11 = 6;
                                            }
                                            gj.f(c0487ltK3, c0487ltK5, c0540na.e(), i11);
                                            c0487ltK4 = c0487lt4;
                                            gj.g(c0487ltK4, c0487lt5, -c0540na2.e(), i11);
                                        } else {
                                            c0487ltK4 = c0487lt4;
                                        }
                                        if (z20) {
                                            c0648qa = c0648qa4;
                                            iMax = i13;
                                        } else {
                                            c0648qa = c0648qa4;
                                            iMax = i13;
                                        }
                                        if (z21) {
                                            if (z18) {
                                                if (c0648qa2 != c0648qa) {
                                                    i29 = iMax;
                                                }
                                                if (c0648qa2 instanceof Bg) {
                                                    i29 = 5;
                                                } else {
                                                    i29 = 5;
                                                }
                                                if (c0648qa2 instanceof C0606p4) {
                                                    i29 = 5;
                                                } else {
                                                    i29 = 5;
                                                }
                                                if (z9) {
                                                    i14 = 5;
                                                } else {
                                                    i14 = i29;
                                                }
                                                iMax = Math.max(i14, iMax);
                                            }
                                            iMin2 = iMax;
                                            if (z20) {
                                                iMin2 = Math.min(i11, iMin2);
                                                if (z6) {
                                                    iMin2 = 4;
                                                }
                                            }
                                            gj.e(c0487ltK3, c0487ltK5, c0540na.e(), iMin2);
                                            gj.e(c0487ltK4, c0487lt5, -c0540na2.e(), iMin2);
                                        }
                                        if (z20) {
                                            if (c0487lt == c0487ltK5) {
                                                iE = c0540na.e();
                                            } else {
                                                iE = 0;
                                            }
                                            if (c0487ltK5 != c0487lt) {
                                                gj.f(c0487ltK3, c0487lt, iE, 5);
                                            }
                                        }
                                        if (!z20) {
                                        }
                                    } else {
                                        if (c0487ltK5.g && c0487lt3.g) {
                                            gj.b(c0487ltK3, c0487ltK5, c0540na.e(), f, c0487lt3, c0487ltK4, c0540na2.e(), 8);
                                            if (z2 && z15) {
                                                int iE2 = c0540na2.f != null ? c0540na2.e() : 0;
                                                if (c0487lt3 != c0487lt2) {
                                                    gj.f(c0487lt2, c0487ltK4, iE2, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        i11 = 5;
                                        z16 = true;
                                        z17 = true;
                                    }
                                    z18 = false;
                                    i12 = 6;
                                    i13 = 4;
                                    if (z17) {
                                        z19 = true;
                                    } else {
                                        z19 = true;
                                    }
                                    if (z16) {
                                        if (z14) {
                                            z20 = z2;
                                            i15 = i12;
                                            i16 = i11;
                                        } else {
                                            z20 = z2;
                                            i15 = i12;
                                            i16 = i11;
                                        }
                                        c0487lt4 = c0487ltK4;
                                        gj.b(c0487ltK3, c0487ltK5, c0540na.e(), f, c0487lt3, c0487ltK4, c0540na2.e(), i15);
                                        i11 = i16;
                                    } else {
                                        c0487lt4 = c0487ltK4;
                                        z20 = z2;
                                    }
                                    z21 = z19;
                                    if (this.i0 != 8) {
                                    }
                                    c0487lt5 = c0487lt3;
                                    if (z17) {
                                        if (z20) {
                                            i11 = 6;
                                        }
                                        gj.f(c0487ltK3, c0487ltK5, c0540na.e(), i11);
                                        c0487ltK4 = c0487lt4;
                                        gj.g(c0487ltK4, c0487lt5, -c0540na2.e(), i11);
                                    } else {
                                        c0487ltK4 = c0487lt4;
                                    }
                                    if (z20) {
                                        c0648qa = c0648qa4;
                                        iMax = i13;
                                    } else {
                                        c0648qa = c0648qa4;
                                        iMax = i13;
                                    }
                                    if (z21) {
                                        if (z18) {
                                            if (c0648qa2 != c0648qa) {
                                                i29 = iMax;
                                            }
                                            if (c0648qa2 instanceof Bg) {
                                                i29 = 5;
                                            } else {
                                                i29 = 5;
                                            }
                                            if (c0648qa2 instanceof C0606p4) {
                                                i29 = 5;
                                            } else {
                                                i29 = 5;
                                            }
                                            if (z9) {
                                                i14 = 5;
                                            } else {
                                                i14 = i29;
                                            }
                                            iMax = Math.max(i14, iMax);
                                        }
                                        iMin2 = iMax;
                                        if (z20) {
                                            iMin2 = Math.min(i11, iMin2);
                                            if (z6) {
                                                iMin2 = 4;
                                            }
                                        }
                                        gj.e(c0487ltK3, c0487ltK5, c0540na.e(), iMin2);
                                        gj.e(c0487ltK4, c0487lt5, -c0540na2.e(), iMin2);
                                    }
                                    if (z20) {
                                        if (c0487lt == c0487ltK5) {
                                            iE = c0540na.e();
                                        } else {
                                            iE = 0;
                                        }
                                        if (c0487ltK5 != c0487lt) {
                                            gj.f(c0487ltK3, c0487lt, iE, 5);
                                        }
                                    }
                                    if (!z20) {
                                    }
                                }
                                i19 = 5;
                            }
                            c0487lt3 = c0487ltK6;
                            c0487lt5 = c0487lt3;
                        } else {
                            c0540na2 = c0540na2;
                            c0487ltK4 = c0487ltK4;
                            z15 = z15;
                            i19 = (z2 && (c0540na.f.d instanceof C0606p4)) ? 8 : 5;
                            c0487lt5 = c0487ltK6;
                            z20 = z2;
                        }
                        if (z20 || !z15) {
                            return;
                        }
                        int iE3 = c0540na2.f != null ? c0540na2.e() : 0;
                        if (c0487lt5 != c0487lt2) {
                            gj.f(c0487lt2, c0487ltK4, iE3, i19);
                            return;
                        }
                        return;
                    }
                    c0487lt5 = c0487ltK6;
                    z20 = z2;
                    i19 = 5;
                    if (z20) {
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 2;
                c = 1;
            }
            if (i23 >= c2 && z2 && z15) {
                gj.f(c0487ltK3, c0487lt, 0, 8);
                C0540na c0540na4 = this.O;
                boolean z25 = z || c0540na4.f == null;
                if (!z && (c0540na3 = c0540na4.f) != null) {
                    C0648qa c0648qa5 = c0540na3.d;
                    if (c0648qa5.Y != 0.0f) {
                        int[] iArr = c0648qa5.r0;
                        if (iArr[0] == 3 && iArr[c] == 3) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                    } else {
                        z25 = false;
                    }
                }
                if (z25) {
                    gj.f(c0487lt2, c0487ltK4, 0, 8);
                    return;
                }
                return;
            }
            return;
        }
        if (z5) {
            gj.e(c0487ltK4, c0487ltK3, 0, 3);
            if (i4 > 0) {
                gj.f(c0487ltK4, c0487ltK3, i4, 8);
            }
            if (i5 < Integer.MAX_VALUE) {
                gj.g(c0487ltK4, c0487ltK3, i5, 8);
            }
        } else {
            gj.e(c0487ltK4, c0487ltK3, iMin, 8);
        }
        z15 = z4;
        i10 = i20;
        z14 = z13;
        if (z11) {
            c = 1;
            c2 = 2;
        } else {
            if (z8) {
                if (zH) {
                    if (zH) {
                    }
                    if (zH) {
                        c0487lt3 = c0487ltK6;
                        if (!zH) {
                        }
                        c0487lt3 = c0487ltK6;
                        c0487lt5 = c0487lt3;
                        z20 = z2;
                    } else {
                        c0487lt3 = c0487ltK6;
                        if (!zH) {
                        }
                        c0487lt3 = c0487ltK6;
                        c0487lt5 = c0487lt3;
                        z20 = z2;
                    }
                    i19 = 5;
                } else {
                    if (zH) {
                    }
                    if (zH) {
                        c0487lt3 = c0487ltK6;
                        if (!zH) {
                        }
                        c0487lt3 = c0487ltK6;
                        c0487lt5 = c0487lt3;
                        z20 = z2;
                    } else {
                        c0487lt3 = c0487ltK6;
                        if (!zH) {
                        }
                        c0487lt3 = c0487ltK6;
                        c0487lt5 = c0487lt3;
                        z20 = z2;
                    }
                    i19 = 5;
                }
                if (z20) {
                    return;
                } else {
                    return;
                }
            }
            c2 = 2;
            c = 1;
        }
        if (i23 >= c2) {
        }
    }

    public final void e(int i, C0648qa c0648qa, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    e(2, c0648qa, i2, 0);
                    e(4, c0648qa, i2, 0);
                    i(7).a(c0648qa.i(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        e(3, c0648qa, i2, 0);
                        e(5, c0648qa, i2, 0);
                        i(7).a(c0648qa.i(i2), 0);
                        return;
                    }
                    return;
                }
            }
            C0540na c0540naI = i(2);
            C0540na c0540naI2 = i(4);
            C0540na c0540naI3 = i(3);
            C0540na c0540naI4 = i(5);
            boolean z2 = true;
            if ((c0540naI == null || !c0540naI.h()) && (c0540naI2 == null || !c0540naI2.h())) {
                e(2, c0648qa, 2, 0);
                e(4, c0648qa, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((c0540naI3 == null || !c0540naI3.h()) && (c0540naI4 == null || !c0540naI4.h())) {
                e(3, c0648qa, 3, 0);
                e(5, c0648qa, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                i(7).a(c0648qa.i(7), 0);
                return;
            } else if (z) {
                i(8).a(c0648qa.i(8), 0);
                return;
            } else {
                if (z2) {
                    i(9).a(c0648qa.i(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            C0540na c0540naI5 = i(2);
            C0540na c0540naI6 = c0648qa.i(i2);
            C0540na c0540naI7 = i(4);
            c0540naI5.a(c0540naI6, 0);
            c0540naI7.a(c0540naI6, 0);
            i(8).a(c0540naI6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            C0540na c0540naI8 = c0648qa.i(i2);
            i(3).a(c0540naI8, 0);
            i(5).a(c0540naI8, 0);
            i(9).a(c0540naI8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            i(2).a(c0648qa.i(2), 0);
            i(4).a(c0648qa.i(4), 0);
            i(8).a(c0648qa.i(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            i(3).a(c0648qa.i(3), 0);
            i(5).a(c0648qa.i(5), 0);
            i(9).a(c0648qa.i(i2), 0);
            return;
        }
        C0540na c0540naI9 = i(i);
        C0540na c0540naI10 = c0648qa.i(i2);
        if (c0540naI9.i(c0540naI10)) {
            if (i == 6) {
                C0540na c0540naI11 = i(3);
                C0540na c0540naI12 = i(5);
                if (c0540naI11 != null) {
                    c0540naI11.j();
                }
                if (c0540naI12 != null) {
                    c0540naI12.j();
                }
            } else if (i == 3 || i == 5) {
                C0540na c0540naI13 = i(6);
                if (c0540naI13 != null) {
                    c0540naI13.j();
                }
                C0540na c0540naI14 = i(7);
                if (c0540naI14.f != c0540naI10) {
                    c0540naI14.j();
                }
                C0540na c0540naF = i(i).f();
                C0540na c0540naI15 = i(9);
                if (c0540naI15.h()) {
                    c0540naF.j();
                    c0540naI15.j();
                }
            } else if (i == 2 || i == 4) {
                C0540na c0540naI16 = i(7);
                if (c0540naI16.f != c0540naI10) {
                    c0540naI16.j();
                }
                C0540na c0540naF2 = i(i).f();
                C0540na c0540naI17 = i(8);
                if (c0540naI17.h()) {
                    c0540naF2.j();
                    c0540naI17.j();
                }
            }
            c0540naI9.a(c0540naI10, i3);
        }
    }

    public final void f(C0540na c0540na, C0540na c0540na2, int i) {
        if (c0540na.d == this) {
            e(c0540na.e, c0540na2.d, c0540na2.e, i);
        }
    }

    public final void g(Gj gj) {
        gj.k(this.K);
        gj.k(this.L);
        gj.k(this.M);
        gj.k(this.N);
        if (this.c0 > 0) {
            gj.k(this.O);
        }
    }

    public final void h() {
        if (this.d == null) {
            this.d = new Vg(this);
        }
        if (this.e == null) {
            this.e = new C0958yx(this);
        }
    }

    public C0540na i(int i) {
        switch (P5.s(i)) {
            case 0:
                return null;
            case 1:
                return this.K;
            case 2:
                return this.L;
            case 3:
                return this.M;
            case 4:
                return this.N;
            case 5:
                return this.O;
            case 6:
                return this.R;
            case 7:
                return this.P;
            case 8:
                return this.Q;
            default:
                throw new AssertionError(P5.r(i));
        }
    }

    public final int j(int i) {
        int[] iArr = this.r0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int k() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final C0648qa l(int i) {
        C0540na c0540na;
        C0540na c0540na2;
        if (i != 0) {
            if (i == 1 && (c0540na2 = (c0540na = this.N).f) != null && c0540na2.f == c0540na) {
                return c0540na2.d;
            }
            return null;
        }
        C0540na c0540na3 = this.M;
        C0540na c0540na4 = c0540na3.f;
        if (c0540na4 == null || c0540na4.f != c0540na3) {
            return null;
        }
        return c0540na4.d;
    }

    public final C0648qa m(int i) {
        C0540na c0540na;
        C0540na c0540na2;
        if (i != 0) {
            if (i == 1 && (c0540na2 = (c0540na = this.L).f) != null && c0540na2.f == c0540na) {
                return c0540na2.d;
            }
            return null;
        }
        C0540na c0540na3 = this.K;
        C0540na c0540na4 = c0540na3.f;
        if (c0540na4 == null || c0540na4.f != c0540na3) {
            return null;
        }
        return c0540na4.d;
    }

    public void n(StringBuilder sb) {
        sb.append("  " + this.k + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.X);
        sb.append("\n");
        sb.append("    actualLeft:" + this.a0);
        sb.append("\n");
        sb.append("    actualTop:" + this.b0);
        sb.append("\n");
        p(sb, "left", this.K);
        p(sb, "top", this.L);
        p(sb, "right", this.M);
        p(sb, "bottom", this.N);
        p(sb, "baseline", this.O);
        p(sb, "centerX", this.P);
        p(sb, "centerY", this.Q);
        int i = this.W;
        int i2 = this.d0;
        int[] iArr = this.D;
        int i3 = iArr[0];
        int i4 = this.v;
        int i5 = this.s;
        float f = this.x;
        float[] fArr = this.m0;
        float f2 = fArr[0];
        o(sb, "    width", i, i2, i3, i4, i5, f);
        int i6 = this.X;
        int i7 = this.e0;
        int i8 = iArr[1];
        int i9 = this.y;
        int i10 = this.t;
        float f3 = this.A;
        float f4 = fArr[1];
        o(sb, "    height", i6, i7, i8, i9, i10, f3);
        float f5 = this.Y;
        int i11 = this.Z;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i11);
            sb.append("");
            sb.append("],\n");
        }
        H(sb, "    horizontalBias", this.f0, 0.5f);
        H(sb, "    verticalBias", this.g0, 0.5f);
        G(this.k0, 0, "    horizontalChainStyle", sb);
        G(this.l0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int q() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.W;
    }

    public final int r() {
        C0648qa c0648qa = this.V;
        return (c0648qa == null || !(c0648qa instanceof C0683ra)) ? this.a0 : ((C0683ra) c0648qa).z0 + this.a0;
    }

    public final int s() {
        C0648qa c0648qa = this.V;
        return (c0648qa == null || !(c0648qa instanceof C0683ra)) ? this.b0 : ((C0683ra) c0648qa).A0 + this.b0;
    }

    public final boolean t(int i) {
        if (i == 0) {
            return (this.K.f != null ? 1 : 0) + (this.M.f != null ? 1 : 0) < 2;
        }
        return ((this.L.f != null ? 1 : 0) + (this.N.f != null ? 1 : 0)) + (this.O.f != null ? 1 : 0) < 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(this.j0 != null ? Yt.d(new StringBuilder("id: "), this.j0, " ") : "");
        sb.append("(");
        sb.append(this.a0);
        sb.append(", ");
        sb.append(this.b0);
        sb.append(") - (");
        sb.append(this.W);
        sb.append(" x ");
        return P5.m(sb, this.X, ")");
    }

    public final boolean u(int i, int i2) {
        C0540na c0540na;
        C0540na c0540na2;
        C0540na c0540na3;
        C0540na c0540na4;
        if (i == 0) {
            C0540na c0540na5 = this.K;
            C0540na c0540na6 = c0540na5.f;
            if (c0540na6 != null && c0540na6.c && (c0540na4 = (c0540na3 = this.M).f) != null && c0540na4.c) {
                return (c0540na4.d() - c0540na3.e()) - (c0540na5.e() + c0540na5.f.d()) >= i2;
            }
        } else {
            C0540na c0540na7 = this.L;
            C0540na c0540na8 = c0540na7.f;
            if (c0540na8 != null && c0540na8.c && (c0540na2 = (c0540na = this.N).f) != null && c0540na2.c) {
                return (c0540na2.d() - c0540na.e()) - (c0540na7.e() + c0540na7.f.d()) >= i2;
            }
        }
        return false;
    }

    public final void v(int i, int i2, int i3, int i4, C0648qa c0648qa) {
        i(i).b(c0648qa.i(i2), i3, i4, true);
    }

    public final boolean w(int i) {
        C0540na c0540na;
        C0540na c0540na2;
        int i2 = i * 2;
        C0540na[] c0540naArr = this.S;
        C0540na c0540na3 = c0540naArr[i2];
        C0540na c0540na4 = c0540na3.f;
        return (c0540na4 == null || c0540na4.f == c0540na3 || (c0540na2 = (c0540na = c0540naArr[i2 + 1]).f) == null || c0540na2.f != c0540na) ? false : true;
    }

    public final boolean x() {
        C0540na c0540na = this.K;
        C0540na c0540na2 = c0540na.f;
        if (c0540na2 != null && c0540na2.f == c0540na) {
            return true;
        }
        C0540na c0540na3 = this.M;
        C0540na c0540na4 = c0540na3.f;
        return c0540na4 != null && c0540na4.f == c0540na3;
    }

    public final boolean y() {
        C0540na c0540na = this.L;
        C0540na c0540na2 = c0540na.f;
        if (c0540na2 != null && c0540na2.f == c0540na) {
            return true;
        }
        C0540na c0540na3 = this.N;
        C0540na c0540na4 = c0540na3.f;
        return c0540na4 != null && c0540na4.f == c0540na3;
    }

    public final boolean z() {
        return this.g && this.i0 != 8;
    }
}
