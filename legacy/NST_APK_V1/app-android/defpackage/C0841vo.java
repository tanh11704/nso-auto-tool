package defpackage;

import android.graphics.Path;
import android.util.Log;
import com.android.dx.cf.code.ByteOps;
import java.util.ArrayList;

/* JADX INFO: renamed from: vo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0841vo {
    public static boolean a(a[] aVarArr, a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i = 0; i < aVarArr.length; i++) {
            a aVar = aVarArr[i];
            char c = aVar.a;
            a aVar2 = aVarArr2[i];
            if (c != aVar2.a || aVar.b.length != aVar2.b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(int i, float[] fArr) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[Catch: NumberFormatException -> 0x00b1, TryCatch #0 {NumberFormatException -> 0x00b1, blocks: (B:26:0x005b, B:29:0x006f, B:31:0x0075, B:35:0x0081, B:48:0x009d, B:50:0x00a3, B:56:0x00b8, B:57:0x00bb), top: B:71:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[Catch: NumberFormatException -> 0x00b1, TryCatch #0 {NumberFormatException -> 0x00b1, blocks: (B:26:0x005b, B:29:0x006f, B:31:0x0075, B:35:0x0081, B:48:0x009d, B:50:0x00a3, B:56:0x00b8, B:57:0x00bb), top: B:71:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00de A[SYNTHETIC] */
    public static a[] c(String str) {
        String strTrim;
        int i;
        float[] fArrB;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i3 < str.length()) {
            while (i3 < str.length()) {
                char cCharAt = str.charAt(i3);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i4, i3).trim();
                        if (strTrim.length() <= 0) {
                            if (strTrim.charAt(i2) != 'z' || strTrim.charAt(i2) == 'Z') {
                                i = 0;
                                fArrB = new float[0];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i5 = 1;
                                    int i6 = 0;
                                    while (i5 < length) {
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        boolean z4 = false;
                                        for (int i7 = i5; i7 < strTrim.length(); i7++) {
                                            char cCharAt2 = strTrim.charAt(i7);
                                            if (cCharAt2 == ' ') {
                                                z = false;
                                                z3 = true;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        z = false;
                                                        z3 = true;
                                                        break;
                                                    case '-':
                                                        if (i7 == i5 || z) {
                                                            z = false;
                                                        } else {
                                                            z = false;
                                                            z3 = true;
                                                            z4 = true;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (z2) {
                                                            z = false;
                                                            z3 = true;
                                                            z4 = true;
                                                        } else {
                                                            z = false;
                                                            z2 = true;
                                                        }
                                                        break;
                                                    default:
                                                        z = false;
                                                        break;
                                                }
                                            } else {
                                                z = true;
                                            }
                                            if (z3) {
                                                if (i5 < i7) {
                                                    fArr[i6] = Float.parseFloat(strTrim.substring(i5, i7));
                                                    i6++;
                                                }
                                                if (z4) {
                                                    i5 = i7;
                                                } else {
                                                    i5 = i7 + 1;
                                                }
                                            }
                                        }
                                        if (i5 < i7) {
                                            fArr[i6] = Float.parseFloat(strTrim.substring(i5, i7));
                                            i6++;
                                        }
                                        if (z4) {
                                            i5 = i7;
                                        } else {
                                            i5 = i7 + 1;
                                        }
                                    }
                                    fArrB = b(i6, fArr);
                                    i = 0;
                                } catch (NumberFormatException e) {
                                    throw new RuntimeException(V0.r("error in parsing \"", strTrim, "\""), e);
                                }
                            }
                            arrayList.add(new a(strTrim.charAt(i), fArrB));
                        }
                        i4 = i3;
                        i2 = 0;
                        i3++;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i3++;
            }
            strTrim = str.substring(i4, i3).trim();
            if (strTrim.length() <= 0) {
                if (strTrim.charAt(i2) != 'z') {
                    i = 0;
                    fArrB = new float[0];
                } else {
                    i = 0;
                    fArrB = new float[0];
                }
                arrayList.add(new a(strTrim.charAt(i), fArrB));
            }
            i4 = i3;
            i2 = 0;
            i3++;
        }
        if (i3 - i4 == 1 && i4 < str.length()) {
            arrayList.add(new a(str.charAt(i4), new float[0]));
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] aVarArrC = c(str);
        if (aVarArrC == null) {
            return null;
        }
        try {
            a.b(aVarArrC, path);
            return path;
        } catch (RuntimeException e) {
            throw new RuntimeException(P5.l("Error in parsing ", str), e);
        }
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr2[i] = new a(aVarArr[i]);
        }
        return aVarArr2;
    }

    /* JADX INFO: renamed from: vo$a */
    /* JADX INFO: compiled from: PathParser.java */
    public static class a {
        public char a;
        public final float[] b;

        public a(char c, float[] fArr) {
            this.a = c;
            this.b = fArr;
        }

        public static void a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d3 = f;
            Double.isNaN(d3);
            double d4 = f2;
            Double.isNaN(d4);
            double d5 = (d4 * dSin) + (d3 * dCos);
            double d6 = d3;
            double d7 = f5;
            Double.isNaN(d7);
            double d8 = d5 / d7;
            double d9 = -f;
            Double.isNaN(d9);
            Double.isNaN(d4);
            double d10 = (d4 * dCos) + (d9 * dSin);
            double d11 = f6;
            Double.isNaN(d11);
            double d12 = d10 / d11;
            double d13 = d4;
            double d14 = f3;
            Double.isNaN(d14);
            double d15 = f4;
            Double.isNaN(d15);
            Double.isNaN(d7);
            double d16 = ((d15 * dSin) + (d14 * dCos)) / d7;
            double d17 = -f3;
            Double.isNaN(d17);
            Double.isNaN(d15);
            Double.isNaN(d11);
            double d18 = ((d15 * dCos) + (d17 * dSin)) / d11;
            double d19 = d8 - d16;
            double d20 = d12 - d18;
            double d21 = (d8 + d16) / 2.0d;
            double d22 = (d12 + d18) / 2.0d;
            double d23 = (d20 * d20) + (d19 * d19);
            if (d23 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d24 = (1.0d / d23) - 0.25d;
            if (d24 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d23);
                float fSqrt = (float) (Math.sqrt(d23) / 1.99999d);
                a(path, f, f2, f3, f4, f5 * fSqrt, f6 * fSqrt, f7, z, z2);
                return;
            }
            double dSqrt = Math.sqrt(d24);
            double d25 = d19 * dSqrt;
            double d26 = dSqrt * d20;
            if (z == z2) {
                d = d21 - d26;
                d2 = d22 + d25;
            } else {
                d = d21 + d26;
                d2 = d22 - d25;
            }
            double dAtan2 = Math.atan2(d12 - d2, d8 - d);
            double dAtan3 = Math.atan2(d18 - d2, d16 - d) - dAtan2;
            int i = 0;
            if (z2 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            Double.isNaN(d7);
            double d27 = d * d7;
            Double.isNaN(d11);
            double d28 = d2 * d11;
            double d29 = (d27 * dCos) - (d28 * dSin);
            double d30 = (d28 * dCos) + (d27 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            Double.isNaN(d7);
            double d31 = -d7;
            double d32 = d31 * dCos2;
            Double.isNaN(d11);
            double d33 = d11 * dSin2;
            double d34 = (d32 * dSin3) - (d33 * dCos3);
            double d35 = d31 * dSin2;
            Double.isNaN(d11);
            double d36 = d11 * dCos2;
            double d37 = (dCos3 * d36) + (dSin3 * d35);
            double d38 = iCeil;
            Double.isNaN(d38);
            double d39 = dAtan3 / d38;
            double d40 = dAtan2;
            while (i < iCeil) {
                double d41 = d40 + d39;
                double dSin4 = Math.sin(d41);
                double dCos4 = Math.cos(d41);
                Double.isNaN(d7);
                double d42 = d39;
                double d43 = (((d7 * dCos2) * dCos4) + d29) - (d33 * dSin4);
                Double.isNaN(d7);
                double d44 = d29;
                double d45 = (d36 * dSin4) + (d7 * dSin2 * dCos4) + d30;
                double d46 = (d32 * dSin4) - (d33 * dCos4);
                double d47 = (dCos4 * d36) + (dSin4 * d35);
                double d48 = d41 - d40;
                double dTan = Math.tan(d48 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d48)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d34 * dSqrt2) + d6), (float) ((d37 * dSqrt2) + d13), (float) (d43 - (dSqrt2 * d46)), (float) (d45 - (dSqrt2 * d47)), (float) d43, (float) d45);
                i++;
                d36 = d36;
                d35 = d35;
                iCeil = iCeil;
                dCos2 = dCos2;
                d40 = d41;
                d7 = d7;
                d37 = d47;
                d34 = d46;
                d6 = d43;
                d13 = d45;
                d39 = d42;
                d29 = d44;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i;
            int i2;
            float[] fArr;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float[] fArr2 = new float[6];
            char c = 'm';
            char c2 = 0;
            char c3 = 'm';
            int i3 = 0;
            while (i3 < aVarArr.length) {
                a aVar = aVarArr[i3];
                char c4 = aVar.a;
                float[] fArr3 = aVar.b;
                float f15 = fArr2[c2];
                float f16 = fArr2[1];
                float f17 = fArr2[2];
                float f18 = fArr2[3];
                float f19 = fArr2[4];
                float f20 = fArr2[5];
                switch (c4) {
                    case 'A':
                    case 'a':
                        i = 7;
                        break;
                    case 'C':
                    case 'c':
                        i = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        i = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i = 4;
                        break;
                    case 'Z':
                    case ByteOps.ISHR /* 122 */:
                        path.close();
                        path.moveTo(f19, f20);
                        f15 = f19;
                        f17 = f15;
                        f16 = f20;
                        f18 = f16;
                    default:
                        i = 2;
                        break;
                }
                float f21 = f19;
                float f22 = f20;
                float f23 = f15;
                float f24 = f16;
                int i4 = 0;
                while (i4 < fArr3.length) {
                    if (c4 != 'A') {
                        if (c4 != 'C') {
                            if (c4 == 'H') {
                                i2 = i4;
                                fArr = fArr3;
                                c4 = c4;
                                i3 = i3;
                                path.lineTo(fArr[i2], f24);
                                f23 = fArr[i2];
                            } else if (c4 == 'Q') {
                                i2 = i4;
                                fArr = fArr3;
                                int i5 = i2 + 1;
                                int i6 = i2 + 2;
                                int i7 = i2 + 3;
                                path.quadTo(fArr[i2], fArr[i5], fArr[i6], fArr[i7]);
                                f = fArr[i2];
                                f2 = fArr[i5];
                                f23 = fArr[i6];
                                f24 = fArr[i7];
                            } else if (c4 == 'V') {
                                i2 = i4;
                                fArr = fArr3;
                                c4 = c4;
                                i3 = i3;
                                path.lineTo(f23, fArr[i2]);
                                f24 = fArr[i2];
                            } else if (c4 != 'a') {
                                if (c4 != 'c') {
                                    if (c4 == 'h') {
                                        i2 = i4;
                                        path.rLineTo(fArr3[i2], 0.0f);
                                        f23 += fArr3[i2];
                                    } else if (c4 == 'q') {
                                        i2 = i4;
                                        float f25 = f24;
                                        float f26 = f23;
                                        int i8 = i2 + 1;
                                        int i9 = i2 + 2;
                                        int i10 = i2 + 3;
                                        path.rQuadTo(fArr3[i2], fArr3[i8], fArr3[i9], fArr3[i10]);
                                        float f27 = f26 + fArr3[i2];
                                        float f28 = fArr3[i8] + f25;
                                        float f29 = f26 + fArr3[i9];
                                        f24 = f25 + fArr3[i10];
                                        f18 = f28;
                                        f17 = f27;
                                        fArr = fArr3;
                                        c4 = c4;
                                        i3 = i3;
                                        f23 = f29;
                                    } else if (c4 == 'v') {
                                        i2 = i4;
                                        path.rLineTo(0.0f, fArr3[i2]);
                                        f24 += fArr3[i2];
                                    } else if (c4 == 'L') {
                                        i2 = i4;
                                        int i11 = i2 + 1;
                                        path.lineTo(fArr3[i2], fArr3[i11]);
                                        f23 = fArr3[i2];
                                        f24 = fArr3[i11];
                                    } else if (c4 == 'M') {
                                        i2 = i4;
                                        f23 = fArr3[i2];
                                        f24 = fArr3[i2 + 1];
                                        if (i2 > 0) {
                                            path.lineTo(f23, f24);
                                        } else {
                                            path.moveTo(f23, f24);
                                            f22 = f24;
                                            f21 = f23;
                                        }
                                    } else if (c4 == 'S') {
                                        i2 = i4;
                                        float f30 = f24;
                                        float f31 = f23;
                                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                            f9 = (f30 * 2.0f) - f18;
                                            f10 = (f31 * 2.0f) - f17;
                                        } else {
                                            f10 = f31;
                                            f9 = f30;
                                        }
                                        int i12 = i2 + 1;
                                        int i13 = i2 + 2;
                                        int i14 = i2 + 3;
                                        path.cubicTo(f10, f9, fArr3[i2], fArr3[i12], fArr3[i13], fArr3[i14]);
                                        float f32 = fArr3[i2];
                                        float f33 = fArr3[i12];
                                        f23 = fArr3[i13];
                                        f24 = fArr3[i14];
                                        f18 = f33;
                                        f17 = f32;
                                    } else if (c4 == 'T') {
                                        i2 = i4;
                                        float f34 = f24;
                                        float f35 = f23;
                                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                            f4 = (f35 * 2.0f) - f17;
                                            f5 = (f34 * 2.0f) - f18;
                                        } else {
                                            f4 = f35;
                                            f5 = f34;
                                        }
                                        int i15 = i2 + 1;
                                        path.quadTo(f4, f5, fArr3[i2], fArr3[i15]);
                                        f6 = fArr3[i2];
                                        f8 = fArr3[i15];
                                        f18 = f5;
                                        f17 = f4;
                                        fArr = fArr3;
                                        c4 = c4;
                                        i3 = i3;
                                        f23 = f6;
                                        f24 = f8;
                                    } else if (c4 == 'l') {
                                        i2 = i4;
                                        int i16 = i2 + 1;
                                        path.rLineTo(fArr3[i2], fArr3[i16]);
                                        f23 += fArr3[i2];
                                        f24 += fArr3[i16];
                                    } else if (c4 == c) {
                                        i2 = i4;
                                        float f36 = fArr3[i2];
                                        f23 += f36;
                                        float f37 = fArr3[i2 + 1];
                                        f24 += f37;
                                        if (i2 > 0) {
                                            path.rLineTo(f36, f37);
                                        } else {
                                            path.rMoveTo(f36, f37);
                                            f22 = f24;
                                            f21 = f23;
                                        }
                                    } else if (c4 == 's') {
                                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                            f11 = f24 - f18;
                                            f12 = f23 - f17;
                                        } else {
                                            f12 = 0.0f;
                                            f11 = 0.0f;
                                        }
                                        int i17 = i4 + 1;
                                        int i18 = i4 + 2;
                                        int i19 = i4 + 3;
                                        i2 = i4;
                                        f3 = f24;
                                        float f38 = f23;
                                        path.rCubicTo(f12, f11, fArr3[i4], fArr3[i17], fArr3[i18], fArr3[i19]);
                                        f4 = f38 + fArr3[i2];
                                        f5 = f3 + fArr3[i17];
                                        f6 = f38 + fArr3[i18];
                                        f7 = fArr3[i19];
                                    } else if (c4 != 't') {
                                        i2 = i4;
                                    } else {
                                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                            f13 = f23 - f17;
                                            f14 = f24 - f18;
                                        } else {
                                            f14 = 0.0f;
                                            f13 = 0.0f;
                                        }
                                        int i20 = i4 + 1;
                                        path.rQuadTo(f13, f14, fArr3[i4], fArr3[i20]);
                                        float f39 = f13 + f23;
                                        float f40 = f14 + f24;
                                        f23 += fArr3[i4];
                                        f24 += fArr3[i20];
                                        f18 = f40;
                                        i2 = i4;
                                        fArr = fArr3;
                                        c4 = c4;
                                        i3 = i3;
                                        f17 = f39;
                                    }
                                    fArr = fArr3;
                                    c4 = c4;
                                    i3 = i3;
                                } else {
                                    i2 = i4;
                                    f3 = f24;
                                    float f41 = f23;
                                    int i21 = i2 + 2;
                                    int i22 = i2 + 3;
                                    int i23 = i2 + 4;
                                    int i24 = i2 + 5;
                                    path.rCubicTo(fArr3[i2], fArr3[i2 + 1], fArr3[i21], fArr3[i22], fArr3[i23], fArr3[i24]);
                                    f4 = f41 + fArr3[i21];
                                    f5 = f3 + fArr3[i22];
                                    f6 = f41 + fArr3[i23];
                                    f7 = fArr3[i24];
                                }
                                f8 = f7 + f3;
                                f18 = f5;
                                f17 = f4;
                                fArr = fArr3;
                                c4 = c4;
                                i3 = i3;
                                f23 = f6;
                                f24 = f8;
                            } else {
                                i2 = i4;
                                float f42 = f24;
                                float f43 = f23;
                                int i25 = i2 + 5;
                                int i26 = i2 + 6;
                                fArr = fArr3;
                                a(path, f43, f42, fArr3[i25] + f43, fArr3[i26] + f42, fArr3[i2], fArr3[i2 + 1], fArr3[i2 + 2], fArr3[i2 + 3] != 0.0f, fArr3[i2 + 4] != 0.0f);
                                f23 = f43 + fArr[i25];
                                f24 = f42 + fArr[i26];
                            }
                            i4 = i2 + i;
                            c3 = c4;
                            c4 = c3;
                            fArr3 = fArr;
                            i3 = i3;
                            c = 'm';
                        } else {
                            i2 = i4;
                            fArr = fArr3;
                            int i27 = i2 + 2;
                            int i28 = i2 + 3;
                            int i29 = i2 + 4;
                            int i30 = i2 + 5;
                            path.cubicTo(fArr[i2], fArr[i2 + 1], fArr[i27], fArr[i28], fArr[i29], fArr[i30]);
                            f23 = fArr[i29];
                            f24 = fArr[i30];
                            f = fArr[i27];
                            f2 = fArr[i28];
                        }
                        f17 = f;
                        f18 = f2;
                        i4 = i2 + i;
                        c3 = c4;
                        c4 = c3;
                        fArr3 = fArr;
                        i3 = i3;
                        c = 'm';
                    } else {
                        i2 = i4;
                        fArr = fArr3;
                        int i31 = i2 + 5;
                        int i32 = i2 + 6;
                        a(path, f23, f24, fArr[i31], fArr[i32], fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3] != 0.0f, fArr[i2 + 4] != 0.0f);
                        f23 = fArr[i31];
                        f24 = fArr[i32];
                    }
                    f18 = f24;
                    f17 = f23;
                    i4 = i2 + i;
                    c3 = c4;
                    c4 = c3;
                    fArr3 = fArr;
                    i3 = i3;
                    c = 'm';
                }
                int i33 = i3;
                fArr2[0] = f23;
                fArr2[1] = f24;
                fArr2[2] = f17;
                fArr2[3] = f18;
                fArr2[4] = f21;
                fArr2[5] = f22;
                i3 = i33 + 1;
                c3 = aVarArr[i33].a;
                c = 'm';
                c2 = 0;
            }
        }

        public a(a aVar) {
            this.a = aVar.a;
            float[] fArr = aVar.b;
            this.b = C0841vo.b(fArr.length, fArr);
        }
    }
}
