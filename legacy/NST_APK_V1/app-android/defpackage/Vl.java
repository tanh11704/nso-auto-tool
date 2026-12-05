package defpackage;

import com.android.dx.io.Opcodes;
import com.arthenica.mobileffmpeg.Config;

/* JADX INFO: compiled from: MethodWriter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vl extends Ul {
    public static final int[] Z = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0};
    public int A;
    public B1[] B;
    public int C;
    public B1[] D;
    public B1 E;
    public B1 F;
    public C0321h5 G;
    public int H;
    public C0321h5 I;
    public C0964z3 J;
    public final int K;
    public final C0621pj L;
    public C0621pj M;
    public C0621pj N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int[] S;
    public int[] T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public final Tu a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;
    public final String f;
    public int g;
    public int h;
    public final C0321h5 i;
    public Eg j;
    public Eg k;
    public int l;
    public C0321h5 m;
    public int n;
    public C0321h5 o;
    public int p;
    public C0321h5 q;
    public int r;
    public C0321h5 s;
    public B1 t;
    public B1 u;
    public final int v;
    public final int[] w;
    public final int x;
    public B1 y;
    public B1 z;

    public Vl(Tu tu, int i, String str, String str2, String str3, String[] strArr, int i2) {
        super(589824);
        this.i = new C0321h5();
        this.a = tu;
        this.b = "<init>".equals(str) ? 262144 | i : i;
        this.c = tu.i(str);
        this.d = str;
        this.e = tu.i(str2);
        this.f = str2;
        this.x = str3 == null ? 0 : tu.i(str3);
        if (strArr == null || strArr.length <= 0) {
            this.v = 0;
            this.w = null;
        } else {
            int length = strArr.length;
            this.v = length;
            this.w = new int[length];
            for (int i3 = 0; i3 < this.v; i3++) {
                this.w[i3] = tu.j(7, strArr[i3]).a;
            }
        }
        this.K = i2;
        if (i2 != 0) {
            int iB = Kw.b(str2) >> 2;
            iB = (i & 8) != 0 ? iB - 1 : iB;
            this.h = iB;
            this.Q = iB;
            C0621pj c0621pj = new C0621pj();
            this.L = c0621pj;
            visitLabel(c0621pj);
        }
    }

    public final void a(int i, C0621pj c0621pj) {
        C0621pj c0621pj2 = this.N;
        c0621pj2.l = new X2(i, c0621pj, c0621pj2.l);
    }

    public final void b() {
        int i = this.K;
        if (i != 4) {
            if (i == 1) {
                this.N.h = (short) this.P;
                this.N = null;
                return;
            }
            return;
        }
        C0621pj c0621pj = new C0621pj();
        c0621pj.j = new If(c0621pj);
        C0321h5 c0321h5 = this.i;
        c0621pj.e((byte[]) c0321h5.b, this.s, c0321h5.a);
        this.M.k = c0621pj;
        this.M = c0621pj;
        this.N = null;
    }

    public final void c(int i, int i2) {
        while (i < i2) {
            int i3 = this.T[i];
            C0321h5 c0321h5 = this.s;
            int i4 = ((-67108864) & i3) >> 26;
            Tu tu = this.a;
            if (i4 == 0) {
                int i5 = i3 & 1048575;
                int i6 = i3 & 62914560;
                if (i6 == 4194304) {
                    c0321h5.h(i5);
                } else if (i6 == 8388608) {
                    c0321h5.h(7);
                    c0321h5.k(tu.j(7, tu.l[i5].e).a);
                } else if (i6 == 12582912) {
                    c0321h5.h(8);
                    c0321h5.k((int) tu.l[i5].f);
                } else {
                    if (i6 != 16777216) {
                        throw new AssertionError();
                    }
                    c0321h5.h(8);
                    C0621pj c0621pj = tu.n[(int) tu.l[i5].f].b;
                    if ((c0621pj.a & 4) == 0) {
                        c0621pj.a(0, 805306368, c0321h5.a);
                    }
                    c0321h5.k(c0621pj.d);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i7 = i4 - 1;
                    if (i4 > 0) {
                        sb.append('[');
                        i4 = i7;
                    } else {
                        if ((i3 & 62914560) == 8388608) {
                            sb.append('L');
                            sb.append(tu.l[i3 & 1048575].e);
                            sb.append(';');
                        } else {
                            int i8 = i3 & 1048575;
                            if (i8 == 1) {
                                sb.append('I');
                            } else if (i8 == 2) {
                                sb.append('F');
                            } else if (i8 == 3) {
                                sb.append('D');
                            } else if (i8 != 4) {
                                switch (i8) {
                                    case 9:
                                        sb.append('Z');
                                        break;
                                    case 10:
                                        sb.append('B');
                                        break;
                                    case 11:
                                        sb.append('C');
                                        break;
                                    case 12:
                                        sb.append('S');
                                        break;
                                    default:
                                        throw new AssertionError();
                                }
                            } else {
                                sb.append('J');
                            }
                        }
                        c0321h5.h(7);
                        c0321h5.k(tu.j(7, sb.toString()).a);
                    }
                }
            }
            i++;
        }
    }

    public final void d(Object obj) {
        if (obj instanceof Integer) {
            this.s.h(((Integer) obj).intValue());
            return;
        }
        if (obj instanceof String) {
            C0321h5 c0321h5 = this.s;
            c0321h5.h(7);
            c0321h5.k(this.a.j(7, (String) obj).a);
            return;
        }
        this.s.h(8);
        C0621pj c0621pj = (C0621pj) obj;
        C0321h5 c0321h6 = this.s;
        if ((c0621pj.a & 4) == 0) {
            c0621pj.a(0, 805306368, c0321h6.a);
        }
        c0321h6.k(c0621pj.d);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    public final void e() {
        char c;
        int[] iArr = this.S;
        if (iArr != null) {
            if (this.s == null) {
                this.s = new C0321h5();
            }
            int[] iArr2 = this.T;
            int i = iArr2[1];
            int i2 = iArr2[2];
            if (this.a.c < 50) {
                C0321h5 c0321h5 = this.s;
                c0321h5.k(iArr2[0]);
                c0321h5.k(i);
                int i3 = i + 3;
                c(3, i3);
                this.s.k(i2);
                c(i3, i2 + i3);
            } else {
                int i4 = this.r == 0 ? iArr2[0] : (iArr2[0] - iArr[0]) - 1;
                int i5 = iArr[1];
                int i6 = i - i5;
                if (i2 == 0) {
                    switch (i6) {
                        case -3:
                        case -2:
                        case -1:
                            c = 248;
                            break;
                        case 0:
                            c = i4 < 64 ? (char) 0 : (char) 251;
                            break;
                        case 1:
                        case 2:
                        case 3:
                            c = 252;
                            break;
                        default:
                            c = 255;
                            break;
                    }
                } else if (i6 == 0 && i2 == 1) {
                    c = i4 < 63 ? '@' : (char) 247;
                } else {
                    c = 255;
                }
                if (c != 255) {
                    int i7 = 3;
                    for (int i8 = 0; i8 < i5 && i8 < i; i8++) {
                        if (this.T[i7] != this.S[i7]) {
                            c = 255;
                        } else {
                            i7++;
                        }
                    }
                }
                if (c == 0) {
                    this.s.h(i4);
                } else if (c == '@') {
                    this.s.h(i4 + 64);
                    c(i + 3, i + 4);
                } else if (c == 247) {
                    C0321h5 c0321h6 = this.s;
                    c0321h6.h(247);
                    c0321h6.k(i4);
                    c(i + 3, i + 4);
                } else if (c == 248) {
                    C0321h5 c0321h7 = this.s;
                    c0321h7.h(i6 + Opcodes.INVOKE_POLYMORPHIC_RANGE);
                    c0321h7.k(i4);
                } else if (c == 251) {
                    C0321h5 c0321h8 = this.s;
                    c0321h8.h(Opcodes.INVOKE_POLYMORPHIC_RANGE);
                    c0321h8.k(i4);
                } else if (c != 252) {
                    C0321h5 c0321h9 = this.s;
                    c0321h9.h(Config.RETURN_CODE_CANCEL);
                    c0321h9.k(i4);
                    c0321h9.k(i);
                    int i9 = i + 3;
                    c(3, i9);
                    this.s.k(i2);
                    c(i9, i2 + i9);
                } else {
                    C0321h5 c0321h10 = this.s;
                    c0321h10.h(i6 + Opcodes.INVOKE_POLYMORPHIC_RANGE);
                    c0321h10.k(i4);
                    c(i5 + 3, i + 3);
                }
            }
            this.r++;
        }
        this.S = this.T;
        this.T = null;
    }

    public final void f(int i, int i2, int i3) {
        int i4 = i2 + 3 + i3;
        int[] iArr = this.T;
        if (iArr == null || iArr.length < i4) {
            this.T = new int[i4];
        }
        int[] iArr2 = this.T;
        iArr2[0] = i;
        iArr2[1] = i2;
        iArr2[2] = i3;
    }

    public final void g(C0621pj c0621pj, C0621pj[] c0621pjArr) {
        C0621pj c0621pj2 = this.N;
        if (c0621pj2 != null) {
            int i = this.K;
            if (i == 4) {
                c0621pj2.j.b(171, 0, null, null);
                a(0, c0621pj);
                C0621pj c0621pjB = c0621pj.b();
                c0621pjB.a = (short) (c0621pjB.a | 2);
                for (C0621pj c0621pj3 : c0621pjArr) {
                    a(0, c0621pj3);
                    C0621pj c0621pjB2 = c0621pj3.b();
                    c0621pjB2.a = (short) (c0621pjB2.a | 2);
                }
            } else if (i == 1) {
                int i2 = this.O - 1;
                this.O = i2;
                a(i2, c0621pj);
                for (C0621pj c0621pj4 : c0621pjArr) {
                    a(this.O, c0621pj4);
                }
            }
            b();
        }
    }

    @Override // defpackage.Ul
    public final void visitAnnotableParameterCount(int i, boolean z) {
        if (z) {
            this.A = i;
        } else {
            this.C = i;
        }
    }

    @Override // defpackage.Ul
    public final A1 visitAnnotation(String str, boolean z) {
        Tu tu = this.a;
        if (z) {
            B1 b1H = B1.h(tu, str, this.y);
            this.y = b1H;
            return b1H;
        }
        B1 b1H2 = B1.h(tu, str, this.z);
        this.z = b1H2;
        return b1H2;
    }

    @Override // defpackage.Ul
    public final A1 visitAnnotationDefault() {
        C0321h5 c0321h5 = new C0321h5();
        this.G = c0321h5;
        return new B1(this.a, false, c0321h5, null);
    }

    @Override // defpackage.Ul
    public final void visitAttribute(C0964z3 c0964z3) {
        c0964z3.getClass();
        c0964z3.c = this.J;
        this.J = c0964z3;
    }

    @Override // defpackage.Ul
    public final void visitFieldInsn(int i, String str, String str2, String str3) {
        int i2;
        int i3;
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        Tu tu = this.a;
        Tu.a aVarF = tu.f(9, str, str2, str3);
        c0321h5.f(i, aVarF.a);
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i4 = this.K;
            if (i4 == 4 || i4 == 3) {
                c0621pj.j.b(i, 0, aVarF, tu);
                return;
            }
            char cCharAt = str3.charAt(0);
            int i5 = -2;
            switch (i) {
                case 178:
                    i2 = this.O + ((cCharAt == 'D' || cCharAt == 'J') ? 2 : 1);
                    break;
                case 179:
                    i3 = this.O;
                    if (cCharAt != 'D' && cCharAt != 'J') {
                        i5 = -1;
                    }
                    i2 = i3 + i5;
                    break;
                case 180:
                    i2 = this.O + ((cCharAt == 'D' || cCharAt == 'J') ? 1 : 0);
                    break;
                default:
                    i3 = this.O;
                    if (cCharAt == 'D' || cCharAt == 'J') {
                        i5 = -3;
                    }
                    i2 = i3 + i5;
                    break;
            }
            if (i2 > this.P) {
                this.P = i2;
            }
            this.O = i2;
        }
    }

    @Override // defpackage.Ul
    public final void visitFrame(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        int i4;
        int i5;
        int i6 = this.K;
        if (i6 == 4) {
            return;
        }
        int i7 = this.b;
        String str = this.f;
        Tu tu = this.a;
        if (i6 == 3) {
            C0621pj c0621pj = this.N;
            If r15 = c0621pj.j;
            if (r15 == null) {
                C0070ab c0070ab = new C0070ab(c0621pj);
                c0621pj.j = c0070ab;
                c0070ab.o(tu, i7, str, i2);
                this.N.j.a(this);
            } else {
                if (i == -1) {
                    int i8 = 0;
                    for (int i9 = 0; i9 < i2; i9++) {
                        int i10 = i8 + 1;
                        r15.b[i8] = If.c(tu, objArr[i9]);
                        Object obj = objArr[i9];
                        if (obj == 4 || obj == 3) {
                            i8 += 2;
                            r15.b[i10] = 4194304;
                        } else {
                            i8 = i10;
                        }
                    }
                    while (true) {
                        int[] iArr = r15.b;
                        if (i8 >= iArr.length) {
                            break;
                        }
                        iArr[i8] = 4194304;
                        i8++;
                    }
                    int i11 = 0;
                    for (int i12 = 0; i12 < i3; i12++) {
                        Object obj2 = objArr2[i12];
                        if (obj2 == 4 || obj2 == 3) {
                            i11++;
                        }
                    }
                    r15.c = new int[i3 + i11];
                    int i13 = 0;
                    for (int i14 = 0; i14 < i3; i14++) {
                        int i15 = i13 + 1;
                        r15.c[i13] = If.c(tu, objArr2[i14]);
                        Object obj3 = objArr2[i14];
                        if (obj3 == 4 || obj3 == 3) {
                            i13 += 2;
                            r15.c[i15] = 4194304;
                        } else {
                            i13 = i15;
                        }
                    }
                    r15.g = (short) 0;
                    r15.h = 0;
                }
                this.N.j.a(this);
            }
        } else {
            C0321h5 c0321h5 = this.i;
            if (i == -1) {
                if (this.S == null) {
                    int iB = Kw.b(str) >> 2;
                    If r4 = new If(new C0621pj());
                    r4.o(tu, i7, str, iB);
                    r4.a(this);
                }
                this.Q = i2;
                f(c0321h5.a, i2, i3);
                int i16 = 0;
                int i17 = 3;
                while (i16 < i2) {
                    this.T[i17] = If.c(tu, objArr[i16]);
                    i16++;
                    i17++;
                }
                int i18 = 0;
                while (i18 < i3) {
                    this.T[i17] = If.c(tu, objArr2[i18]);
                    i18++;
                    i17++;
                }
                e();
            } else {
                if (tu.c < 50) {
                    throw new IllegalArgumentException("Class versions V1_5 or less must use F_NEW frames.");
                }
                if (this.s == null) {
                    this.s = new C0321h5();
                    i5 = c0321h5.a;
                    i4 = 1;
                } else {
                    i4 = 1;
                    i5 = (c0321h5.a - this.R) - 1;
                    if (i5 < 0) {
                        if (i != 3) {
                            throw new IllegalStateException();
                        }
                        return;
                    }
                }
                if (i == 0) {
                    this.Q = i2;
                    C0321h5 c0321h6 = this.s;
                    c0321h6.h(Config.RETURN_CODE_CANCEL);
                    c0321h6.k(i5);
                    c0321h6.k(i2);
                    for (int i19 = 0; i19 < i2; i19++) {
                        d(objArr[i19]);
                    }
                    this.s.k(i3);
                    for (int i20 = 0; i20 < i3; i20++) {
                        d(objArr2[i20]);
                    }
                } else if (i == i4) {
                    this.Q += i2;
                    C0321h5 c0321h7 = this.s;
                    c0321h7.h(i2 + Opcodes.INVOKE_POLYMORPHIC_RANGE);
                    c0321h7.k(i5);
                    for (int i21 = 0; i21 < i2; i21++) {
                        d(objArr[i21]);
                    }
                } else if (i == 2) {
                    this.Q -= i2;
                    C0321h5 c0321h8 = this.s;
                    c0321h8.h(Opcodes.INVOKE_POLYMORPHIC_RANGE - i2);
                    c0321h8.k(i5);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalArgumentException();
                    }
                    if (i5 < 64) {
                        this.s.h(i5 + 64);
                    } else {
                        C0321h5 c0321h9 = this.s;
                        c0321h9.h(247);
                        c0321h9.k(i5);
                    }
                    d(objArr2[0]);
                } else if (i5 < 64) {
                    this.s.h(i5);
                } else {
                    C0321h5 c0321h10 = this.s;
                    c0321h10.h(Opcodes.INVOKE_POLYMORPHIC_RANGE);
                    c0321h10.k(i5);
                }
                this.R = c0321h5.a;
                this.r++;
            }
        }
        if (i6 == 2) {
            this.O = i3;
            for (int i22 = 0; i22 < i3; i22++) {
                Object obj4 = objArr2[i22];
                if (obj4 == 4 || obj4 == 3) {
                    this.O++;
                }
            }
            int i23 = this.O;
            if (i23 > this.P) {
                this.P = i23;
            }
        }
        this.g = Math.max(this.g, i3);
        this.h = Math.max(this.h, this.Q);
    }

    @Override // defpackage.Ul
    public final void visitIincInsn(int i, int i2) {
        int i3;
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        if (i > 255 || i2 > 127 || i2 < -128) {
            c0321h5.h(196);
            c0321h5.f(132, i);
            c0321h5.k(i2);
        } else {
            c0321h5.h(132);
            c0321h5.d(i, i2);
        }
        C0621pj c0621pj = this.N;
        int i4 = this.K;
        if (c0621pj != null && (i4 == 4 || i4 == 3)) {
            c0621pj.j.b(132, i, null, null);
        }
        if (i4 == 0 || (i3 = i + 1) <= this.h) {
            return;
        }
        this.h = i3;
    }

    @Override // defpackage.Ul
    public final void visitInsn(int i) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        c0321h5.h(i);
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i2 = this.K;
            if (i2 == 4 || i2 == 3) {
                c0621pj.j.b(i, 0, null, null);
            } else {
                int i3 = this.O + Z[i];
                if (i3 > this.P) {
                    this.P = i3;
                }
                this.O = i3;
            }
            if ((i < 172 || i > 177) && i != 191) {
                return;
            }
            b();
        }
    }

    @Override // defpackage.Ul
    public final A1 visitInsnAnnotation(int i, Mw mw, String str, boolean z) {
        Tu tu = this.a;
        if (z) {
            B1 b1G = B1.g(tu, (i & (-16776961)) | (this.W << 8), mw, str, this.t);
            this.t = b1G;
            return b1G;
        }
        B1 b1G2 = B1.g(tu, (i & (-16776961)) | (this.W << 8), mw, str, this.u);
        this.u = b1G2;
        return b1G2;
    }

    @Override // defpackage.Ul
    public final void visitIntInsn(int i, int i2) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        if (i == 17) {
            c0321h5.f(i, i2);
        } else {
            c0321h5.d(i, i2);
        }
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i3 = this.K;
            if (i3 == 4 || i3 == 3) {
                c0621pj.j.b(i, i2, null, null);
            } else if (i != 188) {
                int i4 = this.O + 1;
                if (i4 > this.P) {
                    this.P = i4;
                }
                this.O = i4;
            }
        }
    }

    @Override // defpackage.Ul
    public final void visitInvokeDynamicInsn(String str, String str2, Dg dg, Object... objArr) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        Tu tu = this.a;
        Tu.a aVarC = tu.c(str, 18, tu.a(dg, objArr).a, str2);
        c0321h5.f(186, aVarC.a);
        c0321h5.k(0);
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i = this.K;
            if (i == 4 || i == 3) {
                c0621pj.j.b(186, 0, aVarC, tu);
                return;
            }
            if (aVarC.g == 0) {
                aVarC.g = Kw.b(aVarC.e);
            }
            int i2 = aVarC.g;
            int i3 = this.O + ((i2 & 3) - (i2 >> 2)) + 1;
            if (i3 > this.P) {
                this.P = i3;
            }
            this.O = i3;
        }
    }

    @Override // defpackage.Ul
    public final void visitJumpInsn(int i, C0621pj c0621pj) {
        boolean z;
        C0321h5 c0321h5 = this.i;
        int i2 = c0321h5.a;
        this.W = i2;
        int i3 = i >= 200 ? i - 33 : i;
        if ((c0621pj.a & 4) == 0 || c0621pj.d - i2 >= -32768) {
            if (i3 != i) {
                c0321h5.h(i);
                c0621pj.d(c0321h5, c0321h5.a - 1, true);
            } else {
                c0321h5.h(i3);
                c0621pj.d(c0321h5, c0321h5.a - 1, false);
            }
            z = false;
        } else {
            if (i3 == 167) {
                c0321h5.h(200);
            } else {
                if (i3 == 168) {
                    c0321h5.h(201);
                } else {
                    c0321h5.h(i3 >= 198 ? i3 ^ 1 : ((i3 + 1) ^ 1) - 1);
                    c0321h5.k(8);
                    c0321h5.h(Opcodes.REM_INT_LIT8);
                    this.V = true;
                    z = true;
                }
                c0621pj.d(c0321h5, c0321h5.a - 1, true);
            }
            z = false;
            c0621pj.d(c0321h5, c0321h5.a - 1, true);
        }
        C0621pj c0621pj2 = this.N;
        if (c0621pj2 != null) {
            C0621pj c0621pj3 = null;
            int i4 = this.K;
            if (i4 == 4) {
                c0621pj2.j.b(i3, 0, null, null);
                C0621pj c0621pjB = c0621pj.b();
                c0621pjB.a = (short) (c0621pjB.a | 2);
                a(0, c0621pj);
                if (i3 != 167) {
                    c0621pj3 = new C0621pj();
                }
            } else if (i4 == 3) {
                c0621pj2.j.b(i3, 0, null, null);
            } else {
                int[] iArr = Z;
                if (i4 == 2) {
                    this.O += iArr[i3];
                } else if (i3 == 168) {
                    short s = c0621pj.a;
                    if ((s & 32) == 0) {
                        c0621pj.a = (short) (s | 32);
                        this.U = true;
                    }
                    c0621pj2.a = (short) (c0621pj2.a | 16);
                    a(this.O + 1, c0621pj);
                    c0621pj3 = new C0621pj();
                } else {
                    int i5 = this.O + iArr[i3];
                    this.O = i5;
                    a(i5, c0621pj);
                }
            }
            if (c0621pj3 != null) {
                if (z) {
                    c0621pj3.a = (short) (c0621pj3.a | 2);
                }
                visitLabel(c0621pj3);
            }
            if (i3 == 167) {
                b();
            }
        }
    }

    @Override // defpackage.Ul
    public final void visitLabel(C0621pj c0621pj) {
        boolean z = this.V;
        C0321h5 c0321h5 = this.i;
        this.V = z | c0621pj.e((byte[]) c0321h5.b, this.s, c0321h5.a);
        short s = c0621pj.a;
        if ((s & 1) != 0) {
            return;
        }
        int i = this.K;
        if (i == 4) {
            C0621pj c0621pj2 = this.N;
            if (c0621pj2 != null) {
                if (c0621pj.d == c0621pj2.d) {
                    c0621pj2.a = (short) ((s & 2) | c0621pj2.a);
                    c0621pj.j = c0621pj2.j;
                    return;
                }
                a(0, c0621pj);
            }
            C0621pj c0621pj3 = this.M;
            if (c0621pj3 != null) {
                if (c0621pj.d == c0621pj3.d) {
                    c0621pj3.a = (short) (c0621pj3.a | (c0621pj.a & 2));
                    c0621pj.j = c0621pj3.j;
                    this.N = c0621pj3;
                    return;
                }
                c0621pj3.k = c0621pj;
            }
            this.M = c0621pj;
            this.N = c0621pj;
            c0621pj.j = new If(c0621pj);
            return;
        }
        if (i == 3) {
            C0621pj c0621pj4 = this.N;
            if (c0621pj4 == null) {
                this.N = c0621pj;
                return;
            } else {
                c0621pj4.j.a = c0621pj;
                return;
            }
        }
        if (i != 1) {
            if (i == 2 && this.N == null) {
                this.N = c0621pj;
                return;
            }
            return;
        }
        C0621pj c0621pj5 = this.N;
        if (c0621pj5 != null) {
            c0621pj5.h = (short) this.P;
            a(this.O, c0621pj);
        }
        this.N = c0621pj;
        this.O = 0;
        this.P = 0;
        C0621pj c0621pj6 = this.M;
        if (c0621pj6 != null) {
            c0621pj6.k = c0621pj;
        }
        this.M = c0621pj;
    }

    @Override // defpackage.Ul
    public final void visitLdcInsn(Object obj) {
        char cCharAt;
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        Tu tu = this.a;
        Tu.a aVarB = tu.b(obj);
        int i = aVarB.b;
        boolean z = i == 5 || i == 6 || (i == 17 && ((cCharAt = aVarB.e.charAt(0)) == 'J' || cCharAt == 'D'));
        int i2 = aVarB.a;
        if (z) {
            c0321h5.f(20, i2);
        } else if (i2 >= 256) {
            c0321h5.f(19, i2);
        } else {
            c0321h5.d(18, i2);
        }
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i3 = this.K;
            if (i3 == 4 || i3 == 3) {
                c0621pj.j.b(18, 0, aVarB, tu);
                return;
            }
            int i4 = this.O + (z ? 2 : 1);
            if (i4 > this.P) {
                this.P = i4;
            }
            this.O = i4;
        }
    }

    @Override // defpackage.Ul
    public final void visitLineNumber(int i, C0621pj c0621pj) {
        if (this.m == null) {
            this.m = new C0321h5();
        }
        this.l++;
        this.m.k(c0621pj.d);
        this.m.k(i);
    }

    @Override // defpackage.Ul
    public final void visitLocalVariable(String str, String str2, String str3, C0621pj c0621pj, C0621pj c0621pj2, int i) {
        Tu tu = this.a;
        if (str3 != null) {
            if (this.q == null) {
                this.q = new C0321h5();
            }
            this.p++;
            C0321h5 c0321h5 = this.q;
            c0321h5.k(c0621pj.d);
            c0321h5.k(c0621pj2.d - c0621pj.d);
            c0321h5.k(tu.i(str));
            c0321h5.k(tu.i(str3));
            c0321h5.k(i);
        }
        if (this.o == null) {
            this.o = new C0321h5();
        }
        this.n++;
        C0321h5 c0321h6 = this.o;
        c0321h6.k(c0621pj.d);
        c0321h6.k(c0621pj2.d - c0621pj.d);
        c0321h6.k(tu.i(str));
        c0321h6.k(tu.i(str2));
        c0321h6.k(i);
        if (this.K != 0) {
            char cCharAt = str2.charAt(0);
            int i2 = i + ((cCharAt == 'J' || cCharAt == 'D') ? 2 : 1);
            if (i2 > this.h) {
                this.h = i2;
            }
        }
    }

    @Override // defpackage.Ul
    public final A1 visitLocalVariableAnnotation(int i, Mw mw, C0621pj[] c0621pjArr, C0621pj[] c0621pjArr2, int[] iArr, String str, boolean z) {
        C0321h5 c0321h5 = new C0321h5();
        c0321h5.h(i >>> 24);
        c0321h5.k(c0621pjArr.length);
        for (int i2 = 0; i2 < c0621pjArr.length; i2++) {
            c0321h5.k(c0621pjArr[i2].d);
            c0321h5.k(c0621pjArr2[i2].d - c0621pjArr[i2].d);
            c0321h5.k(iArr[i2]);
        }
        if (mw == null) {
            c0321h5.h(0);
        } else {
            byte[] bArr = mw.a;
            int i3 = mw.b;
            c0321h5.i(i3, (bArr[i3] * 2) + 1, bArr);
        }
        Tu tu = this.a;
        c0321h5.k(tu.i(str));
        c0321h5.k(0);
        if (z) {
            B1 b1 = new B1(tu, true, c0321h5, this.t);
            this.t = b1;
            return b1;
        }
        B1 b2 = new B1(tu, true, c0321h5, this.u);
        this.u = b2;
        return b2;
    }

    @Override // defpackage.Ul
    public final void visitLookupSwitchInsn(C0621pj c0621pj, int[] iArr, C0621pj[] c0621pjArr) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        c0321h5.h(171);
        c0321h5.i(0, (4 - (c0321h5.a % 4)) % 4, null);
        c0621pj.d(c0321h5, this.W, true);
        c0321h5.j(c0621pjArr.length);
        for (int i = 0; i < c0621pjArr.length; i++) {
            c0321h5.j(iArr[i]);
            c0621pjArr[i].d(c0321h5, this.W, true);
        }
        g(c0621pj, c0621pjArr);
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.Ul
    public final void visitMaxs(int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Vl.visitMaxs(int, int):void");
    }

    @Override // defpackage.Ul
    public final void visitMethodInsn(int i, String str, String str2, String str3, boolean z) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        Tu tu = this.a;
        tu.getClass();
        Tu.a aVarF = tu.f(z ? 11 : 10, str, str2, str3);
        String str4 = aVarF.e;
        int i2 = aVarF.a;
        if (i == 185) {
            c0321h5.f(185, i2);
            if (aVarF.g == 0) {
                aVarF.g = Kw.b(str4);
            }
            c0321h5.d(aVarF.g >> 2, 0);
        } else {
            c0321h5.f(i, i2);
        }
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i3 = this.K;
            if (i3 == 4 || i3 == 3) {
                c0621pj.j.b(i, 0, aVarF, tu);
                return;
            }
            if (aVarF.g == 0) {
                aVarF.g = Kw.b(str4);
            }
            int i4 = aVarF.g;
            int i5 = (i4 & 3) - (i4 >> 2);
            int i6 = i == 184 ? this.O + i5 + 1 : this.O + i5;
            if (i6 > this.P) {
                this.P = i6;
            }
            this.O = i6;
        }
    }

    @Override // defpackage.Ul
    public final void visitMultiANewArrayInsn(String str, int i) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        Tu tu = this.a;
        Tu.a aVarJ = tu.j(7, str);
        c0321h5.f(197, aVarJ.a);
        c0321h5.h(i);
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i2 = this.K;
            if (i2 == 4 || i2 == 3) {
                c0621pj.j.b(197, i, aVarJ, tu);
            } else {
                this.O = (1 - i) + this.O;
            }
        }
    }

    @Override // defpackage.Ul
    public final void visitParameter(String str, int i) {
        if (this.I == null) {
            this.I = new C0321h5();
        }
        this.H++;
        C0321h5 c0321h5 = this.I;
        c0321h5.k(str == null ? 0 : this.a.i(str));
        c0321h5.k(i);
    }

    @Override // defpackage.Ul
    public final A1 visitParameterAnnotation(int i, String str, boolean z) {
        Tu tu = this.a;
        String str2 = this.f;
        if (z) {
            if (this.B == null) {
                this.B = new B1[Kw.a(str2)];
            }
            B1[] b1Arr = this.B;
            B1 b1H = B1.h(tu, str, b1Arr[i]);
            b1Arr[i] = b1H;
            return b1H;
        }
        if (this.D == null) {
            this.D = new B1[Kw.a(str2)];
        }
        B1[] b1Arr2 = this.D;
        B1 b1H2 = B1.h(tu, str, b1Arr2[i]);
        b1Arr2[i] = b1H2;
        return b1H2;
    }

    @Override // defpackage.Ul
    public final void visitTableSwitchInsn(int i, int i2, C0621pj c0621pj, C0621pj... c0621pjArr) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        c0321h5.h(170);
        c0321h5.i(0, (4 - (c0321h5.a % 4)) % 4, null);
        c0621pj.d(c0321h5, this.W, true);
        c0321h5.j(i);
        c0321h5.j(i2);
        for (C0621pj c0621pj2 : c0621pjArr) {
            c0621pj2.d(c0321h5, this.W, true);
        }
        g(c0621pj, c0621pjArr);
    }

    @Override // defpackage.Ul
    public final A1 visitTryCatchAnnotation(int i, Mw mw, String str, boolean z) {
        Tu tu = this.a;
        if (z) {
            B1 b1G = B1.g(tu, i, mw, str, this.t);
            this.t = b1G;
            return b1G;
        }
        B1 b1G2 = B1.g(tu, i, mw, str, this.u);
        this.u = b1G2;
        return b1G2;
    }

    @Override // defpackage.Ul
    public final void visitTryCatchBlock(C0621pj c0621pj, C0621pj c0621pj2, C0621pj c0621pj3, String str) {
        Eg eg = new Eg(c0621pj, c0621pj2, c0621pj3, str != null ? this.a.j(7, str).a : 0, str);
        if (this.j == null) {
            this.j = eg;
        } else {
            this.k.f = eg;
        }
        this.k = eg;
    }

    @Override // defpackage.Ul
    public final A1 visitTypeAnnotation(int i, Mw mw, String str, boolean z) {
        Tu tu = this.a;
        if (z) {
            B1 b1G = B1.g(tu, i, mw, str, this.E);
            this.E = b1G;
            return b1G;
        }
        B1 b1G2 = B1.g(tu, i, mw, str, this.F);
        this.F = b1G2;
        return b1G2;
    }

    @Override // defpackage.Ul
    public final void visitTypeInsn(int i, String str) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        Tu tu = this.a;
        Tu.a aVarJ = tu.j(7, str);
        c0321h5.f(i, aVarJ.a);
        C0621pj c0621pj = this.N;
        if (c0621pj != null) {
            int i2 = this.K;
            if (i2 == 4 || i2 == 3) {
                c0621pj.j.b(i, this.W, aVarJ, tu);
            } else if (i == 187) {
                int i3 = this.O + 1;
                if (i3 > this.P) {
                    this.P = i3;
                }
                this.O = i3;
            }
        }
    }

    @Override // defpackage.Ul
    public final void visitVarInsn(int i, int i2) {
        C0321h5 c0321h5 = this.i;
        this.W = c0321h5.a;
        if (i2 < 4 && i != 169) {
            c0321h5.h((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        } else if (i2 >= 256) {
            c0321h5.h(196);
            c0321h5.f(i, i2);
        } else {
            c0321h5.d(i, i2);
        }
        C0621pj c0621pj = this.N;
        int i3 = this.K;
        if (c0621pj != null) {
            if (i3 == 4 || i3 == 3) {
                c0621pj.j.b(i, i2, null, null);
            } else if (i == 169) {
                c0621pj.a = (short) (c0621pj.a | 64);
                c0621pj.g = (short) this.O;
                b();
            } else {
                int i4 = this.O + Z[i];
                if (i4 > this.P) {
                    this.P = i4;
                }
                this.O = i4;
            }
        }
        if (i3 != 0) {
            int i5 = (i == 22 || i == 24 || i == 55 || i == 57) ? i2 + 2 : i2 + 1;
            if (i5 > this.h) {
                this.h = i5;
            }
        }
        if (i < 54 || i3 != 4 || this.j == null) {
            return;
        }
        visitLabel(new C0621pj());
    }

    @Override // defpackage.Ul
    public final void visitCode() {
    }

    @Override // defpackage.Ul
    public final void visitEnd() {
    }
}
