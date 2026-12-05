package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import com.android.dx.cf.code.ByteOps;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import defpackage.C0306gq;
import defpackage.C0412jq;
import defpackage.C0576oa;
import defpackage.C0731sm;
import defpackage.Ds;
import defpackage.P5;
import defpackage.Tc;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class b {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap<String, C0576oa> a = new HashMap<>();
    public final boolean b = true;
    public final HashMap<Integer, a> c = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {
        public int a;
        public final d b = new d();
        public final c c = new c();
        public final C0021b d = new C0021b();
        public final e e = new e();
        public HashMap<String, C0576oa> f = new HashMap<>();

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintSet.java */
        public static class C0020a {
            public int[] a = new int[10];
            public int[] b = new int[10];
            public int c = 0;
            public int[] d = new int[10];
            public float[] e = new float[10];
            public int f = 0;
            public int[] g = new int[5];
            public String[] h = new String[5];
            public int i = 0;
            public int[] j = new int[4];
            public boolean[] k = new boolean[4];
            public int l = 0;

            public final void a(int i, float f) {
                int i2 = this.f;
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    this.d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.e;
                    this.e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.d;
                int i3 = this.f;
                iArr2[i3] = i;
                float[] fArr2 = this.e;
                this.f = i3 + 1;
                fArr2[i3] = f;
            }

            public final void b(int i, int i2) {
                int i3 = this.c;
                int[] iArr = this.a;
                if (i3 >= iArr.length) {
                    this.a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.b;
                    this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.a;
                int i4 = this.c;
                iArr3[i4] = i;
                int[] iArr4 = this.b;
                this.c = i4 + 1;
                iArr4[i4] = i2;
            }

            public final void c(int i, String str) {
                int i2 = this.i;
                int[] iArr = this.g;
                if (i2 >= iArr.length) {
                    this.g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.h;
                    this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.g;
                int i3 = this.i;
                iArr2[i3] = i;
                String[] strArr2 = this.h;
                this.i = i3 + 1;
                strArr2[i3] = str;
            }

            public final void d(int i, boolean z) {
                int i2 = this.l;
                int[] iArr = this.j;
                if (i2 >= iArr.length) {
                    this.j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.k;
                    this.k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.j;
                int i3 = this.l;
                iArr2[i3] = i;
                boolean[] zArr2 = this.k;
                this.l = i3 + 1;
                zArr2[i3] = z;
            }
        }

        public final void a(ConstraintLayout.a aVar) {
            C0021b c0021b = this.d;
            aVar.e = c0021b.h;
            aVar.f = c0021b.i;
            aVar.g = c0021b.j;
            aVar.h = c0021b.k;
            aVar.i = c0021b.l;
            aVar.j = c0021b.m;
            aVar.k = c0021b.n;
            aVar.l = c0021b.o;
            aVar.m = c0021b.p;
            aVar.n = c0021b.q;
            aVar.o = c0021b.r;
            aVar.s = c0021b.s;
            aVar.t = c0021b.t;
            aVar.u = c0021b.u;
            aVar.v = c0021b.v;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = c0021b.F;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = c0021b.G;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = c0021b.H;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = c0021b.I;
            aVar.A = c0021b.R;
            aVar.B = c0021b.Q;
            aVar.x = c0021b.N;
            aVar.z = c0021b.P;
            aVar.E = c0021b.w;
            aVar.F = c0021b.x;
            aVar.p = c0021b.z;
            aVar.q = c0021b.A;
            aVar.r = c0021b.B;
            aVar.G = c0021b.y;
            aVar.T = c0021b.C;
            aVar.U = c0021b.D;
            aVar.I = c0021b.T;
            aVar.H = c0021b.U;
            aVar.K = c0021b.W;
            aVar.J = c0021b.V;
            aVar.W = c0021b.l0;
            aVar.X = c0021b.m0;
            aVar.L = c0021b.X;
            aVar.M = c0021b.Y;
            aVar.P = c0021b.Z;
            aVar.Q = c0021b.a0;
            aVar.N = c0021b.b0;
            aVar.O = c0021b.c0;
            aVar.R = c0021b.d0;
            aVar.S = c0021b.e0;
            aVar.V = c0021b.E;
            aVar.c = c0021b.f;
            aVar.a = c0021b.d;
            aVar.b = c0021b.e;
            ((ViewGroup.MarginLayoutParams) aVar).width = c0021b.b;
            ((ViewGroup.MarginLayoutParams) aVar).height = c0021b.c;
            String str = c0021b.k0;
            if (str != null) {
                aVar.Y = str;
            }
            aVar.Z = c0021b.o0;
            if (Build.VERSION.SDK_INT >= 17) {
                aVar.setMarginStart(c0021b.K);
                aVar.setMarginEnd(c0021b.J);
            }
            aVar.a();
        }

        public final void b(int i, ConstraintLayout.a aVar) {
            this.a = i;
            int i2 = aVar.e;
            C0021b c0021b = this.d;
            c0021b.h = i2;
            c0021b.i = aVar.f;
            c0021b.j = aVar.g;
            c0021b.k = aVar.h;
            c0021b.l = aVar.i;
            c0021b.m = aVar.j;
            c0021b.n = aVar.k;
            c0021b.o = aVar.l;
            c0021b.p = aVar.m;
            c0021b.q = aVar.n;
            c0021b.r = aVar.o;
            c0021b.s = aVar.s;
            c0021b.t = aVar.t;
            c0021b.u = aVar.u;
            c0021b.v = aVar.v;
            c0021b.w = aVar.E;
            c0021b.x = aVar.F;
            c0021b.y = aVar.G;
            c0021b.z = aVar.p;
            c0021b.A = aVar.q;
            c0021b.B = aVar.r;
            c0021b.C = aVar.T;
            c0021b.D = aVar.U;
            c0021b.E = aVar.V;
            c0021b.f = aVar.c;
            c0021b.d = aVar.a;
            c0021b.e = aVar.b;
            c0021b.b = ((ViewGroup.MarginLayoutParams) aVar).width;
            c0021b.c = ((ViewGroup.MarginLayoutParams) aVar).height;
            c0021b.F = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            c0021b.G = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            c0021b.H = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            c0021b.I = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            c0021b.L = aVar.D;
            c0021b.T = aVar.I;
            c0021b.U = aVar.H;
            c0021b.W = aVar.K;
            c0021b.V = aVar.J;
            c0021b.l0 = aVar.W;
            c0021b.m0 = aVar.X;
            c0021b.X = aVar.L;
            c0021b.Y = aVar.M;
            c0021b.Z = aVar.P;
            c0021b.a0 = aVar.Q;
            c0021b.b0 = aVar.N;
            c0021b.c0 = aVar.O;
            c0021b.d0 = aVar.R;
            c0021b.e0 = aVar.S;
            c0021b.k0 = aVar.Y;
            c0021b.N = aVar.x;
            c0021b.P = aVar.z;
            c0021b.M = aVar.w;
            c0021b.O = aVar.y;
            c0021b.R = aVar.A;
            c0021b.Q = aVar.B;
            c0021b.S = aVar.C;
            c0021b.o0 = aVar.Z;
            if (Build.VERSION.SDK_INT >= 17) {
                c0021b.J = aVar.getMarginEnd();
                c0021b.K = aVar.getMarginStart();
            }
        }

        public final void c(int i, androidx.constraintlayout.widget.c.a aVar) {
            b(i, aVar);
            this.b.c = aVar.r0;
            float f = aVar.u0;
            e eVar = this.e;
            eVar.a = f;
            eVar.b = aVar.v0;
            eVar.c = aVar.w0;
            eVar.d = aVar.x0;
            eVar.e = aVar.y0;
            eVar.f = aVar.z0;
            eVar.g = aVar.A0;
            eVar.i = aVar.B0;
            eVar.j = aVar.C0;
            eVar.k = aVar.D0;
            eVar.m = aVar.t0;
            eVar.l = aVar.s0;
        }

        public final Object clone() {
            a aVar = new a();
            C0021b c0021b = aVar.d;
            c0021b.getClass();
            C0021b c0021b2 = this.d;
            c0021b.a = c0021b2.a;
            c0021b.b = c0021b2.b;
            c0021b.c = c0021b2.c;
            c0021b.d = c0021b2.d;
            c0021b.e = c0021b2.e;
            c0021b.f = c0021b2.f;
            c0021b.g = c0021b2.g;
            c0021b.h = c0021b2.h;
            c0021b.i = c0021b2.i;
            c0021b.j = c0021b2.j;
            c0021b.k = c0021b2.k;
            c0021b.l = c0021b2.l;
            c0021b.m = c0021b2.m;
            c0021b.n = c0021b2.n;
            c0021b.o = c0021b2.o;
            c0021b.p = c0021b2.p;
            c0021b.q = c0021b2.q;
            c0021b.r = c0021b2.r;
            c0021b.s = c0021b2.s;
            c0021b.t = c0021b2.t;
            c0021b.u = c0021b2.u;
            c0021b.v = c0021b2.v;
            c0021b.w = c0021b2.w;
            c0021b.x = c0021b2.x;
            c0021b.y = c0021b2.y;
            c0021b.z = c0021b2.z;
            c0021b.A = c0021b2.A;
            c0021b.B = c0021b2.B;
            c0021b.C = c0021b2.C;
            c0021b.D = c0021b2.D;
            c0021b.E = c0021b2.E;
            c0021b.F = c0021b2.F;
            c0021b.G = c0021b2.G;
            c0021b.H = c0021b2.H;
            c0021b.I = c0021b2.I;
            c0021b.J = c0021b2.J;
            c0021b.K = c0021b2.K;
            c0021b.L = c0021b2.L;
            c0021b.M = c0021b2.M;
            c0021b.N = c0021b2.N;
            c0021b.O = c0021b2.O;
            c0021b.P = c0021b2.P;
            c0021b.Q = c0021b2.Q;
            c0021b.R = c0021b2.R;
            c0021b.S = c0021b2.S;
            c0021b.T = c0021b2.T;
            c0021b.U = c0021b2.U;
            c0021b.V = c0021b2.V;
            c0021b.W = c0021b2.W;
            c0021b.X = c0021b2.X;
            c0021b.Y = c0021b2.Y;
            c0021b.Z = c0021b2.Z;
            c0021b.a0 = c0021b2.a0;
            c0021b.b0 = c0021b2.b0;
            c0021b.c0 = c0021b2.c0;
            c0021b.d0 = c0021b2.d0;
            c0021b.e0 = c0021b2.e0;
            c0021b.f0 = c0021b2.f0;
            c0021b.g0 = c0021b2.g0;
            c0021b.h0 = c0021b2.h0;
            c0021b.k0 = c0021b2.k0;
            int[] iArr = c0021b2.i0;
            if (iArr == null || c0021b2.j0 != null) {
                c0021b.i0 = null;
            } else {
                c0021b.i0 = Arrays.copyOf(iArr, iArr.length);
            }
            c0021b.j0 = c0021b2.j0;
            c0021b.l0 = c0021b2.l0;
            c0021b.m0 = c0021b2.m0;
            c0021b.n0 = c0021b2.n0;
            c0021b.o0 = c0021b2.o0;
            c cVar = aVar.c;
            cVar.getClass();
            c cVar2 = this.c;
            cVar2.getClass();
            cVar.a = cVar2.a;
            cVar.c = cVar2.c;
            cVar.e = cVar2.e;
            cVar.d = cVar2.d;
            d dVar = aVar.b;
            dVar.getClass();
            d dVar2 = this.b;
            dVar2.getClass();
            dVar.a = dVar2.a;
            dVar.c = dVar2.c;
            dVar.d = dVar2.d;
            dVar.b = dVar2.b;
            e eVar = aVar.e;
            eVar.getClass();
            e eVar2 = this.e;
            eVar2.getClass();
            eVar.a = eVar2.a;
            eVar.b = eVar2.b;
            eVar.c = eVar2.c;
            eVar.d = eVar2.d;
            eVar.e = eVar2.e;
            eVar.f = eVar2.f;
            eVar.g = eVar2.g;
            eVar.h = eVar2.h;
            eVar.i = eVar2.i;
            eVar.j = eVar2.j;
            eVar.k = eVar2.k;
            eVar.l = eVar2.l;
            eVar.m = eVar2.m;
            aVar.a = this.a;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0021b {
        public static final SparseIntArray p0;
        public int b;
        public int c;
        public int[] i0;
        public String j0;
        public String k0;
        public boolean a = false;
        public int d = -1;
        public int e = -1;
        public float f = -1.0f;
        public boolean g = true;
        public int h = -1;
        public int i = -1;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public int u = -1;
        public int v = -1;
        public float w = 0.5f;
        public float x = 0.5f;
        public String y = null;
        public int z = -1;
        public int A = 0;
        public float B = 0.0f;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = 0;
        public int G = 0;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = Graphics3D.COMMAND_END;
        public int N = Graphics3D.COMMAND_END;
        public int O = Graphics3D.COMMAND_END;
        public int P = Graphics3D.COMMAND_END;
        public int Q = Graphics3D.COMMAND_END;
        public int R = Graphics3D.COMMAND_END;
        public int S = Graphics3D.COMMAND_END;
        public float T = -1.0f;
        public float U = -1.0f;
        public int V = 0;
        public int W = 0;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;
        public int a0 = 0;
        public int b0 = 0;
        public int c0 = 0;
        public float d0 = 1.0f;
        public float e0 = 1.0f;
        public int f0 = -1;
        public int g0 = 0;
        public int h0 = -1;
        public boolean l0 = false;
        public boolean m0 = false;
        public boolean n0 = true;
        public int o0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            p0 = sparseIntArray;
            sparseIntArray.append(43, 24);
            sparseIntArray.append(44, 25);
            sparseIntArray.append(46, 28);
            sparseIntArray.append(47, 29);
            sparseIntArray.append(52, 35);
            sparseIntArray.append(51, 34);
            sparseIntArray.append(24, 4);
            sparseIntArray.append(23, 3);
            sparseIntArray.append(19, 1);
            sparseIntArray.append(61, 6);
            sparseIntArray.append(62, 7);
            sparseIntArray.append(31, 17);
            sparseIntArray.append(32, 18);
            sparseIntArray.append(33, 19);
            sparseIntArray.append(15, 90);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(48, 31);
            sparseIntArray.append(49, 32);
            sparseIntArray.append(30, 10);
            sparseIntArray.append(29, 9);
            sparseIntArray.append(66, 13);
            sparseIntArray.append(69, 16);
            sparseIntArray.append(67, 14);
            sparseIntArray.append(64, 11);
            sparseIntArray.append(68, 15);
            sparseIntArray.append(65, 12);
            sparseIntArray.append(55, 38);
            sparseIntArray.append(41, 37);
            sparseIntArray.append(40, 39);
            sparseIntArray.append(54, 40);
            sparseIntArray.append(39, 20);
            sparseIntArray.append(53, 36);
            sparseIntArray.append(28, 5);
            sparseIntArray.append(42, 91);
            sparseIntArray.append(50, 91);
            sparseIntArray.append(45, 91);
            sparseIntArray.append(22, 91);
            sparseIntArray.append(18, 91);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(56, 41);
            sparseIntArray.append(34, 42);
            sparseIntArray.append(17, 41);
            sparseIntArray.append(16, 42);
            sparseIntArray.append(71, 76);
            sparseIntArray.append(25, 61);
            sparseIntArray.append(27, 62);
            sparseIntArray.append(26, 63);
            sparseIntArray.append(60, 69);
            sparseIntArray.append(38, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412jq.f);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                SparseIntArray sparseIntArray = p0;
                int i2 = sparseIntArray.get(index);
                switch (i2) {
                    case 1:
                        this.p = b.f(typedArrayObtainStyledAttributes, index, this.p);
                        break;
                    case 2:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 3:
                        this.o = b.f(typedArrayObtainStyledAttributes, index, this.o);
                        break;
                    case 4:
                        this.n = b.f(typedArrayObtainStyledAttributes, index, this.n);
                        break;
                    case 5:
                        this.y = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.C);
                        break;
                    case 7:
                        this.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                        break;
                    case 8:
                        if (Build.VERSION.SDK_INT >= 17) {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        }
                        break;
                    case 9:
                        this.v = b.f(typedArrayObtainStyledAttributes, index, this.v);
                        break;
                    case 10:
                        this.u = b.f(typedArrayObtainStyledAttributes, index, this.u);
                        break;
                    case 11:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 12:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 13:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 14:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 15:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 16:
                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        break;
                    case 17:
                        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                        break;
                    case 18:
                        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                        break;
                    case 19:
                        this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                        break;
                    case 20:
                        this.w = typedArrayObtainStyledAttributes.getFloat(index, this.w);
                        break;
                    case 21:
                        this.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.c);
                        break;
                    case 22:
                        this.b = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.b);
                        break;
                    case 23:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                        break;
                    case 24:
                        this.h = b.f(typedArrayObtainStyledAttributes, index, this.h);
                        break;
                    case 25:
                        this.i = b.f(typedArrayObtainStyledAttributes, index, this.i);
                        break;
                    case 26:
                        this.E = typedArrayObtainStyledAttributes.getInt(index, this.E);
                        break;
                    case 27:
                        this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                        break;
                    case 28:
                        this.j = b.f(typedArrayObtainStyledAttributes, index, this.j);
                        break;
                    case 29:
                        this.k = b.f(typedArrayObtainStyledAttributes, index, this.k);
                        break;
                    case 30:
                        if (Build.VERSION.SDK_INT >= 17) {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        }
                        break;
                    case 31:
                        this.s = b.f(typedArrayObtainStyledAttributes, index, this.s);
                        break;
                    case 32:
                        this.t = b.f(typedArrayObtainStyledAttributes, index, this.t);
                        break;
                    case 33:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 34:
                        this.m = b.f(typedArrayObtainStyledAttributes, index, this.m);
                        break;
                    case 35:
                        this.l = b.f(typedArrayObtainStyledAttributes, index, this.l);
                        break;
                    case 36:
                        this.x = typedArrayObtainStyledAttributes.getFloat(index, this.x);
                        break;
                    case 37:
                        this.U = typedArrayObtainStyledAttributes.getFloat(index, this.U);
                        break;
                    case 38:
                        this.T = typedArrayObtainStyledAttributes.getFloat(index, this.T);
                        break;
                    case 39:
                        this.V = typedArrayObtainStyledAttributes.getInt(index, this.V);
                        break;
                    case 40:
                        this.W = typedArrayObtainStyledAttributes.getInt(index, this.W);
                        break;
                    case 41:
                        b.g(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        b.g(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i2) {
                            case 61:
                                this.z = b.f(typedArrayObtainStyledAttributes, index, this.z);
                                break;
                            case 62:
                                this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                                break;
                            case 63:
                                this.B = typedArrayObtainStyledAttributes.getFloat(index, this.B);
                                break;
                            default:
                                switch (i2) {
                                    case 69:
                                        this.d0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f0 = typedArrayObtainStyledAttributes.getInt(index, this.f0);
                                        break;
                                    case 73:
                                        this.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.g0);
                                        break;
                                    case 74:
                                        this.j0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.n0);
                                        break;
                                    case 76:
                                        this.o0 = typedArrayObtainStyledAttributes.getInt(index, this.o0);
                                        break;
                                    case 77:
                                        this.q = b.f(typedArrayObtainStyledAttributes, index, this.q);
                                        break;
                                    case 78:
                                        this.r = b.f(typedArrayObtainStyledAttributes, index, this.r);
                                        break;
                                    case 79:
                                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                                        break;
                                    case 80:
                                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                                        break;
                                    case 81:
                                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                                        break;
                                    case 82:
                                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                                        break;
                                    case 83:
                                        this.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.a0);
                                        break;
                                    case 84:
                                        this.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Z);
                                        break;
                                    case 85:
                                        this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                        break;
                                    case 86:
                                        this.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                        break;
                                    case 87:
                                        this.l0 = typedArrayObtainStyledAttributes.getBoolean(index, this.l0);
                                        break;
                                    case 88:
                                        this.m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.m0);
                                        break;
                                    case 89:
                                        this.k0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.g = typedArrayObtainStyledAttributes.getBoolean(index, this.g);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class c {
        public static final SparseIntArray j;
        public int a = -1;
        public int b = 0;
        public int c = -1;
        public float d = Float.NaN;
        public float e = Float.NaN;
        public float f = Float.NaN;
        public int g = -1;
        public String h = null;
        public int i = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            j = sparseIntArray;
            sparseIntArray.append(3, 1);
            sparseIntArray.append(5, 2);
            sparseIntArray.append(9, 3);
            sparseIntArray.append(2, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(4, 7);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(7, 9);
            sparseIntArray.append(6, 10);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412jq.g);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (j.get(index)) {
                    case 1:
                        this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                        break;
                    case 2:
                        this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            String str = Tc.d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.a = b.f(typedArrayObtainStyledAttributes, index, this.a);
                        break;
                    case 6:
                        this.b = typedArrayObtainStyledAttributes.getInteger(index, this.b);
                        break;
                    case 7:
                        this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                        break;
                    case 8:
                        this.g = typedArrayObtainStyledAttributes.getInteger(index, this.g);
                        break;
                    case 9:
                        this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                        break;
                    case 10:
                        int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i2 == 1) {
                            this.i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        } else if (i2 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.h = string;
                            if (string.indexOf("/") > 0) {
                                this.i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index, this.i);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class d {
        public int a = 0;
        public int b = 0;
        public float c = 1.0f;
        public float d = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412jq.i);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                } else if (index == 0) {
                    int i2 = typedArrayObtainStyledAttributes.getInt(index, this.a);
                    this.a = i2;
                    this.a = b.d[i2];
                } else if (index == 4) {
                    this.b = typedArrayObtainStyledAttributes.getInt(index, this.b);
                } else if (index == 3) {
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class e {
        public static final SparseIntArray n;
        public float a = 0.0f;
        public float b = 0.0f;
        public float c = 0.0f;
        public float d = 1.0f;
        public float e = 1.0f;
        public float f = Float.NaN;
        public float g = Float.NaN;
        public int h = -1;
        public float i = 0.0f;
        public float j = 0.0f;
        public float k = 0.0f;
        public boolean l = false;
        public float m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            n = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
            sparseIntArray.append(11, 12);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412jq.k);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (n.get(index)) {
                    case 1:
                        this.a = typedArrayObtainStyledAttributes.getFloat(index, this.a);
                        break;
                    case 2:
                        this.b = typedArrayObtainStyledAttributes.getFloat(index, this.b);
                        break;
                    case 3:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 4:
                        this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                        break;
                    case 5:
                        this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                        break;
                    case 6:
                        this.f = typedArrayObtainStyledAttributes.getDimension(index, this.f);
                        break;
                    case 7:
                        this.g = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 8:
                        this.i = typedArrayObtainStyledAttributes.getDimension(index, this.i);
                        break;
                    case 9:
                        this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                        break;
                    case 10:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                        }
                        break;
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.l = true;
                            this.m = typedArrayObtainStyledAttributes.getDimension(index, this.m);
                        }
                        break;
                    case 12:
                        this.h = b.f(typedArrayObtainStyledAttributes, index, this.h);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(ByteOps.LSHL, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(ByteOps.ISHR, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(Barrier barrier, String str) {
        int iIntValue;
        HashMap<String, Integer> map;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Integer num = null;
            try {
                iIntValue = C0306gq.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.n) != null && map.containsKey(strTrim)) {
                    num = constraintLayout.n.get(strTrim);
                }
                if (num != null && (num instanceof Integer)) {
                    iIntValue = num.intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:132:0x05e8. Please report as an issue. */
    public static a d(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        String str;
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? C0412jq.c : C0412jq.a);
        int[] iArr = d;
        String[] strArr = Tc.d;
        SparseIntArray sparseIntArray = e;
        d dVar = aVar.b;
        e eVar = aVar.e;
        c cVar = aVar.c;
        C0021b c0021b = aVar.d;
        String str2 = "Unknown attribute 0x";
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            a.C0020a c0020a = new a.C0020a();
            cVar.getClass();
            c0021b.getClass();
            dVar.getClass();
            eVar.getClass();
            int i3 = 0;
            while (i3 < indexCount) {
                int i4 = indexCount;
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i5 = i3;
                switch (f.get(index)) {
                    case 2:
                        str = str2;
                        c0020a.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.I));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder(str2);
                        str = str2;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        str = str2;
                        c0020a.c(5, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        str = str2;
                        c0020a.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0021b.C));
                        break;
                    case 7:
                        str = str2;
                        c0020a.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0021b.D));
                        break;
                    case 8:
                        str = str2;
                        if (Build.VERSION.SDK_INT >= 17) {
                            c0020a.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.J));
                        }
                        break;
                    case 11:
                        str = str2;
                        c0020a.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.P));
                        break;
                    case 12:
                        str = str2;
                        c0020a.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.Q));
                        break;
                    case 13:
                        str = str2;
                        c0020a.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.M));
                        break;
                    case 14:
                        str = str2;
                        c0020a.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.O));
                        break;
                    case 15:
                        str = str2;
                        c0020a.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.R));
                        break;
                    case 16:
                        str = str2;
                        c0020a.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.N));
                        break;
                    case 17:
                        str = str2;
                        c0020a.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0021b.d));
                        break;
                    case 18:
                        str = str2;
                        c0020a.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0021b.e));
                        break;
                    case 19:
                        str = str2;
                        c0020a.a(19, typedArrayObtainStyledAttributes.getFloat(index, c0021b.f));
                        break;
                    case 20:
                        str = str2;
                        c0020a.a(20, typedArrayObtainStyledAttributes.getFloat(index, c0021b.w));
                        break;
                    case 21:
                        str = str2;
                        c0020a.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, c0021b.c));
                        break;
                    case 22:
                        str = str2;
                        c0020a.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, dVar.a)]);
                        break;
                    case 23:
                        str = str2;
                        c0020a.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, c0021b.b));
                        break;
                    case 24:
                        str = str2;
                        c0020a.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.F));
                        break;
                    case 27:
                        str = str2;
                        c0020a.b(27, typedArrayObtainStyledAttributes.getInt(index, c0021b.E));
                        break;
                    case 28:
                        str = str2;
                        c0020a.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.G));
                        break;
                    case 31:
                        str = str2;
                        if (Build.VERSION.SDK_INT >= 17) {
                            c0020a.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.K));
                        }
                        break;
                    case 34:
                        str = str2;
                        c0020a.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.H));
                        break;
                    case 37:
                        str = str2;
                        c0020a.a(37, typedArrayObtainStyledAttributes.getFloat(index, c0021b.x));
                        break;
                    case 38:
                        str = str2;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, aVar.a);
                        aVar.a = resourceId;
                        c0020a.b(38, resourceId);
                        break;
                    case 39:
                        str = str2;
                        c0020a.a(39, typedArrayObtainStyledAttributes.getFloat(index, c0021b.U));
                        break;
                    case 40:
                        str = str2;
                        c0020a.a(40, typedArrayObtainStyledAttributes.getFloat(index, c0021b.T));
                        break;
                    case 41:
                        str = str2;
                        c0020a.b(41, typedArrayObtainStyledAttributes.getInt(index, c0021b.V));
                        break;
                    case 42:
                        str = str2;
                        c0020a.b(42, typedArrayObtainStyledAttributes.getInt(index, c0021b.W));
                        break;
                    case 43:
                        str = str2;
                        c0020a.a(43, typedArrayObtainStyledAttributes.getFloat(index, dVar.c));
                        break;
                    case 44:
                        str = str2;
                        if (Build.VERSION.SDK_INT >= 21) {
                            c0020a.d(44, true);
                            c0020a.a(44, typedArrayObtainStyledAttributes.getDimension(index, eVar.m));
                        }
                        break;
                    case 45:
                        str = str2;
                        c0020a.a(45, typedArrayObtainStyledAttributes.getFloat(index, eVar.b));
                        break;
                    case 46:
                        str = str2;
                        c0020a.a(46, typedArrayObtainStyledAttributes.getFloat(index, eVar.c));
                        break;
                    case 47:
                        str = str2;
                        c0020a.a(47, typedArrayObtainStyledAttributes.getFloat(index, eVar.d));
                        break;
                    case 48:
                        str = str2;
                        c0020a.a(48, typedArrayObtainStyledAttributes.getFloat(index, eVar.e));
                        break;
                    case 49:
                        str = str2;
                        c0020a.a(49, typedArrayObtainStyledAttributes.getDimension(index, eVar.f));
                        break;
                    case 50:
                        str = str2;
                        c0020a.a(50, typedArrayObtainStyledAttributes.getDimension(index, eVar.g));
                        break;
                    case 51:
                        str = str2;
                        c0020a.a(51, typedArrayObtainStyledAttributes.getDimension(index, eVar.i));
                        break;
                    case 52:
                        str = str2;
                        c0020a.a(52, typedArrayObtainStyledAttributes.getDimension(index, eVar.j));
                        break;
                    case 53:
                        str = str2;
                        if (Build.VERSION.SDK_INT >= 21) {
                            c0020a.a(53, typedArrayObtainStyledAttributes.getDimension(index, eVar.k));
                        }
                        break;
                    case 54:
                        str = str2;
                        c0020a.b(54, typedArrayObtainStyledAttributes.getInt(index, c0021b.X));
                        break;
                    case 55:
                        str = str2;
                        c0020a.b(55, typedArrayObtainStyledAttributes.getInt(index, c0021b.Y));
                        break;
                    case 56:
                        str = str2;
                        c0020a.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.Z));
                        break;
                    case 57:
                        str = str2;
                        c0020a.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.a0));
                        break;
                    case 58:
                        str = str2;
                        c0020a.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.b0));
                        break;
                    case 59:
                        str = str2;
                        c0020a.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.c0));
                        break;
                    case 60:
                        str = str2;
                        c0020a.a(60, typedArrayObtainStyledAttributes.getFloat(index, eVar.a));
                        break;
                    case 62:
                        str = str2;
                        c0020a.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.A));
                        break;
                    case 63:
                        str = str2;
                        c0020a.a(63, typedArrayObtainStyledAttributes.getFloat(index, c0021b.B));
                        break;
                    case 64:
                        str = str2;
                        c0020a.b(64, f(typedArrayObtainStyledAttributes, index, cVar.a));
                        break;
                    case 65:
                        str = str2;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                            c0020a.c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        } else {
                            c0020a.c(65, typedArrayObtainStyledAttributes.getString(index));
                        }
                        break;
                    case 66:
                        str = str2;
                        c0020a.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        str = str2;
                        c0020a.a(67, typedArrayObtainStyledAttributes.getFloat(index, cVar.e));
                        break;
                    case 68:
                        str = str2;
                        c0020a.a(68, typedArrayObtainStyledAttributes.getFloat(index, dVar.d));
                        break;
                    case 69:
                        str = str2;
                        c0020a.a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        str = str2;
                        c0020a.a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        str = str2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        str = str2;
                        c0020a.b(72, typedArrayObtainStyledAttributes.getInt(index, c0021b.f0));
                        break;
                    case 73:
                        str = str2;
                        c0020a.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.g0));
                        break;
                    case 74:
                        str = str2;
                        c0020a.c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        str = str2;
                        c0020a.d(75, typedArrayObtainStyledAttributes.getBoolean(index, c0021b.n0));
                        break;
                    case 76:
                        str = str2;
                        c0020a.b(76, typedArrayObtainStyledAttributes.getInt(index, cVar.c));
                        break;
                    case 77:
                        str = str2;
                        c0020a.c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        str = str2;
                        c0020a.b(78, typedArrayObtainStyledAttributes.getInt(index, dVar.b));
                        break;
                    case 79:
                        str = str2;
                        c0020a.a(79, typedArrayObtainStyledAttributes.getFloat(index, cVar.d));
                        break;
                    case 80:
                        str = str2;
                        c0020a.d(80, typedArrayObtainStyledAttributes.getBoolean(index, c0021b.l0));
                        break;
                    case 81:
                        str = str2;
                        c0020a.d(81, typedArrayObtainStyledAttributes.getBoolean(index, c0021b.m0));
                        break;
                    case 82:
                        str = str2;
                        c0020a.b(82, typedArrayObtainStyledAttributes.getInteger(index, cVar.b));
                        break;
                    case 83:
                        str = str2;
                        c0020a.b(83, f(typedArrayObtainStyledAttributes, index, eVar.h));
                        break;
                    case 84:
                        str = str2;
                        c0020a.b(84, typedArrayObtainStyledAttributes.getInteger(index, cVar.g));
                        break;
                    case 85:
                        str = str2;
                        c0020a.a(85, typedArrayObtainStyledAttributes.getFloat(index, cVar.f));
                        break;
                    case 86:
                        str = str2;
                        int i6 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i6 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            cVar.i = resourceId2;
                            c0020a.b(89, resourceId2);
                            if (cVar.i != -1) {
                                c0020a.b(88, -2);
                            }
                        } else if (i6 != 3) {
                            c0020a.b(88, typedArrayObtainStyledAttributes.getInteger(index, cVar.i));
                        } else {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            cVar.h = string;
                            c0020a.c(90, string);
                            if (cVar.h.indexOf("/") <= 0) {
                                c0020a.b(88, -1);
                            } else {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                cVar.i = resourceId3;
                                c0020a.b(89, resourceId3);
                                c0020a.b(88, -2);
                            }
                        }
                        break;
                    case 87:
                        str = str2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        str = str2;
                        c0020a.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.L));
                        break;
                    case 94:
                        str = str2;
                        c0020a.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0021b.S));
                        break;
                    case 95:
                        str = str2;
                        g(c0020a, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        str = str2;
                        g(c0020a, typedArrayObtainStyledAttributes, index, 1);
                        continue;
                        i3 = i5 + 1;
                        str2 = str;
                        indexCount = i4;
                        break;
                    case 97:
                        str = str2;
                        c0020a.b(97, typedArrayObtainStyledAttributes.getInt(index, c0021b.o0));
                        break;
                    case 98:
                        str = str2;
                        int i7 = C0731sm.N;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                            aVar.a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.a);
                        } else {
                            typedArrayObtainStyledAttributes.getString(index);
                        }
                        break;
                    case 99:
                        str = str2;
                        c0020a.d(99, typedArrayObtainStyledAttributes.getBoolean(index, c0021b.g));
                        break;
                }
                i3 = i5 + 1;
                str2 = str;
                indexCount = i4;
            }
        } else {
            int i8 = 1;
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            int i9 = 0;
            while (i9 < indexCount2) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index2 != i8 && 23 != index2) {
                    if (24 != index2) {
                        cVar.getClass();
                        c0021b.getClass();
                        dVar.getClass();
                        eVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        c0021b.p = f(typedArrayObtainStyledAttributes, index2, c0021b.p);
                        i2 = 1;
                        break;
                    case 2:
                        i = indexCount2;
                        c0021b.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.I);
                        i2 = 1;
                        break;
                    case 3:
                        i = indexCount2;
                        c0021b.o = f(typedArrayObtainStyledAttributes, index2, c0021b.o);
                        i2 = 1;
                        break;
                    case 4:
                        i = indexCount2;
                        c0021b.n = f(typedArrayObtainStyledAttributes, index2, c0021b.n);
                        i2 = 1;
                        break;
                    case 5:
                        i = indexCount2;
                        c0021b.y = typedArrayObtainStyledAttributes.getString(index2);
                        i2 = 1;
                        break;
                    case 6:
                        i = indexCount2;
                        c0021b.C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0021b.C);
                        i2 = 1;
                        break;
                    case 7:
                        i = indexCount2;
                        c0021b.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0021b.D);
                        i2 = 1;
                        break;
                    case 8:
                        i = indexCount2;
                        if (Build.VERSION.SDK_INT >= 17) {
                            c0021b.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.J);
                        }
                        i2 = 1;
                        break;
                    case 9:
                        i = indexCount2;
                        c0021b.v = f(typedArrayObtainStyledAttributes, index2, c0021b.v);
                        i2 = 1;
                        break;
                    case 10:
                        i = indexCount2;
                        c0021b.u = f(typedArrayObtainStyledAttributes, index2, c0021b.u);
                        i2 = 1;
                        break;
                    case 11:
                        i = indexCount2;
                        c0021b.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.P);
                        i2 = 1;
                        break;
                    case 12:
                        i = indexCount2;
                        c0021b.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.Q);
                        i2 = 1;
                        break;
                    case 13:
                        i = indexCount2;
                        c0021b.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.M);
                        i2 = 1;
                        break;
                    case 14:
                        i = indexCount2;
                        c0021b.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.O);
                        i2 = 1;
                        break;
                    case 15:
                        i = indexCount2;
                        c0021b.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.R);
                        i2 = 1;
                        break;
                    case 16:
                        i = indexCount2;
                        c0021b.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.N);
                        i2 = 1;
                        break;
                    case 17:
                        i = indexCount2;
                        c0021b.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0021b.d);
                        i2 = 1;
                        break;
                    case 18:
                        i = indexCount2;
                        c0021b.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0021b.e);
                        i2 = 1;
                        break;
                    case 19:
                        i = indexCount2;
                        c0021b.f = typedArrayObtainStyledAttributes.getFloat(index2, c0021b.f);
                        i2 = 1;
                        break;
                    case 20:
                        i = indexCount2;
                        c0021b.w = typedArrayObtainStyledAttributes.getFloat(index2, c0021b.w);
                        i2 = 1;
                        break;
                    case 21:
                        i = indexCount2;
                        c0021b.c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0021b.c);
                        i2 = 1;
                        break;
                    case 22:
                        i = indexCount2;
                        int i10 = typedArrayObtainStyledAttributes.getInt(index2, dVar.a);
                        dVar.a = i10;
                        dVar.a = iArr[i10];
                        i2 = 1;
                        break;
                    case 23:
                        i = indexCount2;
                        c0021b.b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0021b.b);
                        i2 = 1;
                        break;
                    case 24:
                        i = indexCount2;
                        c0021b.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.F);
                        i2 = 1;
                        break;
                    case 25:
                        i = indexCount2;
                        c0021b.h = f(typedArrayObtainStyledAttributes, index2, c0021b.h);
                        i2 = 1;
                        break;
                    case 26:
                        i = indexCount2;
                        c0021b.i = f(typedArrayObtainStyledAttributes, index2, c0021b.i);
                        i2 = 1;
                        break;
                    case 27:
                        i = indexCount2;
                        c0021b.E = typedArrayObtainStyledAttributes.getInt(index2, c0021b.E);
                        i2 = 1;
                        break;
                    case 28:
                        i = indexCount2;
                        c0021b.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.G);
                        i2 = 1;
                        break;
                    case 29:
                        i = indexCount2;
                        c0021b.j = f(typedArrayObtainStyledAttributes, index2, c0021b.j);
                        i2 = 1;
                        break;
                    case 30:
                        i = indexCount2;
                        c0021b.k = f(typedArrayObtainStyledAttributes, index2, c0021b.k);
                        i2 = 1;
                        break;
                    case 31:
                        i = indexCount2;
                        if (Build.VERSION.SDK_INT < 17) {
                            i2 = 1;
                        } else {
                            c0021b.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.K);
                            i2 = 1;
                        }
                        break;
                    case 32:
                        i = indexCount2;
                        c0021b.s = f(typedArrayObtainStyledAttributes, index2, c0021b.s);
                        i2 = 1;
                        break;
                    case 33:
                        i = indexCount2;
                        c0021b.t = f(typedArrayObtainStyledAttributes, index2, c0021b.t);
                        i2 = 1;
                        break;
                    case 34:
                        i = indexCount2;
                        c0021b.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.H);
                        i2 = 1;
                        break;
                    case 35:
                        i = indexCount2;
                        c0021b.m = f(typedArrayObtainStyledAttributes, index2, c0021b.m);
                        i2 = 1;
                        break;
                    case 36:
                        i = indexCount2;
                        c0021b.l = f(typedArrayObtainStyledAttributes, index2, c0021b.l);
                        i2 = 1;
                        break;
                    case 37:
                        i = indexCount2;
                        c0021b.x = typedArrayObtainStyledAttributes.getFloat(index2, c0021b.x);
                        i2 = 1;
                        break;
                    case 38:
                        i = indexCount2;
                        aVar.a = typedArrayObtainStyledAttributes.getResourceId(index2, aVar.a);
                        i2 = 1;
                        break;
                    case 39:
                        i = indexCount2;
                        c0021b.U = typedArrayObtainStyledAttributes.getFloat(index2, c0021b.U);
                        i2 = 1;
                        break;
                    case 40:
                        i = indexCount2;
                        c0021b.T = typedArrayObtainStyledAttributes.getFloat(index2, c0021b.T);
                        i2 = 1;
                        break;
                    case 41:
                        i = indexCount2;
                        c0021b.V = typedArrayObtainStyledAttributes.getInt(index2, c0021b.V);
                        i2 = 1;
                        break;
                    case 42:
                        i = indexCount2;
                        c0021b.W = typedArrayObtainStyledAttributes.getInt(index2, c0021b.W);
                        i2 = 1;
                        break;
                    case 43:
                        i = indexCount2;
                        dVar.c = typedArrayObtainStyledAttributes.getFloat(index2, dVar.c);
                        i2 = 1;
                        break;
                    case 44:
                        i = indexCount2;
                        if (Build.VERSION.SDK_INT >= 21) {
                            eVar.l = true;
                            eVar.m = typedArrayObtainStyledAttributes.getDimension(index2, eVar.m);
                        }
                        i2 = 1;
                        break;
                    case 45:
                        i = indexCount2;
                        eVar.b = typedArrayObtainStyledAttributes.getFloat(index2, eVar.b);
                        i2 = 1;
                        break;
                    case 46:
                        i = indexCount2;
                        eVar.c = typedArrayObtainStyledAttributes.getFloat(index2, eVar.c);
                        i2 = 1;
                        break;
                    case 47:
                        i = indexCount2;
                        eVar.d = typedArrayObtainStyledAttributes.getFloat(index2, eVar.d);
                        i2 = 1;
                        break;
                    case 48:
                        i = indexCount2;
                        eVar.e = typedArrayObtainStyledAttributes.getFloat(index2, eVar.e);
                        i2 = 1;
                        break;
                    case 49:
                        i = indexCount2;
                        eVar.f = typedArrayObtainStyledAttributes.getDimension(index2, eVar.f);
                        i2 = 1;
                        break;
                    case 50:
                        i = indexCount2;
                        eVar.g = typedArrayObtainStyledAttributes.getDimension(index2, eVar.g);
                        i2 = 1;
                        break;
                    case 51:
                        i = indexCount2;
                        eVar.i = typedArrayObtainStyledAttributes.getDimension(index2, eVar.i);
                        i2 = 1;
                        break;
                    case 52:
                        i = indexCount2;
                        eVar.j = typedArrayObtainStyledAttributes.getDimension(index2, eVar.j);
                        i2 = 1;
                        break;
                    case 53:
                        i = indexCount2;
                        if (Build.VERSION.SDK_INT >= 21) {
                            eVar.k = typedArrayObtainStyledAttributes.getDimension(index2, eVar.k);
                        }
                        i2 = 1;
                        break;
                    case 54:
                        i = indexCount2;
                        c0021b.X = typedArrayObtainStyledAttributes.getInt(index2, c0021b.X);
                        i2 = 1;
                        break;
                    case 55:
                        i = indexCount2;
                        c0021b.Y = typedArrayObtainStyledAttributes.getInt(index2, c0021b.Y);
                        i2 = 1;
                        break;
                    case 56:
                        i = indexCount2;
                        c0021b.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.Z);
                        i2 = 1;
                        break;
                    case 57:
                        i = indexCount2;
                        c0021b.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.a0);
                        i2 = 1;
                        break;
                    case 58:
                        i = indexCount2;
                        c0021b.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.b0);
                        i2 = 1;
                        break;
                    case 59:
                        i = indexCount2;
                        c0021b.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.c0);
                        i2 = 1;
                        break;
                    case 60:
                        i = indexCount2;
                        eVar.a = typedArrayObtainStyledAttributes.getFloat(index2, eVar.a);
                        i2 = 1;
                        break;
                    case 61:
                        i = indexCount2;
                        c0021b.z = f(typedArrayObtainStyledAttributes, index2, c0021b.z);
                        i2 = 1;
                        break;
                    case 62:
                        i = indexCount2;
                        c0021b.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.A);
                        i2 = 1;
                        break;
                    case 63:
                        i = indexCount2;
                        c0021b.B = typedArrayObtainStyledAttributes.getFloat(index2, c0021b.B);
                        i2 = 1;
                        break;
                    case 64:
                        i = indexCount2;
                        cVar.a = f(typedArrayObtainStyledAttributes, index2, cVar.a);
                        i2 = 1;
                        break;
                    case 65:
                        i = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            cVar.getClass();
                        } else {
                            String str3 = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            cVar.getClass();
                        }
                        i2 = 1;
                        break;
                    case 66:
                        i = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        cVar.getClass();
                        i2 = 1;
                        break;
                    case 67:
                        i = indexCount2;
                        cVar.e = typedArrayObtainStyledAttributes.getFloat(index2, cVar.e);
                        i2 = 1;
                        break;
                    case 68:
                        i = indexCount2;
                        dVar.d = typedArrayObtainStyledAttributes.getFloat(index2, dVar.d);
                        i2 = 1;
                        break;
                    case 69:
                        i = indexCount2;
                        c0021b.d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        i2 = 1;
                        break;
                    case 70:
                        i = indexCount2;
                        c0021b.e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        i2 = 1;
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        i2 = 1;
                        break;
                    case 72:
                        i = indexCount2;
                        c0021b.f0 = typedArrayObtainStyledAttributes.getInt(index2, c0021b.f0);
                        i2 = 1;
                        break;
                    case 73:
                        i = indexCount2;
                        c0021b.g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.g0);
                        i2 = 1;
                        break;
                    case 74:
                        i = indexCount2;
                        c0021b.j0 = typedArrayObtainStyledAttributes.getString(index2);
                        i2 = 1;
                        break;
                    case 75:
                        i = indexCount2;
                        c0021b.n0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0021b.n0);
                        i2 = 1;
                        break;
                    case 76:
                        i = indexCount2;
                        cVar.c = typedArrayObtainStyledAttributes.getInt(index2, cVar.c);
                        i2 = 1;
                        break;
                    case 77:
                        i = indexCount2;
                        c0021b.k0 = typedArrayObtainStyledAttributes.getString(index2);
                        i2 = 1;
                        break;
                    case 78:
                        i = indexCount2;
                        dVar.b = typedArrayObtainStyledAttributes.getInt(index2, dVar.b);
                        i2 = 1;
                        break;
                    case 79:
                        i = indexCount2;
                        cVar.d = typedArrayObtainStyledAttributes.getFloat(index2, cVar.d);
                        i2 = 1;
                        break;
                    case 80:
                        i = indexCount2;
                        c0021b.l0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0021b.l0);
                        i2 = 1;
                        break;
                    case 81:
                        i = indexCount2;
                        c0021b.m0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0021b.m0);
                        i2 = 1;
                        break;
                    case 82:
                        i = indexCount2;
                        cVar.b = typedArrayObtainStyledAttributes.getInteger(index2, cVar.b);
                        i2 = 1;
                        break;
                    case 83:
                        i = indexCount2;
                        eVar.h = f(typedArrayObtainStyledAttributes, index2, eVar.h);
                        i2 = 1;
                        break;
                    case 84:
                        i = indexCount2;
                        cVar.g = typedArrayObtainStyledAttributes.getInteger(index2, cVar.g);
                        i2 = 1;
                        break;
                    case 85:
                        i = indexCount2;
                        cVar.f = typedArrayObtainStyledAttributes.getFloat(index2, cVar.f);
                        i2 = 1;
                        break;
                    case 86:
                        i = indexCount2;
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i11 == 1) {
                            cVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i11 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            cVar.h = string2;
                            if (string2.indexOf("/") > 0) {
                                cVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, cVar.i);
                        }
                        i2 = 1;
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        i2 = 1;
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        i = indexCount2;
                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        i2 = 1;
                        break;
                    case 91:
                        i = indexCount2;
                        c0021b.q = f(typedArrayObtainStyledAttributes, index2, c0021b.q);
                        i2 = 1;
                        break;
                    case 92:
                        i = indexCount2;
                        c0021b.r = f(typedArrayObtainStyledAttributes, index2, c0021b.r);
                        i2 = 1;
                        break;
                    case 93:
                        i = indexCount2;
                        c0021b.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.L);
                        i2 = 1;
                        break;
                    case 94:
                        i = indexCount2;
                        c0021b.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0021b.S);
                        i2 = 1;
                        break;
                    case 95:
                        i = indexCount2;
                        g(c0021b, typedArrayObtainStyledAttributes, index2, 0);
                        i2 = 1;
                        break;
                    case 96:
                        i = indexCount2;
                        i2 = 1;
                        g(c0021b, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        c0021b.o0 = typedArrayObtainStyledAttributes.getInt(index2, c0021b.o0);
                        i2 = 1;
                        break;
                }
                i9 += i2;
                indexCount2 = i;
                i8 = 1;
            }
            if (c0021b.j0 != null) {
                c0021b.i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    public static void g(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        a.C0020a c0020a;
        C0021b c0021b;
        ConstraintLayout.a aVar;
        if (obj == null) {
            return;
        }
        int i3 = typedArray.peekValue(i).type;
        boolean z = true;
        int i4 = 0;
        if (i3 != 3) {
            if (i3 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize != -4) {
                    if (dimensionPixelSize != -3 && (dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                    }
                    z = false;
                } else {
                    i4 = -2;
                }
                if (obj instanceof ConstraintLayout.a) {
                    aVar = (ConstraintLayout.a) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) aVar).width = i4;
                        aVar.W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) aVar).height = i4;
                        aVar.X = z;
                        return;
                    }
                }
                if (obj instanceof C0021b) {
                    c0021b = (C0021b) obj;
                    if (i2 == 0) {
                        c0021b.b = i4;
                        c0021b.l0 = z;
                        return;
                    } else {
                        c0021b.c = i4;
                        c0021b.m0 = z;
                        return;
                    }
                }
                if (obj instanceof a.C0020a) {
                    c0020a = (a.C0020a) obj;
                    if (i2 == 0) {
                        c0020a.b(23, i4);
                        c0020a.d(80, z);
                        return;
                    } else {
                        c0020a.b(21, i4);
                        c0020a.d(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
            i4 = dimensionPixelSize;
            z = false;
            if (obj instanceof ConstraintLayout.a) {
                aVar = (ConstraintLayout.a) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) aVar).width = i4;
                    aVar.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) aVar).height = i4;
                    aVar.X = z;
                    return;
                }
            }
            if (obj instanceof C0021b) {
                c0021b = (C0021b) obj;
                if (i2 == 0) {
                    c0021b.b = i4;
                    c0021b.l0 = z;
                    return;
                } else {
                    c0021b.c = i4;
                    c0021b.m0 = z;
                    return;
                }
            }
            if (obj instanceof a.C0020a) {
                c0020a = (a.C0020a) obj;
                if (i2 == 0) {
                    c0020a.b(23, i4);
                    c0020a.d(80, z);
                    return;
                } else {
                    c0020a.b(21, i4);
                    c0020a.d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.a) {
                    ConstraintLayout.a aVar2 = (ConstraintLayout.a) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) aVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) aVar2).height = 0;
                    }
                    h(aVar2, strTrim2);
                    return;
                }
                if (obj instanceof C0021b) {
                    ((C0021b) obj).y = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C0020a) {
                        ((a.C0020a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.a) {
                        ConstraintLayout.a aVar3 = (ConstraintLayout.a) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) aVar3).width = 0;
                            aVar3.H = f2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) aVar3).height = 0;
                            aVar3.I = f2;
                        }
                    } else if (obj instanceof C0021b) {
                        C0021b c0021b2 = (C0021b) obj;
                        if (i2 == 0) {
                            c0021b2.b = 0;
                            c0021b2.U = f2;
                        } else {
                            c0021b2.c = 0;
                            c0021b2.T = f2;
                        }
                    } else if (obj instanceof a.C0020a) {
                        a.C0020a c0020a2 = (a.C0020a) obj;
                        if (i2 == 0) {
                            c0020a2.b(23, 0);
                            c0020a2.a(39, f2);
                        } else {
                            c0020a2.b(21, 0);
                            c0020a2.a(40, f2);
                        }
                    }
                } else {
                    if (!"parent".equalsIgnoreCase(strTrim)) {
                        return;
                    }
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.a) {
                        ConstraintLayout.a aVar4 = (ConstraintLayout.a) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) aVar4).width = 0;
                            aVar4.R = fMax;
                            aVar4.L = 2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) aVar4).height = 0;
                            aVar4.S = fMax;
                            aVar4.M = 2;
                        }
                    } else if (obj instanceof C0021b) {
                        C0021b c0021b3 = (C0021b) obj;
                        if (i2 == 0) {
                            c0021b3.b = 0;
                            c0021b3.d0 = fMax;
                            c0021b3.X = 2;
                        } else {
                            c0021b3.c = 0;
                            c0021b3.e0 = fMax;
                            c0021b3.Y = 2;
                        }
                    } else if (obj instanceof a.C0020a) {
                        a.C0020a c0020a3 = (a.C0020a) obj;
                        if (i2 == 0) {
                            c0020a3.b(23, 0);
                            c0020a3.b(54, 2);
                        } else {
                            c0020a3.b(21, 0);
                            c0020a3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void h(ConstraintLayout.a aVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = 0;
            int i2 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i2 = i;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (i2 == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        aVar.G = str;
    }

    public final void a(ConstraintLayout constraintLayout) {
        ViewGroup viewGroup;
        int i;
        HashMap<Integer, a> map;
        int i2;
        int i3;
        HashMap<Integer, a> map2;
        String resourceEntryName;
        b bVar = this;
        int i4 = 1;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map3 = bVar.c;
        HashSet<Integer> hashSet = new HashSet(map3.keySet());
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout.getChildAt(i5);
            int id = childAt.getId();
            if (!map3.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb.append(resourceEntryName);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (bVar.b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map3.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = map3.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                C0021b c0021b = aVar.d;
                                c0021b.h0 = i4;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(c0021b.f0);
                                barrier.setMargin(c0021b.g0);
                                barrier.setAllowsGoneWidget(c0021b.n0);
                                int[] iArr = c0021b.i0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = c0021b.j0;
                                    if (str != null) {
                                        int[] iArrC = c(barrier, str);
                                        c0021b.i0 = iArrC;
                                        barrier.setReferencedIds(iArrC);
                                    }
                                }
                            }
                            ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
                            aVar2.a();
                            aVar.a(aVar2);
                            HashMap<String, C0576oa> map4 = aVar.f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map4.keySet()) {
                                C0576oa c0576oa = map4.get(str2);
                                String strL = !c0576oa.a ? P5.l("set", str2) : str2;
                                HashMap<String, C0576oa> map5 = map4;
                                try {
                                    switch (P5.s(c0576oa.c)) {
                                        case 0:
                                            i3 = childCount;
                                            map2 = map3;
                                            Class<?>[] clsArr = new Class[1];
                                            try {
                                                clsArr[0] = Integer.TYPE;
                                                cls.getMethod(strL, clsArr).invoke(childAt, Integer.valueOf(c0576oa.d));
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder sbN = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                sbN.append(cls.getName());
                                                Log.e("TransitionLayout", sbN.toString());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strL);
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                StringBuilder sbN2 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                sbN2.append(cls.getName());
                                                Log.e("TransitionLayout", sbN2.toString());
                                                e.printStackTrace();
                                            }
                                            break;
                                        case 1:
                                            i3 = childCount;
                                            map2 = map3;
                                            cls.getMethod(strL, Float.TYPE).invoke(childAt, Float.valueOf(c0576oa.e));
                                            break;
                                        case 2:
                                            i3 = childCount;
                                            map2 = map3;
                                            cls.getMethod(strL, Integer.TYPE).invoke(childAt, Integer.valueOf(c0576oa.h));
                                            break;
                                        case 3:
                                            i3 = childCount;
                                            map2 = map3;
                                            Method method = cls.getMethod(strL, Drawable.class);
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(c0576oa.h);
                                            method.invoke(childAt, colorDrawable);
                                            break;
                                        case 4:
                                            i3 = childCount;
                                            map2 = map3;
                                            cls.getMethod(strL, CharSequence.class).invoke(childAt, c0576oa.f);
                                            break;
                                        case 5:
                                            i3 = childCount;
                                            map2 = map3;
                                            cls.getMethod(strL, Boolean.TYPE).invoke(childAt, Boolean.valueOf(c0576oa.g));
                                            break;
                                        case 6:
                                            i3 = childCount;
                                            try {
                                                map2 = map3;
                                                try {
                                                    cls.getMethod(strL, Float.TYPE).invoke(childAt, Float.valueOf(c0576oa.e));
                                                } catch (IllegalAccessException e5) {
                                                    e = e5;
                                                    StringBuilder sbN3 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                    sbN3.append(cls.getName());
                                                    Log.e("TransitionLayout", sbN3.toString());
                                                    e.printStackTrace();
                                                } catch (NoSuchMethodException e6) {
                                                    e = e6;
                                                    Log.e("TransitionLayout", e.getMessage());
                                                    Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                                    Log.e("TransitionLayout", cls.getName() + " must have a method " + strL);
                                                } catch (InvocationTargetException e7) {
                                                    e = e7;
                                                    StringBuilder sbN4 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                    sbN4.append(cls.getName());
                                                    Log.e("TransitionLayout", sbN4.toString());
                                                    e.printStackTrace();
                                                }
                                            } catch (IllegalAccessException e8) {
                                                e = e8;
                                                map2 = map3;
                                                StringBuilder sbN5 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                sbN5.append(cls.getName());
                                                Log.e("TransitionLayout", sbN5.toString());
                                                e.printStackTrace();
                                                map4 = map5;
                                                childCount = i3;
                                                map3 = map2;
                                                break;
                                            } catch (NoSuchMethodException e9) {
                                                e = e9;
                                                map2 = map3;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strL);
                                                map4 = map5;
                                                childCount = i3;
                                                map3 = map2;
                                                break;
                                            } catch (InvocationTargetException e10) {
                                                e = e10;
                                                map2 = map3;
                                                StringBuilder sbN6 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                sbN6.append(cls.getName());
                                                Log.e("TransitionLayout", sbN6.toString());
                                                e.printStackTrace();
                                                map4 = map5;
                                                childCount = i3;
                                                map3 = map2;
                                                break;
                                            }
                                            break;
                                        case 7:
                                            i3 = childCount;
                                            try {
                                                cls.getMethod(strL, Integer.TYPE).invoke(childAt, Integer.valueOf(c0576oa.d));
                                                map2 = map3;
                                            } catch (IllegalAccessException e11) {
                                                e = e11;
                                                map2 = map3;
                                                StringBuilder sbN7 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                sbN7.append(cls.getName());
                                                Log.e("TransitionLayout", sbN7.toString());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e12) {
                                                e = e12;
                                                map2 = map3;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strL);
                                            } catch (InvocationTargetException e13) {
                                                e = e13;
                                                map2 = map3;
                                                StringBuilder sbN8 = P5.n(" Custom Attribute \"", str2, "\" not found on ");
                                                sbN8.append(cls.getName());
                                                Log.e("TransitionLayout", sbN8.toString());
                                                e.printStackTrace();
                                            }
                                            break;
                                        default:
                                            i3 = childCount;
                                            map2 = map3;
                                            break;
                                    }
                                } catch (IllegalAccessException e14) {
                                    e = e14;
                                    i3 = childCount;
                                } catch (NoSuchMethodException e15) {
                                    e = e15;
                                    i3 = childCount;
                                } catch (InvocationTargetException e16) {
                                    e = e16;
                                    i3 = childCount;
                                }
                                map4 = map5;
                                childCount = i3;
                                map3 = map2;
                            }
                            i = childCount;
                            map = map3;
                            childAt.setLayoutParams(aVar2);
                            d dVar = aVar.b;
                            if (dVar.b == 0) {
                                childAt.setVisibility(dVar.a);
                            }
                            int i6 = Build.VERSION.SDK_INT;
                            if (i6 >= 17) {
                                childAt.setAlpha(dVar.c);
                                e eVar = aVar.e;
                                childAt.setRotation(eVar.a);
                                childAt.setRotationX(eVar.b);
                                childAt.setRotationY(eVar.c);
                                childAt.setScaleX(eVar.d);
                                childAt.setScaleY(eVar.e);
                                if (eVar.h != -1) {
                                    View viewFindViewById = ((View) childAt.getParent()).findViewById(eVar.h);
                                    if (viewFindViewById != null) {
                                        float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                        float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                        if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                            float left = right - childAt.getLeft();
                                            float top = bottom - childAt.getTop();
                                            childAt.setPivotX(left);
                                            childAt.setPivotY(top);
                                        }
                                    }
                                } else {
                                    if (!Float.isNaN(eVar.f)) {
                                        childAt.setPivotX(eVar.f);
                                    }
                                    if (!Float.isNaN(eVar.g)) {
                                        childAt.setPivotY(eVar.g);
                                    }
                                }
                                childAt.setTranslationX(eVar.i);
                                childAt.setTranslationY(eVar.j);
                                if (i6 >= 21) {
                                    childAt.setTranslationZ(eVar.k);
                                    if (eVar.l) {
                                        childAt.setElevation(eVar.m);
                                    }
                                }
                            }
                        }
                    } else {
                        i = childCount;
                        map = map3;
                    }
                    i2 = 1;
                }
                i5 += i2;
                bVar = this;
                childCount = i;
                map3 = map;
                i4 = 1;
            }
            i = childCount;
            map = map3;
            i2 = 1;
            i5 += i2;
            bVar = this;
            childCount = i;
            map3 = map;
            i4 = 1;
        }
        int i7 = childCount;
        HashMap<Integer, a> map6 = map3;
        for (Integer num : hashSet) {
            HashMap<Integer, a> map7 = map6;
            a aVar3 = map7.get(num);
            if (aVar3 != null) {
                C0021b c0021b2 = aVar3.d;
                if (c0021b2.h0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = c0021b2.i0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str3 = c0021b2.j0;
                        if (str3 != null) {
                            int[] iArrC2 = c(barrier2, str3);
                            c0021b2.i0 = iArrC2;
                            barrier2.setReferencedIds(iArrC2);
                        }
                    }
                    barrier2.setType(c0021b2.f0);
                    barrier2.setMargin(c0021b2.g0);
                    Ds ds = ConstraintLayout.s;
                    ConstraintLayout.a aVar4 = new ConstraintLayout.a();
                    barrier2.k();
                    aVar3.a(aVar4);
                    viewGroup = constraintLayout;
                    viewGroup.addView(barrier2, aVar4);
                } else {
                    viewGroup = constraintLayout;
                }
                if (c0021b2.a) {
                    androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d(constraintLayout.getContext());
                    dVar2.setId(num.intValue());
                    Ds ds2 = ConstraintLayout.s;
                    ConstraintLayout.a aVar5 = new ConstraintLayout.a();
                    aVar3.a(aVar5);
                    viewGroup.addView(dVar2, aVar5);
                }
            }
            map6 = map7;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            View childAt2 = constraintLayout.getChildAt(i8);
            if (childAt2 instanceof androidx.constraintlayout.widget.a) {
                ((androidx.constraintlayout.widget.a) childAt2).f(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = bVar.c;
        map.clear();
        int i = 0;
        while (i < childCount) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.a aVar = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new a());
            }
            a aVar2 = map.get(Integer.valueOf(id));
            if (aVar2 != null) {
                HashMap<String, C0576oa> map2 = bVar.a;
                HashMap<String, C0576oa> map3 = new HashMap<>();
                Class<?> cls = childAt.getClass();
                for (String str : map2.keySet()) {
                    C0576oa c0576oa = map2.get(str);
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new C0576oa(c0576oa, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new C0576oa(c0576oa, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                    } catch (NoSuchMethodException e3) {
                        e3.printStackTrace();
                    } catch (InvocationTargetException e4) {
                        e4.printStackTrace();
                    }
                }
                aVar2.f = map3;
                aVar2.b(id, aVar);
                int visibility = childAt.getVisibility();
                d dVar = aVar2.b;
                dVar.a = visibility;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 17) {
                    dVar.c = childAt.getAlpha();
                    float rotation = childAt.getRotation();
                    e eVar = aVar2.e;
                    eVar.a = rotation;
                    eVar.b = childAt.getRotationX();
                    eVar.c = childAt.getRotationY();
                    eVar.d = childAt.getScaleX();
                    eVar.e = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        eVar.f = pivotX;
                        eVar.g = pivotY;
                    }
                    eVar.i = childAt.getTranslationX();
                    eVar.j = childAt.getTranslationY();
                    if (i2 >= 21) {
                        eVar.k = childAt.getTranslationZ();
                        if (eVar.l) {
                            eVar.m = childAt.getElevation();
                        }
                    }
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
                    C0021b c0021b = aVar2.d;
                    c0021b.n0 = allowsGoneWidget;
                    c0021b.i0 = barrier.getReferencedIds();
                    c0021b.f0 = barrier.getType();
                    c0021b.g0 = barrier.getMargin();
                }
            }
            i++;
            bVar = this;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarD.d.a = true;
                    }
                    this.c.put(Integer.valueOf(aVarD.a), aVarD);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
