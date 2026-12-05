package defpackage;

import com.android.dx.cf.attrib.AttRuntimeInvisibleAnnotations;
import com.android.dx.cf.attrib.AttRuntimeVisibleAnnotations;

/* JADX INFO: compiled from: AnnotationWriter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class B1 extends A1 {
    public final Tu a;
    public final boolean b;
    public final C0321h5 c;
    public final int d;
    public int e;
    public final B1 f;
    public final B1 g;

    public B1(Tu tu, boolean z, C0321h5 c0321h5, B1 b1) {
        this.a = tu;
        this.b = z;
        this.c = c0321h5;
        int i = c0321h5.a;
        this.d = i == 0 ? -1 : i - 2;
        this.f = b1;
        if (b1 != null) {
            b1.g = this;
        }
    }

    public static int d(B1 b1, B1 b2, B1 b3, B1 b4) {
        int iE = b1 != null ? b1.e(AttRuntimeVisibleAnnotations.ATTRIBUTE_NAME) : 0;
        if (b2 != null) {
            iE += b2.e(AttRuntimeInvisibleAnnotations.ATTRIBUTE_NAME);
        }
        if (b3 != null) {
            iE += b3.e("RuntimeVisibleTypeAnnotations");
        }
        return b4 != null ? iE + b4.e("RuntimeInvisibleTypeAnnotations") : iE;
    }

    public static int f(String str, B1[] b1Arr, int i) {
        int iE = (i * 2) + 7;
        for (int i2 = 0; i2 < i; i2++) {
            B1 b1 = b1Arr[i2];
            iE += b1 == null ? 0 : b1.e(str) - 8;
        }
        return iE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public static B1 g(Tu tu, int i, Mw mw, String str, B1 b1) {
        C0321h5 c0321h5 = new C0321h5();
        int i2 = i >>> 24;
        if (i2 != 0 && i2 != 1) {
            switch (i2) {
                case 16:
                case 17:
                case 18:
                case 23:
                    c0321h5.f(i2, (i & 16776960) >> 8);
                    break;
                case 19:
                case 20:
                case 21:
                    c0321h5.h(i2);
                    break;
                case 22:
                    c0321h5.k(i >>> 16);
                    break;
                default:
                    switch (i2) {
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                            c0321h5.f(i2, (i & 16776960) >> 8);
                            break;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            c0321h5.j(i);
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                    break;
            }
        } else {
            c0321h5.k(i >>> 16);
        }
        if (mw == null) {
            c0321h5.h(0);
        } else {
            byte[] bArr = mw.a;
            int i3 = mw.b;
            c0321h5.i(i3, (bArr[i3] * 2) + 1, bArr);
        }
        c0321h5.k(tu.i(str));
        c0321h5.k(0);
        return new B1(tu, true, c0321h5, b1);
    }

    public static B1 h(Tu tu, String str, B1 b1) {
        C0321h5 c0321h5 = new C0321h5();
        c0321h5.k(tu.i(str));
        c0321h5.k(0);
        return new B1(tu, true, c0321h5, b1);
    }

    public static void j(Tu tu, B1 b1, B1 b2, B1 b3, B1 b4, C0321h5 c0321h5) {
        if (b1 != null) {
            b1.i(tu.i(AttRuntimeVisibleAnnotations.ATTRIBUTE_NAME), c0321h5);
        }
        if (b2 != null) {
            b2.i(tu.i(AttRuntimeInvisibleAnnotations.ATTRIBUTE_NAME), c0321h5);
        }
        if (b3 != null) {
            b3.i(tu.i("RuntimeVisibleTypeAnnotations"), c0321h5);
        }
        if (b4 != null) {
            b4.i(tu.i("RuntimeInvisibleTypeAnnotations"), c0321h5);
        }
    }

    public static void k(int i, B1[] b1Arr, int i2, C0321h5 c0321h5) {
        int iE = (i2 * 2) + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            B1 b1 = b1Arr[i3];
            iE += b1 == null ? 0 : b1.e(null) - 8;
        }
        c0321h5.k(i);
        c0321h5.j(iE);
        c0321h5.h(i2);
        for (int i4 = 0; i4 < i2; i4++) {
            B1 b2 = null;
            int i5 = 0;
            for (B1 b3 = b1Arr[i4]; b3 != null; b3 = b3.f) {
                b3.c();
                i5++;
                b2 = b3;
            }
            c0321h5.k(i5);
            while (b2 != null) {
                C0321h5 c0321h6 = b2.c;
                c0321h5.i(0, c0321h6.a, (byte[]) c0321h6.b);
                b2 = b2.g;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.A1
    public final void a(String str, Object obj) {
        this.e++;
        boolean z = this.b;
        Tu tu = this.a;
        C0321h5 c0321h5 = this.c;
        if (z) {
            c0321h5.k(tu.i(str));
        }
        if (obj instanceof String) {
            c0321h5.f(115, tu.i((String) obj));
            return;
        }
        if (obj instanceof Byte) {
            c0321h5.f(66, tu.d(3, ((Byte) obj).byteValue()).a);
            return;
        }
        if (obj instanceof Boolean) {
            c0321h5.f(90, tu.d(3, ((Boolean) obj).booleanValue() ? 1 : 0).a);
            return;
        }
        if (obj instanceof Character) {
            c0321h5.f(67, tu.d(3, ((Character) obj).charValue()).a);
            return;
        }
        if (obj instanceof Short) {
            c0321h5.f(83, tu.d(3, ((Short) obj).shortValue()).a);
            return;
        }
        if (obj instanceof Kw) {
            c0321h5.f(99, tu.i(((Kw) obj).c()));
            return;
        }
        int i = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            c0321h5.f(91, bArr.length);
            int length = bArr.length;
            while (i < length) {
                c0321h5.f(66, tu.d(3, bArr[i]).a);
                i++;
            }
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            c0321h5.f(91, zArr.length);
            int length2 = zArr.length;
            while (i < length2) {
                c0321h5.f(90, tu.d(3, zArr[i] ? 1 : 0).a);
                i++;
            }
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            c0321h5.f(91, sArr.length);
            int length3 = sArr.length;
            while (i < length3) {
                c0321h5.f(83, tu.d(3, sArr[i]).a);
                i++;
            }
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            c0321h5.f(91, cArr.length);
            int length4 = cArr.length;
            while (i < length4) {
                c0321h5.f(67, tu.d(3, cArr[i]).a);
                i++;
            }
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            c0321h5.f(91, iArr.length);
            int length5 = iArr.length;
            while (i < length5) {
                c0321h5.f(73, tu.d(3, iArr[i]).a);
                i++;
            }
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            c0321h5.f(91, jArr.length);
            int length6 = jArr.length;
            while (i < length6) {
                c0321h5.f(74, tu.e(5, jArr[i]).a);
                i++;
            }
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            c0321h5.f(91, fArr.length);
            int length7 = fArr.length;
            while (i < length7) {
                float f = fArr[i];
                tu.getClass();
                c0321h5.f(70, tu.d(4, Float.floatToRawIntBits(f)).a);
                i++;
            }
            return;
        }
        if (!(obj instanceof double[])) {
            Tu.a aVarB = tu.b(obj);
            c0321h5.f(".s.IFJDCS".charAt(aVarB.b), aVarB.a);
            return;
        }
        double[] dArr = (double[]) obj;
        c0321h5.f(91, dArr.length);
        int length8 = dArr.length;
        while (i < length8) {
            double d = dArr[i];
            tu.getClass();
            c0321h5.f(68, tu.e(6, Double.doubleToRawLongBits(d)).a);
            i++;
        }
    }

    @Override // defpackage.A1
    public final B1 b(String str) {
        this.e++;
        boolean z = this.b;
        Tu tu = this.a;
        C0321h5 c0321h5 = this.c;
        if (z) {
            c0321h5.k(tu.i(str));
        }
        c0321h5.f(91, 0);
        return new B1(tu, false, c0321h5, null);
    }

    @Override // defpackage.A1
    public final void c() {
        int i = this.d;
        if (i != -1) {
            byte[] bArr = (byte[]) this.c.b;
            int i2 = this.e;
            bArr[i] = (byte) (i2 >>> 8);
            bArr[i + 1] = (byte) i2;
        }
    }

    public final int e(String str) {
        if (str != null) {
            this.a.i(str);
        }
        int i = 8;
        for (B1 b1 = this; b1 != null; b1 = b1.f) {
            i += b1.c.a;
        }
        return i;
    }

    public final void i(int i, C0321h5 c0321h5) {
        int i2 = 2;
        int i3 = 0;
        B1 b1 = null;
        for (B1 b2 = this; b2 != null; b2 = b2.f) {
            b2.c();
            i2 += b2.c.a;
            i3++;
            b1 = b2;
        }
        c0321h5.k(i);
        c0321h5.j(i2);
        c0321h5.k(i3);
        while (b1 != null) {
            C0321h5 c0321h6 = b1.c;
            c0321h5.i(0, c0321h6.a, (byte[]) c0321h6.b);
            b1 = b1.g;
        }
    }
}
