package defpackage;

import com.android.dx.cf.attrib.AttAnnotationDefault;
import com.android.dx.cf.attrib.AttCode;
import com.android.dx.cf.attrib.AttConstantValue;
import com.android.dx.cf.attrib.AttDeprecated;
import com.android.dx.cf.attrib.AttEnclosingMethod;
import com.android.dx.cf.attrib.AttExceptions;
import com.android.dx.cf.attrib.AttInnerClasses;
import com.android.dx.cf.attrib.AttLineNumberTable;
import com.android.dx.cf.attrib.AttLocalVariableTable;
import com.android.dx.cf.attrib.AttLocalVariableTypeTable;
import com.android.dx.cf.attrib.AttRuntimeInvisibleAnnotations;
import com.android.dx.cf.attrib.AttRuntimeInvisibleParameterAnnotations;
import com.android.dx.cf.attrib.AttRuntimeVisibleAnnotations;
import com.android.dx.cf.attrib.AttRuntimeVisibleParameterAnnotations;
import com.android.dx.cf.attrib.AttSignature;
import com.android.dx.cf.attrib.AttSourceDebugExtension;
import com.android.dx.cf.attrib.AttSourceFile;
import com.android.dx.cf.attrib.AttSynthetic;
import com.android.dx.cf.code.ByteOps;
import com.android.dx.io.Opcodes;
import com.arthenica.mobileffmpeg.Config;
import javax.microedition.lcdui.keyboard.RectSnap;
import javax.microedition.media.tone.MidiToneConstants;

/* JADX INFO: compiled from: ClassReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class W8 {
    public final int a;
    public final byte[] b;
    public final int[] c;
    public final String[] d;
    public final C0432ka[] e;
    public final int[] f;
    public final int g;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public W8(byte[] bArr, boolean z) {
        this.b = bArr;
        if (z && n(6) > 69) {
            throw new IllegalArgumentException(Yt.c(n(6), "Unsupported class file major version "));
        }
        int iS = s(8);
        this.c = new int[iS];
        this.d = new String[iS];
        int i = 10;
        int i2 = 1;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int iS2 = 4;
            if (i2 >= iS) {
                this.g = i3;
                this.a = i;
                int[] iArr = null;
                this.e = z2 ? new C0432ka[iS] : null;
                if (z3) {
                    char[] cArr = new char[i3];
                    int iC = c();
                    for (int iS3 = s(iC - 2); iS3 > 0; iS3--) {
                        String strR = r(iC, cArr);
                        int iK = k(iC + 2);
                        int i4 = iC + 6;
                        if ("BootstrapMethods".equals(strR)) {
                            int iS4 = s(i4);
                            int[] iArr2 = new int[iS4];
                            int iS5 = iC + 8;
                            for (int i5 = 0; i5 < iS4; i5++) {
                                iArr2[i5] = iS5;
                                iS5 += (s(iS5 + 2) * 2) + 4;
                            }
                            iArr = iArr2;
                        } else {
                            iC = i4 + iK;
                        }
                    }
                    throw new IllegalArgumentException();
                }
                this.f = iArr;
                return;
            }
            i2++;
            int i6 = i + 1;
            this.c[i2] = i6;
            switch (bArr[i]) {
                case 1:
                    iS2 = s(i6) + 3;
                    if (iS2 > i3) {
                        i3 = iS2;
                    }
                    i2 = i2;
                    i += iS2;
                    break;
                case 2:
                case 13:
                case 14:
                default:
                    throw new IllegalArgumentException();
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                    i2 = i2;
                    iS2 = 5;
                    i += iS2;
                    break;
                case 5:
                case 6:
                    i2 += 2;
                    iS2 = 9;
                    i += iS2;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    i2 = i2;
                    iS2 = 3;
                    i += iS2;
                    break;
                case 15:
                    i2 = i2;
                    i += iS2;
                    break;
                case 17:
                    z2 = true;
                    z3 = true;
                    iS2 = 5;
                    i += iS2;
                    break;
                case 18:
                    z3 = true;
                    iS2 = 5;
                    i += iS2;
                    break;
            }
        }
    }

    public static C0621pj b(int i, C0621pj[] c0621pjArr) {
        if (c0621pjArr[i] == null) {
            c0621pjArr[i] = new C0621pj();
        }
        C0621pj c0621pj = c0621pjArr[i];
        c0621pj.a = (short) (c0621pj.a & (-2));
        return c0621pj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v168 */
    /* JADX WARN: Type inference failed for: r3v169 */
    /* JADX WARN: Type inference failed for: r3v170 */
    /* JADX WARN: Type inference failed for: r3v171 */
    /* JADX WARN: Type inference failed for: r3v172 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Z8] */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r68v0, types: [W8] */
    /* JADX WARN: Type inference failed for: r7v27, types: [Z8] */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void a(Z8 z8, C0964z3[] c0964z3Arr, int i) {
        ?? r5;
        String str;
        C0964z3 c0964z3;
        Ba ba;
        int i2;
        String str2;
        int i3;
        int i4;
        String str3;
        String str4;
        String str5;
        int i5;
        int i6;
        String str6;
        int i7;
        String str7;
        ?? R;
        String[] strArr;
        int i8;
        String[] strArr2;
        int i9;
        Ba ba2 = new Ba();
        ba2.a = c0964z3Arr;
        ba2.b = i;
        char[] cArr = new char[this.g];
        ba2.c = cArr;
        int i10 = this.a;
        int iS = s(i10);
        String strO = o(i10 + 2, cArr);
        String strO2 = o(i10 + 4, cArr);
        int iS2 = s(i10 + 6);
        String[] strArr3 = new String[iS2];
        int i11 = i10 + 8;
        for (int i12 = 0; i12 < iS2; i12++) {
            strArr3[i12] = o(i11, cArr);
            i11 += 2;
        }
        int iC = c();
        int i13 = iS;
        int iS3 = s(iC - 2);
        String strU = null;
        String strR = null;
        String strR2 = null;
        int i14 = 0;
        int i15 = 0;
        String strO3 = null;
        String strO4 = null;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        C0964z3 c0964z4 = null;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (true) {
            String[] strArr4 = strArr3;
            String str8 = AttDeprecated.ATTRIBUTE_NAME;
            Ba ba3 = ba2;
            String str9 = "RuntimeInvisibleTypeAnnotations";
            int i25 = i11;
            if (iS3 > 0) {
                String strR3 = r(iC, cArr);
                String str10 = strU;
                int iK = k(iC + 2);
                int i26 = iC + 6;
                String str11 = strR;
                if (AttSourceFile.ATTRIBUTE_NAME.equals(strR3)) {
                    strR = r(i26, cArr);
                    i9 = i26;
                    iK = iK;
                    i25 = i25;
                    strU = str10;
                } else {
                    if (AttInnerClasses.ATTRIBUTE_NAME.equals(strR3)) {
                        i9 = i26;
                        i23 = i9;
                    } else if (AttEnclosingMethod.ATTRIBUTE_NAME.equals(strR3)) {
                        i9 = i26;
                        i16 = i9;
                    } else {
                        if ("NestHost".equals(strR3)) {
                            i9 = i26;
                            strO4 = o(i26, cArr);
                        } else if ("NestMembers".equals(strR3)) {
                            i9 = i26;
                            i21 = i9;
                        } else if ("PermittedSubclasses".equals(strR3)) {
                            i9 = i26;
                            i22 = i9;
                        } else {
                            if (AttSignature.ATTRIBUTE_NAME.equals(strR3)) {
                                strR2 = r(i26, cArr);
                            } else if (AttRuntimeVisibleAnnotations.ATTRIBUTE_NAME.equals(strR3)) {
                                i9 = i26;
                                i17 = i9;
                            } else if ("RuntimeVisibleTypeAnnotations".equals(strR3)) {
                                i9 = i26;
                                i19 = i9;
                            } else if (AttDeprecated.ATTRIBUTE_NAME.equals(strR3)) {
                                i13 |= 131072;
                            } else {
                                if (AttSynthetic.ATTRIBUTE_NAME.equals(strR3)) {
                                    i13 |= 4096;
                                } else if (AttSourceDebugExtension.ATTRIBUTE_NAME.equals(strR3)) {
                                    if (iK > this.b.length - i26) {
                                        throw new IllegalArgumentException();
                                    }
                                    i9 = i26;
                                    iK = iK;
                                    strU = u(new char[iK], i26, iK);
                                    strR = str11;
                                } else if (AttRuntimeInvisibleAnnotations.ATTRIBUTE_NAME.equals(strR3)) {
                                    i9 = i26;
                                    i18 = i9;
                                } else if ("RuntimeInvisibleTypeAnnotations".equals(strR3)) {
                                    i9 = i26;
                                    i20 = i9;
                                } else if ("Record".equals(strR3)) {
                                    i13 |= 65536;
                                    i9 = i26;
                                    i24 = i9;
                                } else if ("Module".equals(strR3)) {
                                    i9 = i26;
                                    i14 = i9;
                                } else if ("ModuleMainClass".equals(strR3)) {
                                    i9 = i26;
                                    strO3 = o(i26, cArr);
                                } else if ("ModulePackages".equals(strR3)) {
                                    i9 = i26;
                                    i15 = i9;
                                } else if ("BootstrapMethods".equals(strR3)) {
                                    i9 = i26;
                                    iK = iK;
                                    i25 = i25;
                                    strR = str11;
                                    strU = str10;
                                } else {
                                    i9 = i26;
                                    iK = iK;
                                    i25 = i25;
                                    C0964z3 c0964z3E = e(c0964z3Arr, strR3, i9, iK, cArr, -1, null);
                                    c0964z3E.c = c0964z4;
                                    c0964z4 = c0964z3E;
                                    strR = str11;
                                    strU = str10;
                                    i13 = i13;
                                }
                                iC = i9 + iK;
                                iS3--;
                                strArr3 = strArr4;
                                ba2 = ba3;
                                i11 = i25;
                            }
                            i9 = i26;
                        }
                        strU = str10;
                        strR = str11;
                    }
                    strU = str10;
                    strR = str11;
                }
                iC = i9 + iK;
                iS3--;
                strArr3 = strArr4;
                ba2 = ba3;
                i11 = i25;
            } else {
                int i27 = i13;
                C0964z3 c0964z5 = c0964z4;
                String str12 = strR;
                String str13 = strU;
                int[] iArr = this.c;
                int iK2 = k(iArr[1] - 7);
                String str14 = AttSynthetic.ATTRIBUTE_NAME;
                String str15 = strR2;
                String str16 = AttRuntimeInvisibleAnnotations.ATTRIBUTE_NAME;
                String str17 = AttSignature.ATTRIBUTE_NAME;
                String str18 = AttRuntimeVisibleAnnotations.ATTRIBUTE_NAME;
                z8.visit(iK2, i27, strO, str15, strO2, strArr4);
                String str19 = "RuntimeVisibleTypeAnnotations";
                if ((i & 2) != 0 || (str12 == null && str13 == null)) {
                    r5 = z8;
                } else {
                    Z8 z9 = z8;
                    z9.visitSource(str12, str13);
                    r5 = z9;
                }
                int i28 = i14;
                if (i28 != 0) {
                    ba = ba3;
                    char[] cArr2 = ba.c;
                    c0964z3 = c0964z5;
                    int i29 = i28 + 6;
                    AbstractC0588om abstractC0588omVisitModule = r5.visitModule(o(i28, cArr2), s(i28 + 2), r(i28 + 4, cArr2));
                    if (abstractC0588omVisitModule != null) {
                        String str20 = strO3;
                        if (str20 != null) {
                            C0624pm c0624pm = (C0624pm) abstractC0588omVisitModule;
                            c0624pm.q = c0624pm.a.j(7, str20).a;
                        }
                        int i30 = i15;
                        if (i30 != 0) {
                            int iS4 = s(i30);
                            int i31 = i30 + 2;
                            while (true) {
                                int i32 = iS4 - 1;
                                if (iS4 <= 0) {
                                    break;
                                }
                                C0624pm c0624pm2 = (C0624pm) abstractC0588omVisitModule;
                                c0624pm2.p.k(c0624pm2.a.j(20, o(i31, cArr2)).a);
                                c0624pm2.o++;
                                i31 += 2;
                                iS4 = i32;
                                str16 = str16;
                            }
                        }
                        str = str16;
                        int iS5 = s(i29);
                        int i33 = i28 + 8;
                        while (true) {
                            int i34 = iS5 - 1;
                            if (iS5 <= 0) {
                                break;
                            }
                            String strO5 = o(i33, cArr2);
                            int iS6 = s(i33 + 2);
                            String strR4 = r(i33 + 4, cArr2);
                            int i35 = i33 + 6;
                            C0624pm c0624pm3 = (C0624pm) abstractC0588omVisitModule;
                            Tu tu = c0624pm3.a;
                            Tu.a aVarJ = tu.j(19, strO5);
                            C0321h5 c0321h5 = c0624pm3.f;
                            c0321h5.k(aVarJ.a);
                            c0321h5.k(iS6);
                            c0321h5.k(strR4 == null ? 0 : tu.i(strR4));
                            c0624pm3.e++;
                            iS5 = i34;
                            i33 = i35;
                        }
                        int iS7 = s(i33);
                        int i36 = i33 + 2;
                        while (true) {
                            int i37 = iS7 - 1;
                            if (iS7 <= 0) {
                                break;
                            }
                            String strO6 = o(i36, cArr2);
                            int iS8 = s(i36 + 2);
                            int iS9 = s(i36 + 4);
                            int i38 = i36 + 6;
                            if (iS9 != 0) {
                                strArr2 = new String[iS9];
                                for (int i39 = 0; i39 < iS9; i39++) {
                                    strArr2[i39] = o(i38, cArr2);
                                    i38 += 2;
                                }
                            } else {
                                strArr2 = null;
                            }
                            C0624pm c0624pm4 = (C0624pm) abstractC0588omVisitModule;
                            Tu tu2 = c0624pm4.a;
                            int i40 = i38;
                            Tu.a aVarJ2 = tu2.j(20, strO6);
                            C0321h5 c0321h6 = c0624pm4.h;
                            c0321h6.k(aVarJ2.a);
                            c0321h6.k(iS8);
                            if (strArr2 == null) {
                                c0321h6.k(0);
                            } else {
                                c0321h6.k(strArr2.length);
                                int length = strArr2.length;
                                int i41 = 0;
                                while (i41 < length) {
                                    c0321h6.k(tu2.j(19, strArr2[i41]).a);
                                    i41++;
                                    length = length;
                                    i37 = i37;
                                }
                            }
                            int i42 = i37;
                            c0624pm4.g++;
                            i36 = i40;
                            iS7 = i42;
                        }
                        int iS10 = s(i36);
                        int i43 = i36 + 2;
                        while (true) {
                            int i44 = iS10 - 1;
                            if (iS10 <= 0) {
                                break;
                            }
                            String strO7 = o(i43, cArr2);
                            int iS11 = s(i43 + 2);
                            int iS12 = s(i43 + 4);
                            int i45 = i43 + 6;
                            if (iS12 != 0) {
                                strArr = new String[iS12];
                                for (int i46 = 0; i46 < iS12; i46++) {
                                    strArr[i46] = o(i45, cArr2);
                                    i45 += 2;
                                }
                            } else {
                                strArr = null;
                            }
                            C0624pm c0624pm5 = (C0624pm) abstractC0588omVisitModule;
                            Tu tu3 = c0624pm5.a;
                            Tu.a aVarJ3 = tu3.j(20, strO7);
                            C0321h5 c0321h7 = c0624pm5.j;
                            c0321h7.k(aVarJ3.a);
                            c0321h7.k(iS11);
                            if (strArr != null) {
                                c0321h7.k(strArr.length);
                                int length2 = strArr.length;
                                int i47 = 0;
                                while (true) {
                                    i8 = i45;
                                    if (i47 >= length2) {
                                        break;
                                    }
                                    c0321h7.k(tu3.j(19, strArr[i47]).a);
                                    i47++;
                                    i45 = i8;
                                    length2 = length2;
                                }
                            } else {
                                c0321h7.k(0);
                                i8 = i45;
                            }
                            c0624pm5.i++;
                            iS10 = i44;
                            i43 = i8;
                        }
                        int iS13 = s(i43);
                        int i48 = i43 + 2;
                        while (true) {
                            int i49 = iS13 - 1;
                            if (iS13 <= 0) {
                                break;
                            }
                            C0624pm c0624pm6 = (C0624pm) abstractC0588omVisitModule;
                            c0624pm6.l.k(c0624pm6.a.j(7, o(i48, cArr2)).a);
                            c0624pm6.k++;
                            i48 += 2;
                            iS13 = i49;
                        }
                        int iS14 = s(i48);
                        int i50 = i48 + 2;
                        while (true) {
                            int i51 = iS14 - 1;
                            if (iS14 <= 0) {
                                break;
                            }
                            String strO8 = o(i50, cArr2);
                            int iS15 = s(i50 + 2);
                            int i52 = i50 + 4;
                            String[] strArr5 = new String[iS15];
                            for (int i53 = 0; i53 < iS15; i53++) {
                                strArr5[i53] = o(i52, cArr2);
                                i52 += 2;
                            }
                            C0624pm c0624pm7 = (C0624pm) abstractC0588omVisitModule;
                            Tu tu4 = c0624pm7.a;
                            int i54 = i52;
                            Tu.a aVarJ4 = tu4.j(7, strO8);
                            C0321h5 c0321h8 = c0624pm7.n;
                            c0321h8.k(aVarJ4.a);
                            c0321h8.k(iS15);
                            int i55 = 0;
                            while (i55 < iS15) {
                                c0321h8.k(tu4.j(7, strArr5[i55]).a);
                                i55++;
                                abstractC0588omVisitModule = abstractC0588omVisitModule;
                                cArr2 = cArr2;
                            }
                            c0624pm7.m++;
                            abstractC0588omVisitModule = abstractC0588omVisitModule;
                            iS14 = i51;
                            i50 = i54;
                            cArr2 = cArr2;
                        }
                    } else {
                        str = str16;
                        str9 = "RuntimeInvisibleTypeAnnotations";
                        str8 = AttDeprecated.ATTRIBUTE_NAME;
                    }
                } else {
                    str = str16;
                    str9 = "RuntimeInvisibleTypeAnnotations";
                    str8 = AttDeprecated.ATTRIBUTE_NAME;
                    c0964z3 = c0964z5;
                    ba = ba3;
                }
                String str21 = strO4;
                if (str21 != null) {
                    r5.visitNestHost(str21);
                }
                int i56 = i16;
                if (i56 != 0) {
                    String strO9 = o(i56, cArr);
                    int iS16 = s(i56 + 2);
                    r5.visitOuterClass(strO9, iS16 == 0 ? null : r(iArr[iS16], cArr), iS16 == 0 ? null : r(iArr[iS16] + 2, cArr));
                }
                int i57 = i17;
                if (i57 != 0) {
                    int iS17 = s(i57);
                    int iJ = i57 + 2;
                    while (true) {
                        int i58 = iS17 - 1;
                        if (iS17 <= 0) {
                            break;
                        }
                        iJ = j(r5.visitAnnotation(r(iJ, cArr), true), iJ + 2, true, cArr);
                        iS17 = i58;
                    }
                }
                int i59 = i18;
                if (i59 != 0) {
                    int iS18 = s(i59);
                    int iJ2 = i59 + 2;
                    while (true) {
                        int i60 = iS18 - 1;
                        if (iS18 <= 0) {
                            break;
                        }
                        iJ2 = j(r5.visitAnnotation(r(iJ2, cArr), false), iJ2 + 2, true, cArr);
                        iS18 = i60;
                    }
                }
                int i61 = i19;
                if (i61 != 0) {
                    int iS19 = s(i61);
                    int iJ3 = i61 + 2;
                    while (true) {
                        int i62 = iS19 - 1;
                        if (iS19 <= 0) {
                            break;
                        }
                        int iP = p(ba, iJ3);
                        iJ3 = j(r5.visitTypeAnnotation(ba.h, ba.i, r(iP, cArr), true), iP + 2, true, cArr);
                        iS19 = i62;
                    }
                }
                int i63 = i20;
                if (i63 != 0) {
                    int iS20 = s(i63);
                    int iJ4 = i63 + 2;
                    while (true) {
                        int i64 = iS20 - 1;
                        if (iS20 <= 0) {
                            break;
                        }
                        int iP2 = p(ba, iJ4);
                        iJ4 = j(r5.visitTypeAnnotation(ba.h, ba.i, r(iP2, cArr), false), iP2 + 2, true, cArr);
                        iS20 = i64;
                    }
                }
                C0964z3 c0964z6 = c0964z3;
                while (c0964z6 != null) {
                    C0964z3 c0964z7 = c0964z6.c;
                    c0964z6.c = null;
                    r5.visitAttribute(c0964z6);
                    c0964z6 = c0964z7;
                }
                int i65 = i21;
                C0964z3 c0964z8 = null;
                if (i65 != 0) {
                    int iS21 = s(i65);
                    int i66 = i65 + 2;
                    while (true) {
                        int i67 = iS21 - 1;
                        if (iS21 <= 0) {
                            break;
                        }
                        r5.visitNestMember(o(i66, cArr));
                        i66 += 2;
                        iS21 = i67;
                    }
                }
                int i68 = i22;
                if (i68 != 0) {
                    int iS22 = s(i68);
                    int i69 = i68 + 2;
                    while (true) {
                        int i70 = iS22 - 1;
                        if (iS22 <= 0) {
                            break;
                        }
                        r5.visitPermittedSubclass(o(i69, cArr));
                        i69 += 2;
                        iS22 = i70;
                    }
                }
                int i71 = i23;
                if (i71 != 0) {
                    int iS23 = s(i71);
                    int i72 = i71 + 2;
                    while (true) {
                        int i73 = iS23 - 1;
                        if (iS23 <= 0) {
                            break;
                        }
                        r5.visitInnerClass(o(i72, cArr), o(i72 + 2, cArr), r(i72 + 4, cArr), s(i72 + 6));
                        i72 += 8;
                        iS23 = i73;
                    }
                }
                int i74 = i24;
                if (i74 != 0) {
                    int iS24 = s(i74);
                    int i75 = i74 + 2;
                    r5 = r5;
                    while (true) {
                        int i76 = iS24 - 1;
                        if (iS24 <= 0) {
                            break;
                        }
                        char[] cArr3 = ba.c;
                        String strR5 = r(i75, cArr3);
                        String strR6 = r(i75 + 2, cArr3);
                        int iS25 = s(i75 + 4);
                        int i77 = i75 + 6;
                        C0964z3 c0964z9 = c0964z8;
                        ?? r3 = c0964z9;
                        int i78 = 0;
                        int i79 = 0;
                        int i80 = 0;
                        int i81 = 0;
                        ?? r6 = r5;
                        while (true) {
                            int i82 = iS25 - 1;
                            if (iS25 <= 0) {
                                break;
                            }
                            String strR7 = r(i77, cArr3);
                            int iK3 = k(i77 + 2);
                            int i83 = i77 + 6;
                            if (str17.equals(strR7)) {
                                R = r(i83, cArr3);
                                i7 = i83;
                            } else if (str18.equals(strR7)) {
                                i78 = i83;
                                i7 = i78;
                                R = r3;
                            } else {
                                if (str19.equals(strR7)) {
                                    i7 = i83;
                                    i80 = i7;
                                    R = r3;
                                } else {
                                    String str22 = str;
                                    if (str22.equals(strR7)) {
                                        str6 = str22;
                                        strR6 = strR6;
                                        i7 = i83;
                                        i79 = i7;
                                        r3 = r3;
                                        str7 = str19;
                                    } else {
                                        String str23 = str19;
                                        String str24 = str9;
                                        if (str24.equals(strR7)) {
                                            str6 = str22;
                                            strR6 = strR6;
                                            i7 = i83;
                                            i81 = i7;
                                            i76 = i76;
                                            str18 = str18;
                                            str7 = str23;
                                            str14 = str14;
                                            str9 = str24;
                                        } else {
                                            strR6 = strR6;
                                            str6 = str22;
                                            i76 = i76;
                                            str9 = str24;
                                            i7 = i83;
                                            str7 = str23;
                                            str18 = str18;
                                            str14 = str14;
                                            C0964z3 c0964z3E2 = e(ba.a, strR7, i83, iK3, cArr3, -1, null);
                                            c0964z3E2.c = c0964z9;
                                            c0964z9 = c0964z3E2;
                                            r3 = r3;
                                        }
                                    }
                                }
                                i77 = i7 + iK3;
                                r6 = z8;
                                str14 = str14;
                                iS25 = i82;
                                str19 = str7;
                                str9 = str9;
                                str18 = str18;
                                str = str6;
                                strR6 = strR6;
                                i76 = i76;
                                r3 = r3;
                            }
                            str6 = str;
                            r3 = R;
                            str7 = str19;
                            i77 = i7 + iK3;
                            r6 = z8;
                            str14 = str14;
                            iS25 = i82;
                            str19 = str7;
                            str9 = str9;
                            str18 = str18;
                            str = str6;
                            strR6 = strR6;
                            i76 = i76;
                            r3 = r3;
                        }
                        C0964z3 c0964z10 = c0964z9;
                        ?? r7 = r6;
                        int i84 = i76;
                        String str25 = str18;
                        String str26 = str;
                        String str27 = str14;
                        String str28 = str9;
                        String str29 = str19;
                        AbstractC0807uq abstractC0807uqVisitRecordComponent = r7.visitRecordComponent(strR5, strR6, r3);
                        if (abstractC0807uqVisitRecordComponent == null) {
                            i6 = i77;
                        } else {
                            if (i78 != 0) {
                                int iS26 = s(i78);
                                int iJ5 = i78 + 2;
                                while (true) {
                                    int i85 = iS26 - 1;
                                    if (iS26 <= 0) {
                                        break;
                                    }
                                    C0843vq c0843vq = (C0843vq) abstractC0807uqVisitRecordComponent;
                                    B1 b1H = B1.h(c0843vq.b, r(iJ5, cArr3), c0843vq.f);
                                    c0843vq.f = b1H;
                                    iJ5 = j(b1H, iJ5 + 2, true, cArr3);
                                    iS26 = i85;
                                }
                            }
                            int i86 = i79;
                            if (i86 != 0) {
                                int iS27 = s(i86);
                                int iJ6 = i86 + 2;
                                while (true) {
                                    int i87 = iS27 - 1;
                                    if (iS27 <= 0) {
                                        break;
                                    }
                                    C0843vq c0843vq2 = (C0843vq) abstractC0807uqVisitRecordComponent;
                                    B1 b1H2 = B1.h(c0843vq2.b, r(iJ6, cArr3), c0843vq2.g);
                                    c0843vq2.g = b1H2;
                                    iJ6 = j(b1H2, iJ6 + 2, true, cArr3);
                                    iS27 = i87;
                                }
                            }
                            int i88 = i80;
                            if (i88 != 0) {
                                int iS28 = s(i88);
                                int iJ7 = i88 + 2;
                                while (true) {
                                    int i89 = iS28 - 1;
                                    if (iS28 <= 0) {
                                        break;
                                    }
                                    int iP3 = p(ba, iJ7);
                                    C0843vq c0843vq3 = (C0843vq) abstractC0807uqVisitRecordComponent;
                                    int i90 = i77;
                                    B1 b1G = B1.g(c0843vq3.b, ba.h, ba.i, r(iP3, cArr3), c0843vq3.h);
                                    c0843vq3.h = b1G;
                                    iJ7 = j(b1G, iP3 + 2, true, cArr3);
                                    iS28 = i89;
                                    i77 = i90;
                                }
                            }
                            i6 = i77;
                            int i91 = i81;
                            if (i91 != 0) {
                                int iS29 = s(i91);
                                int iJ8 = i91 + 2;
                                while (true) {
                                    int i92 = iS29 - 1;
                                    if (iS29 <= 0) {
                                        break;
                                    }
                                    int iP4 = p(ba, iJ8);
                                    C0843vq c0843vq4 = (C0843vq) abstractC0807uqVisitRecordComponent;
                                    B1 b1G2 = B1.g(c0843vq4.b, ba.h, ba.i, r(iP4, cArr3), c0843vq4.i);
                                    c0843vq4.i = b1G2;
                                    iJ8 = j(b1G2, iP4 + 2, true, cArr3);
                                    iS29 = i92;
                                }
                            }
                            while (c0964z10 != null) {
                                C0964z3 c0964z11 = c0964z10.c;
                                C0843vq c0843vq5 = (C0843vq) abstractC0807uqVisitRecordComponent;
                                c0964z10.c = c0843vq5.j;
                                c0843vq5.j = c0964z10;
                                c0964z10 = c0964z11;
                            }
                        }
                        iS24 = i84;
                        r5 = r7;
                        str14 = str27;
                        i75 = i6;
                        str19 = str29;
                        str9 = str28;
                        str18 = str25;
                        str = str26;
                        c0964z8 = null;
                    }
                }
                String str30 = str18;
                String str31 = str;
                String str32 = str14;
                String str33 = str9;
                String str34 = str19;
                int iS30 = s(i25);
                int i93 = i25 + 2;
                while (true) {
                    int i94 = iS30 - 1;
                    if (iS30 <= 0) {
                        break;
                    }
                    char[] cArr4 = ba.c;
                    int iS31 = s(i93);
                    String strR8 = r(i93 + 2, cArr4);
                    String strR9 = r(i93 + 4, cArr4);
                    int iS32 = s(i93 + 6);
                    int i95 = iS31;
                    int i96 = i93 + 8;
                    int i97 = 0;
                    int i98 = 0;
                    int i99 = 0;
                    C0964z3 c0964z12 = null;
                    String strR10 = null;
                    Object objH = null;
                    int i100 = 0;
                    while (true) {
                        int i101 = iS32 - 1;
                        if (iS32 <= 0) {
                            break;
                        }
                        String strR11 = r(i96, cArr4);
                        i97 = i97;
                        int iK4 = k(i96 + 2);
                        int i102 = i96 + 6;
                        if (AttConstantValue.ATTRIBUTE_NAME.equals(strR11)) {
                            int iS33 = s(i102);
                            objH = iS33 == 0 ? null : h(iS33, cArr4);
                            str5 = str8;
                        } else {
                            if (str17.equals(strR11)) {
                                strR10 = r(i102, cArr4);
                                str32 = str32;
                                str5 = str8;
                                i5 = i102;
                            } else {
                                String str35 = str8;
                                if (str35.equals(strR11)) {
                                    i95 |= 131072;
                                } else if (str32.equals(strR11)) {
                                    i95 |= 4096;
                                } else {
                                    String str36 = str30;
                                    if (str36.equals(strR11)) {
                                        str5 = str35;
                                        i99 = i102;
                                        str32 = str32;
                                        str31 = str31;
                                        i97 = i97;
                                        str30 = str36;
                                        i94 = i94;
                                        str34 = str34;
                                        str33 = str33;
                                        i5 = i99;
                                    } else {
                                        String str37 = str34;
                                        if (str37.equals(strR11)) {
                                            str5 = str35;
                                            i97 = i102;
                                            i94 = i94;
                                            str32 = str32;
                                            str33 = str33;
                                            str30 = str36;
                                            str31 = str31;
                                            i5 = i97;
                                            str34 = str37;
                                        } else {
                                            String str38 = str31;
                                            if (str38.equals(strR11)) {
                                                str5 = str35;
                                                i98 = i102;
                                                str31 = str38;
                                                str32 = str32;
                                                str30 = str36;
                                                i97 = i97;
                                                i94 = i94;
                                                str34 = str37;
                                                str33 = str33;
                                                i5 = i98;
                                            } else {
                                                str31 = str38;
                                                String str39 = str33;
                                                if (str39.equals(strR11)) {
                                                    str5 = str35;
                                                    i5 = i102;
                                                    i100 = i5;
                                                    str32 = str32;
                                                    str30 = str36;
                                                    i97 = i97;
                                                    i94 = i94;
                                                    str34 = str37;
                                                    str33 = str39;
                                                } else {
                                                    str5 = str35;
                                                    i5 = i102;
                                                    i94 = i94;
                                                    str32 = str32;
                                                    str34 = str37;
                                                    str30 = str36;
                                                    str33 = str39;
                                                    C0964z3 c0964z3E3 = e(ba.a, strR11, i102, iK4, cArr4, -1, null);
                                                    c0964z3E3.c = c0964z12;
                                                    c0964z12 = c0964z3E3;
                                                    i95 = i95;
                                                    i97 = i97;
                                                    i98 = i98;
                                                    i99 = i99;
                                                }
                                            }
                                        }
                                    }
                                }
                                str5 = str35;
                            }
                            i96 = i5 + iK4;
                            str30 = str30;
                            str31 = str31;
                            str33 = str33;
                            iS32 = i101;
                            str32 = str32;
                            str8 = str5;
                            str34 = str34;
                            i94 = i94;
                        }
                        i5 = i102;
                        i96 = i5 + iK4;
                        str30 = str30;
                        str31 = str31;
                        str33 = str33;
                        iS32 = i101;
                        str32 = str32;
                        str8 = str5;
                        str34 = str34;
                        i94 = i94;
                    }
                    int i103 = i97;
                    int i104 = i98;
                    int i105 = i99;
                    int i106 = i95;
                    int i107 = i94;
                    String str40 = str32;
                    String str41 = str8;
                    String str42 = str34;
                    String str43 = str33;
                    String str44 = str30;
                    String str45 = str31;
                    C0964z3 c0964z13 = c0964z12;
                    int i108 = i96;
                    AbstractC0616pe abstractC0616peVisitField = z8.visitField(i106, strR8, strR9, strR10, objH);
                    if (abstractC0616peVisitField != null) {
                        if (i105 != 0) {
                            int iS34 = s(i105);
                            int iJ9 = i105 + 2;
                            while (true) {
                                int i109 = iS34 - 1;
                                if (iS34 <= 0) {
                                    break;
                                }
                                C0652qe c0652qe = (C0652qe) abstractC0616peVisitField;
                                B1 b1H3 = B1.h(c0652qe.b, r(iJ9, cArr4), c0652qe.h);
                                c0652qe.h = b1H3;
                                iJ9 = j(b1H3, iJ9 + 2, true, cArr4);
                                iS34 = i109;
                            }
                        }
                        if (i104 != 0) {
                            int iS35 = s(i104);
                            int iJ10 = i104 + 2;
                            while (true) {
                                int i110 = iS35 - 1;
                                if (iS35 <= 0) {
                                    break;
                                }
                                C0652qe c0652qe2 = (C0652qe) abstractC0616peVisitField;
                                B1 b1H4 = B1.h(c0652qe2.b, r(iJ10, cArr4), c0652qe2.i);
                                c0652qe2.i = b1H4;
                                iJ10 = j(b1H4, iJ10 + 2, true, cArr4);
                                iS35 = i110;
                            }
                        }
                        if (i103 != 0) {
                            int iS36 = s(i103);
                            int iJ11 = i103 + 2;
                            while (true) {
                                int i111 = iS36 - 1;
                                if (iS36 <= 0) {
                                    break;
                                }
                                int iP5 = p(ba, iJ11);
                                C0652qe c0652qe3 = (C0652qe) abstractC0616peVisitField;
                                B1 b1G3 = B1.g(c0652qe3.b, ba.h, ba.i, r(iP5, cArr4), c0652qe3.j);
                                c0652qe3.j = b1G3;
                                iJ11 = j(b1G3, iP5 + 2, true, cArr4);
                                iS36 = i111;
                            }
                        }
                        int i112 = i100;
                        if (i112 != 0) {
                            int iS37 = s(i112);
                            int iJ12 = i112 + 2;
                            while (true) {
                                int i113 = iS37 - 1;
                                if (iS37 <= 0) {
                                    break;
                                }
                                int iP6 = p(ba, iJ12);
                                C0652qe c0652qe4 = (C0652qe) abstractC0616peVisitField;
                                B1 b1G4 = B1.g(c0652qe4.b, ba.h, ba.i, r(iP6, cArr4), c0652qe4.k);
                                c0652qe4.k = b1G4;
                                iJ12 = j(b1G4, iP6 + 2, true, cArr4);
                                iS37 = i113;
                            }
                        }
                        C0964z3 c0964z14 = c0964z13;
                        while (c0964z14 != null) {
                            C0964z3 c0964z15 = c0964z14.c;
                            C0652qe c0652qe5 = (C0652qe) abstractC0616peVisitField;
                            c0964z14.c = c0652qe5.l;
                            c0652qe5.l = c0964z14;
                            c0964z14 = c0964z15;
                        }
                    }
                    iS30 = i107;
                    i93 = i108;
                    str30 = str44;
                    str31 = str45;
                    str33 = str43;
                    str32 = str40;
                    str8 = str41;
                    str34 = str42;
                }
                String str46 = str32;
                String str47 = str8;
                String str48 = str34;
                String str49 = str33;
                String str50 = str30;
                String str51 = str31;
                int iS38 = s(i93);
                int i114 = i93 + 2;
                while (true) {
                    int i115 = iS38 - 1;
                    if (iS38 <= 0) {
                        z8.visitEnd();
                        return;
                    }
                    char[] cArr5 = ba.c;
                    ba.d = s(i114);
                    ba.e = r(i114 + 2, cArr5);
                    int i116 = i114 + 4;
                    ba.f = r(i116, cArr5);
                    int i117 = i114 + 6;
                    int iS39 = s(i117);
                    int i118 = i114 + 8;
                    int i119 = 0;
                    boolean z = false;
                    int iS40 = 0;
                    C0964z3 c0964z16 = null;
                    String[] strArr6 = null;
                    int i120 = 0;
                    int i121 = 0;
                    int i122 = 0;
                    int i123 = 0;
                    int i124 = 0;
                    int i125 = 0;
                    int i126 = 0;
                    int i127 = 0;
                    int i128 = 0;
                    while (true) {
                        int i129 = iS39 - 1;
                        if (iS39 <= 0) {
                            break;
                        }
                        String strR12 = r(i118, cArr5);
                        i119 = i119;
                        int iK5 = k(i118 + 2);
                        i119 = i118 + 6;
                        z = z;
                        if (AttCode.ATTRIBUTE_NAME.equals(strR12)) {
                            if ((ba.b & 1) == 0) {
                                i128 = i119;
                                str17 = str17;
                                str48 = str48;
                                z = z;
                                str46 = str46;
                                str2 = str47;
                                i119 = i119;
                                i117 = i117;
                                i3 = i116;
                                str3 = str51;
                                str4 = str49;
                                i4 = i128;
                            } else {
                                i2 = iS40;
                                str2 = str47;
                                str2 = str2;
                                iS40 = i2;
                                i117 = i117;
                                i3 = i116;
                                str3 = str51;
                                str4 = str49;
                                i4 = i119;
                                i119 = i119;
                            }
                        } else if (AttExceptions.ATTRIBUTE_NAME.equals(strR12)) {
                            int iS41 = s(i119);
                            String[] strArr7 = new String[iS41];
                            int i130 = i118 + 8;
                            int i131 = iS40;
                            for (int i132 = 0; i132 < iS41; i132++) {
                                strArr7[i132] = o(i130, cArr5);
                                i130 += 2;
                            }
                            strArr6 = strArr7;
                            str17 = str17;
                            str48 = str48;
                            z = z;
                            iS40 = i131;
                            str46 = str46;
                            str2 = str47;
                            i117 = i117;
                            i3 = i116;
                            str3 = str51;
                            str4 = str49;
                            i4 = i119;
                        } else {
                            i2 = iS40;
                            if (str17.equals(strR12)) {
                                iS40 = s(i119);
                                str2 = str47;
                                i117 = i117;
                                i3 = i116;
                                str3 = str51;
                                str4 = str49;
                                i4 = i119;
                                i119 = i119;
                            } else {
                                str2 = str47;
                                if (str2.equals(strR12)) {
                                    ba.d |= 131072;
                                    str2 = str2;
                                    iS40 = i2;
                                    i117 = i117;
                                    i3 = i116;
                                    str3 = str51;
                                    str4 = str49;
                                    i4 = i119;
                                    i119 = i119;
                                } else if (str50.equals(strR12)) {
                                    i122 = i119;
                                    str2 = str2;
                                    str17 = str17;
                                    str48 = str48;
                                    z = z;
                                    iS40 = i2;
                                    str46 = str46;
                                    i119 = i119;
                                    i117 = i117;
                                    i3 = i116;
                                    str3 = str51;
                                    str4 = str49;
                                    i4 = i122;
                                } else if (str48.equals(strR12)) {
                                    i124 = i119;
                                    str2 = str2;
                                    str17 = str17;
                                    str48 = str48;
                                    z = z;
                                    iS40 = i2;
                                    str46 = str46;
                                    i119 = i119;
                                    i117 = i117;
                                    i3 = i116;
                                    str3 = str51;
                                    str4 = str49;
                                    i4 = i124;
                                } else if (AttAnnotationDefault.ATTRIBUTE_NAME.equals(strR12)) {
                                    i121 = i119;
                                    str2 = str2;
                                    str17 = str17;
                                    str48 = str48;
                                    z = z;
                                    iS40 = i2;
                                    str46 = str46;
                                    i119 = i119;
                                    i117 = i117;
                                    i3 = i116;
                                    str3 = str51;
                                    str4 = str49;
                                    i4 = i121;
                                } else {
                                    String str52 = str46;
                                    if (str52.equals(strR12)) {
                                        ba.d |= 4096;
                                        str2 = str2;
                                        str17 = str17;
                                        str48 = str48;
                                        str3 = str51;
                                        str4 = str49;
                                        z = true;
                                        i4 = i119;
                                        i117 = i117;
                                        i3 = i116;
                                        i119 = i119;
                                        str46 = str52;
                                        iS40 = i2;
                                    } else {
                                        String str53 = str51;
                                        if (str53.equals(strR12)) {
                                            i123 = i119;
                                            str2 = str2;
                                            str17 = str17;
                                            str48 = str48;
                                            str4 = str49;
                                            i119 = i119;
                                            i4 = i123;
                                            i3 = i116;
                                        } else {
                                            i3 = i116;
                                            String str54 = str49;
                                            if (str54.equals(strR12)) {
                                                i4 = i119;
                                                i125 = i4;
                                            } else {
                                                i4 = i119;
                                                if (AttRuntimeVisibleParameterAnnotations.ATTRIBUTE_NAME.equals(strR12)) {
                                                    i126 = i4;
                                                } else if (AttRuntimeInvisibleParameterAnnotations.ATTRIBUTE_NAME.equals(strR12)) {
                                                    i127 = i4;
                                                } else if ("MethodParameters".equals(strR12)) {
                                                    i120 = i4;
                                                } else {
                                                    str3 = str53;
                                                    str46 = str52;
                                                    str2 = str2;
                                                    str17 = str17;
                                                    i117 = i117;
                                                    str48 = str48;
                                                    i3 = i3;
                                                    str4 = str54;
                                                    C0964z3 c0964z3E4 = e(ba.a, strR12, i4, iK5, cArr5, -1, null);
                                                    c0964z3E4.c = c0964z16;
                                                    c0964z16 = c0964z3E4;
                                                    i119 = i119;
                                                    z = z;
                                                    iS40 = i2;
                                                }
                                            }
                                            str4 = str54;
                                        }
                                        str3 = str53;
                                        z = z;
                                        str46 = str52;
                                        iS40 = i2;
                                    }
                                }
                            }
                        }
                        i118 = i4 + iK5;
                        i117 = i117;
                        i116 = i3;
                        str49 = str4;
                        iS39 = i129;
                        str51 = str3;
                        str46 = str46;
                        str48 = str48;
                        str47 = str2;
                        str17 = str17;
                    }
                    int i133 = i119;
                    boolean z2 = z;
                    int i134 = iS40;
                    String str55 = str17;
                    String str56 = str48;
                    String str57 = str51;
                    String str58 = str49;
                    String str59 = str46;
                    String str60 = str47;
                    int i135 = i117;
                    int i136 = i116;
                    C0964z3 c0964z17 = c0964z16;
                    int i137 = i118;
                    Ul ulVisitMethod = z8.visitMethod(ba.d, ba.e, ba.f, i134 == 0 ? null : t(i134, cArr5), strArr6);
                    if (ulVisitMethod != null) {
                        if (ulVisitMethod instanceof Vl) {
                            Vl vl = (Vl) ulVisitMethod;
                            boolean z3 = (ba.d & 131072) != 0;
                            int iS42 = s(i136);
                            Tu tu5 = vl.a;
                            if (this == tu5.b && iS42 == vl.e && i134 == vl.x) {
                                int i138 = vl.b;
                                if (z3 == ((i138 & 131072) != 0)) {
                                    if (z2 == (tu5.c < 49 && (i138 & 4096) != 0)) {
                                        int i139 = vl.v;
                                        if (i133 != 0) {
                                            if (s(i133) == i139) {
                                                int i140 = i133 + 2;
                                                int i141 = 0;
                                                while (true) {
                                                    if (i141 < i139) {
                                                        if (s(i140) == vl.w[i141]) {
                                                            i140 += 2;
                                                            i141++;
                                                        }
                                                    }
                                                }
                                            }
                                            vl.X = i135;
                                            vl.Y = (i137 - i114) - 6;
                                        } else if (i139 == 0) {
                                            vl.X = i135;
                                            vl.Y = (i137 - i114) - 6;
                                        }
                                    }
                                }
                            }
                        }
                        int i142 = i120;
                        if (i142 != 0 && (ba.b & 2) == 0) {
                            int iF = f(i142);
                            int i143 = i142 + 1;
                            while (true) {
                                int i144 = iF - 1;
                                if (iF <= 0) {
                                    break;
                                }
                                ulVisitMethod.visitParameter(r(i143, cArr5), s(i143 + 2));
                                i143 += 4;
                                iF = i144;
                            }
                        }
                        int i145 = i121;
                        if (i145 != 0) {
                            A1 a1VisitAnnotationDefault = ulVisitMethod.visitAnnotationDefault();
                            i(a1VisitAnnotationDefault, i145, null, cArr5);
                            if (a1VisitAnnotationDefault != null) {
                                a1VisitAnnotationDefault.c();
                            }
                        }
                        int i146 = i122;
                        if (i146 != 0) {
                            int iS43 = s(i146);
                            int iJ13 = i146 + 2;
                            while (true) {
                                int i147 = iS43 - 1;
                                if (iS43 <= 0) {
                                    break;
                                }
                                iJ13 = j(ulVisitMethod.visitAnnotation(r(iJ13, cArr5), true), iJ13 + 2, true, cArr5);
                                iS43 = i147;
                            }
                        }
                        int i148 = i123;
                        if (i148 != 0) {
                            int iS44 = s(i148);
                            int iJ14 = i148 + 2;
                            while (true) {
                                int i149 = iS44 - 1;
                                if (iS44 <= 0) {
                                    break;
                                }
                                iJ14 = j(ulVisitMethod.visitAnnotation(r(iJ14, cArr5), false), iJ14 + 2, true, cArr5);
                                iS44 = i149;
                            }
                        }
                        int i150 = i124;
                        if (i150 != 0) {
                            int iS45 = s(i150);
                            int iJ15 = i150 + 2;
                            while (true) {
                                int i151 = iS45 - 1;
                                if (iS45 <= 0) {
                                    break;
                                }
                                int iP7 = p(ba, iJ15);
                                iJ15 = j(ulVisitMethod.visitTypeAnnotation(ba.h, ba.i, r(iP7, cArr5), true), iP7 + 2, true, cArr5);
                                iS45 = i151;
                            }
                        }
                        int i152 = i125;
                        if (i152 != 0) {
                            int iS46 = s(i152);
                            int iJ16 = i152 + 2;
                            while (true) {
                                int i153 = iS46 - 1;
                                if (iS46 <= 0) {
                                    break;
                                }
                                int iP8 = p(ba, iJ16);
                                iJ16 = j(ulVisitMethod.visitTypeAnnotation(ba.h, ba.i, r(iP8, cArr5), false), iP8 + 2, true, cArr5);
                                iS46 = i153;
                            }
                        }
                        int i154 = i126;
                        if (i154 != 0) {
                            m(ulVisitMethod, ba, i154, true);
                        }
                        int i155 = i127;
                        if (i155 != 0) {
                            m(ulVisitMethod, ba, i155, false);
                        }
                        C0964z3 c0964z18 = c0964z17;
                        while (c0964z18 != null) {
                            C0964z3 c0964z19 = c0964z18.c;
                            c0964z18.c = null;
                            ulVisitMethod.visitAttribute(c0964z18);
                            c0964z18 = c0964z19;
                        }
                        int i156 = i128;
                        if (i156 != 0) {
                            ulVisitMethod.visitCode();
                            g(ulVisitMethod, ba, i156);
                        }
                        ulVisitMethod.visitEnd();
                    }
                    iS38 = i115;
                    i114 = i137;
                    str46 = str59;
                    str48 = str56;
                    str47 = str60;
                    str17 = str55;
                    str49 = str58;
                    str51 = str57;
                }
            }
        }
    }

    public final int c() {
        int i = this.a;
        int iS = (s(i + 6) * 2) + i + 8;
        int iS2 = s(iS);
        int iK = iS + 2;
        while (true) {
            int i2 = iS2 - 1;
            if (iS2 <= 0) {
                break;
            }
            int iS3 = s(iK + 6);
            iK += 8;
            while (true) {
                int i3 = iS3 - 1;
                if (iS3 > 0) {
                    iK += k(iK + 2) + 6;
                    iS3 = i3;
                }
            }
            iS2 = i2;
        }
        int iS4 = s(iK);
        int iK2 = iK + 2;
        while (true) {
            int i4 = iS4 - 1;
            if (iS4 <= 0) {
                return iK2 + 2;
            }
            int iS5 = s(iK2 + 6);
            iK2 += 8;
            while (true) {
                int i5 = iS5 - 1;
                if (iS5 > 0) {
                    iK2 += k(iK2 + 2) + 6;
                    iS5 = i5;
                }
            }
            iS4 = i4;
        }
    }

    public final int d(int i, int[] iArr) {
        if (iArr == null || i >= iArr.length || f(iArr[i]) < 67) {
            return -1;
        }
        return s(iArr[i] + 1);
    }

    public final C0964z3 e(C0964z3[] c0964z3Arr, String str, int i, int i2, char[] cArr, int i3, C0621pj[] c0621pjArr) {
        int length = c0964z3Arr.length;
        int i4 = 0;
        while (true) {
            byte[] bArr = this.b;
            if (i4 >= length) {
                C0964z3 c0964z3 = new C0964z3(str);
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                c0964z3.b = new C0321h5(bArr2);
                return c0964z3;
            }
            C0964z3 c0964z4 = c0964z3Arr[i4];
            if (c0964z4.a.equals(str)) {
                C0964z3 c0964z5 = new C0964z3(c0964z4.a);
                byte[] bArr3 = new byte[i2];
                System.arraycopy(bArr, i, bArr3, 0, i2);
                c0964z5.b = new C0321h5(bArr3);
                return c0964z5;
            }
            i4++;
        }
    }

    public final int f(int i) {
        return this.b[i] & 255;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:216:0x0518  */
    /* JADX WARN: Code duplicated, block: B:278:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:280:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:286:0x070b  */
    /* JADX WARN: Code duplicated, block: B:288:0x072a  */
    /* JADX WARN: Code duplicated, block: B:290:0x072e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0731  */
    /* JADX WARN: Code duplicated, block: B:301:0x075d  */
    /* JADX WARN: Code duplicated, block: B:305:0x0772  */
    /* JADX WARN: Code duplicated, block: B:306:0x078b  */
    /* JADX WARN: Code duplicated, block: B:310:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:312:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:313:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:314:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:315:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x0821 A[LOOP:16: B:316:0x081f->B:317:0x0821, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:319:0x083e  */
    /* JADX WARN: Code duplicated, block: B:321:0x0864  */
    /* JADX WARN: Code duplicated, block: B:322:0x0869  */
    /* JADX WARN: Code duplicated, block: B:324:0x0871  */
    /* JADX WARN: Code duplicated, block: B:325:0x0873  */
    /* JADX WARN: Code duplicated, block: B:329:0x0882  */
    /* JADX WARN: Code duplicated, block: B:330:0x0886  */
    /* JADX WARN: Code duplicated, block: B:331:0x088a  */
    /* JADX WARN: Code duplicated, block: B:333:0x08ac A[LOOP:17: B:332:0x08aa->B:333:0x08ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:336:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:338:0x08fc A[LOOP:18: B:337:0x08fa->B:338:0x08fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:340:0x090f  */
    /* JADX WARN: Code duplicated, block: B:342:0x0924  */
    /* JADX WARN: Code duplicated, block: B:343:0x0939  */
    /* JADX WARN: Code duplicated, block: B:345:0x094f  */
    /* JADX WARN: Code duplicated, block: B:346:0x0962  */
    /* JADX WARN: Code duplicated, block: B:347:0x0976  */
    /* JADX WARN: Code duplicated, block: B:348:0x098a  */
    /* JADX WARN: Code duplicated, block: B:351:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:352:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:353:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:355:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:364:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:368:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:481:0x0705 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:146:0x03c7. Please report as an issue. */
    public final void g(Ul ul, Ba ba, int i) {
        C0621pj[] c0621pjArr;
        int i2;
        int i3;
        int[] iArr;
        String strR;
        boolean z;
        int i4;
        int i5;
        int i6;
        int[] iArr2;
        int[] iArr3;
        char[] cArr;
        int i7;
        int i8;
        boolean z2;
        int[] iArr4;
        int i9;
        C0621pj[] c0621pjArr2;
        int i10;
        int iK;
        int[] iArr5;
        C0621pj[] c0621pjArr3;
        int i11;
        int i12;
        String strO;
        String strR2;
        String strR3;
        boolean z3;
        int iS;
        Object[] objArr;
        int i13;
        int i14;
        char[] cArr2;
        int i15;
        int i16;
        C0621pj c0621pj;
        boolean z4;
        int iD;
        int i17;
        int i18;
        int iV;
        int i19;
        int i20;
        C0621pj[] c0621pjArr4;
        int i21;
        C0621pj[] c0621pjArr5;
        int iS2;
        int i22;
        int i23;
        int[] iArr6;
        int[] iArr7;
        C0621pj[] c0621pjArr6;
        byte[] bArr;
        int[] iArr8;
        C0621pj[] c0621pjArr7;
        byte[] bArr2;
        int i24;
        char[] cArr3 = ba.c;
        int iS3 = s(i);
        int iS4 = s(i + 2);
        int iK2 = k(i + 4);
        int i25 = i + 8;
        byte[] bArr3 = this.b;
        if (iK2 > bArr3.length - i25) {
            throw new IllegalArgumentException();
        }
        int i26 = i25 + iK2;
        C0621pj[] c0621pjArr8 = new C0621pj[iK2 + 1];
        ba.g = c0621pjArr8;
        int i27 = i25;
        while (i27 < i26) {
            int i28 = i27 - i25;
            switch (bArr3[i27] & 255) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                case 87:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                case 107:
                case 108:
                case 109:
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                case 115:
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                case ByteOps.LSHL /* 121 */:
                case ByteOps.ISHR /* 122 */:
                case 123:
                case 124:
                case 125:
                case 126:
                case 127:
                case 128:
                case 129:
                case 130:
                case 131:
                case 133:
                case 134:
                case 135:
                case 136:
                case 137:
                case 138:
                case 139:
                case 140:
                case 141:
                case 142:
                case 143:
                case 144:
                case 145:
                case 146:
                case 147:
                case 148:
                case 149:
                case 150:
                case 151:
                case 152:
                case 172:
                case 173:
                case 174:
                case 175:
                case 176:
                case 177:
                case 190:
                case 191:
                case 194:
                case 195:
                    i27++;
                    break;
                case 16:
                case 18:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 169:
                case 188:
                    i27 += 2;
                    break;
                case 17:
                case 19:
                case 20:
                case 132:
                case 178:
                case 179:
                case 180:
                case 181:
                case 182:
                case 183:
                case 184:
                case 187:
                case 189:
                case 192:
                case 193:
                    i27 += 3;
                    break;
                case 153:
                case 154:
                case 155:
                case 156:
                case 157:
                case 158:
                case 159:
                case 160:
                case 161:
                case 162:
                case 163:
                case 164:
                case 165:
                case 166:
                case 167:
                case 168:
                case 198:
                case 199:
                    b(n(i27 + 1) + i28, c0621pjArr8);
                    i27 += 3;
                    break;
                case 170:
                    int i29 = (4 - (i28 & 3)) + i27;
                    b(k(i29) + i28, c0621pjArr8);
                    int iK3 = (k(i29 + 8) - k(i29 + 4)) + 1;
                    i24 = i29 + 12;
                    while (true) {
                        int i30 = iK3 - 1;
                        if (iK3 <= 0) {
                            i27 = i24;
                        } else {
                            b(k(i24) + i28, c0621pjArr8);
                            i24 += 4;
                            iK3 = i30;
                        }
                        break;
                    }
                    break;
                case 171:
                    int i31 = (4 - (i28 & 3)) + i27;
                    b(k(i31) + i28, c0621pjArr8);
                    int iK4 = k(i31 + 4);
                    i24 = i31 + 8;
                    while (true) {
                        int i32 = iK4 - 1;
                        if (iK4 <= 0) {
                            i27 = i24;
                        } else {
                            b(k(i24 + 4) + i28, c0621pjArr8);
                            i24 += 8;
                            iK4 = i32;
                        }
                        break;
                    }
                    break;
                case 185:
                case 186:
                    i27 += 5;
                    break;
                case 196:
                    int i33 = bArr3[i27 + 1] & 255;
                    if (i33 != 132) {
                        if (i33 != 169) {
                            switch (i33) {
                                default:
                                    switch (i33) {
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                            break;
                                        default:
                                            throw new IllegalArgumentException();
                                    }
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                    i27 += 4;
                                    break;
                            }
                        }
                        i27 += 4;
                    } else {
                        i27 += 6;
                    }
                    break;
                case 197:
                    i27 += 4;
                    break;
                case 200:
                case 201:
                case Opcodes.REM_INT_LIT8 /* 220 */:
                    b(k(i27 + 1) + i28, c0621pjArr8);
                    i27 += 5;
                    break;
                case 202:
                case 203:
                case 204:
                case 205:
                case 206:
                case 207:
                case 208:
                case 209:
                case 210:
                case 211:
                case 212:
                case 213:
                case Opcodes.OR_INT_LIT16 /* 214 */:
                case Opcodes.XOR_INT_LIT16 /* 215 */:
                case Opcodes.ADD_INT_LIT8 /* 216 */:
                case Opcodes.RSUB_INT_LIT8 /* 217 */:
                case Opcodes.MUL_INT_LIT8 /* 218 */:
                case Opcodes.DIV_INT_LIT8 /* 219 */:
                    b(s(i27 + 1) + i28, c0621pjArr8);
                    i27 += 3;
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        }
        int iS5 = s(i27);
        int i34 = i27 + 2;
        while (true) {
            int i35 = iS5 - 1;
            int[] iArr9 = this.c;
            if (iS5 > 0) {
                C0621pj c0621pjB = b(s(i34), c0621pjArr8);
                C0621pj c0621pjB2 = b(s(i34 + 2), c0621pjArr8);
                C0621pj c0621pjB3 = b(s(i34 + 4), c0621pjArr8);
                String strR4 = r(iArr9[s(i34 + 6)], cArr3);
                i34 += 8;
                ul.visitTryCatchBlock(c0621pjB, c0621pjB2, c0621pjB3, strR4);
                iS5 = i35;
                i26 = i26;
            } else {
                int i36 = i26;
                int iS6 = s(i34);
                int i37 = i34 + 2;
                int[] iArrQ = null;
                boolean z5 = true;
                int i38 = 0;
                int[] iArrQ2 = null;
                int i39 = 0;
                C0964z3 c0964z3 = null;
                int i40 = 0;
                int i41 = 0;
                while (true) {
                    int i42 = iS6 - 1;
                    if (iS6 > 0) {
                        String strR5 = r(i37, cArr3);
                        int iK5 = k(i37 + 2);
                        int i43 = i37 + 6;
                        if (!AttLocalVariableTable.ATTRIBUTE_NAME.equals(strR5)) {
                            iArr6 = iArrQ;
                            iArr7 = iArr9;
                            if (AttLocalVariableTypeTable.ATTRIBUTE_NAME.equals(strR5)) {
                                c0621pjArr7 = c0621pjArr8;
                                i43 = i43;
                                i41 = i43;
                                bArr2 = bArr3;
                                i36 = i36;
                                iArrQ = iArr6;
                                iArr8 = iArr7;
                            } else if (AttLineNumberTable.ATTRIBUTE_NAME.equals(strR5)) {
                                if ((ba.b & 2) == 0) {
                                    int iS7 = s(i43);
                                    int i44 = i37 + 8;
                                    while (true) {
                                        int i45 = iS7 - 1;
                                        if (iS7 > 0) {
                                            int iS8 = s(i44);
                                            int iS9 = s(i44 + 2);
                                            int i46 = i44 + 4;
                                            C0621pj c0621pj2 = c0621pjArr8[iS8];
                                            if (c0621pj2 == null) {
                                                if (c0621pj2 == null) {
                                                    c0621pjArr8[iS8] = new C0621pj();
                                                }
                                                C0621pj c0621pj3 = c0621pjArr8[iS8];
                                                c0621pj3.a = (short) (c0621pj3.a | 1);
                                            }
                                            C0621pj c0621pj4 = c0621pjArr8[iS8];
                                            short s = c0621pj4.a;
                                            if ((s & 128) == 0) {
                                                c0621pj4.a = (short) (s | 128);
                                                c0621pj4.b = (short) iS9;
                                                c0621pjArr8 = c0621pjArr8;
                                                bArr3 = bArr3;
                                            } else {
                                                if (c0621pj4.c == null) {
                                                    c0621pj4.c = new int[4];
                                                }
                                                int[] iArr10 = c0621pj4.c;
                                                int i47 = iArr10[0] + 1;
                                                iArr10[0] = i47;
                                                if (i47 >= iArr10.length) {
                                                    int[] iArr11 = new int[iArr10.length + 4];
                                                    System.arraycopy(iArr10, 0, iArr11, 0, iArr10.length);
                                                    c0621pj4.c = iArr11;
                                                }
                                                c0621pj4.c[i47] = iS9;
                                            }
                                            i44 = i46;
                                            iS7 = i45;
                                            c0621pjArr8 = c0621pjArr8;
                                            bArr3 = bArr3;
                                        }
                                    }
                                }
                                c0621pjArr6 = c0621pjArr8;
                                bArr = bArr3;
                                iArrQ = iArr6;
                                iArr8 = iArr7;
                                c0621pjArr7 = c0621pjArr6;
                                bArr2 = bArr;
                            } else {
                                c0621pjArr6 = c0621pjArr8;
                                bArr = bArr3;
                                if ("RuntimeVisibleTypeAnnotations".equals(strR5)) {
                                    iArrQ = q(ul, ba, i43, true);
                                    iArr8 = iArr7;
                                    c0621pjArr7 = c0621pjArr6;
                                    bArr2 = bArr;
                                } else {
                                    if ("RuntimeInvisibleTypeAnnotations".equals(strR5)) {
                                        iArrQ2 = q(ul, ba, i43, false);
                                    } else if ("StackMapTable".equals(strR5)) {
                                        if ((ba.b & 4) == 0) {
                                            i38 = i37 + 8;
                                            i39 = i43 + iK5;
                                        }
                                    } else if (!"StackMap".equals(strR5)) {
                                        iArr8 = iArr7;
                                        c0621pjArr7 = c0621pjArr6;
                                        i43 = i43;
                                        i36 = i36;
                                        bArr2 = bArr;
                                        C0964z3 c0964z3E = e(ba.a, strR5, i43, iK5, cArr3, i, c0621pjArr7);
                                        c0964z3E.c = c0964z3;
                                        c0964z3 = c0964z3E;
                                        iArrQ = iArr6;
                                    } else if ((ba.b & 4) == 0) {
                                        i38 = i37 + 8;
                                        i39 = i43 + iK5;
                                        i43 = i43;
                                        i36 = i36;
                                        iArrQ = iArr6;
                                        iArr8 = iArr7;
                                        c0621pjArr7 = c0621pjArr6;
                                        bArr2 = bArr;
                                        z5 = false;
                                    }
                                    iArrQ = iArr6;
                                    iArr8 = iArr7;
                                    c0621pjArr7 = c0621pjArr6;
                                    bArr2 = bArr;
                                }
                            }
                        } else if ((ba.b & 2) == 0) {
                            int iS10 = s(i43);
                            int i48 = i37 + 8;
                            while (true) {
                                int i49 = iS10 - 1;
                                if (iS10 > 0) {
                                    int iS11 = s(i48);
                                    C0621pj c0621pj5 = c0621pjArr8[iS11];
                                    if (c0621pj5 == null) {
                                        if (c0621pj5 == null) {
                                            c0621pjArr8[iS11] = new C0621pj();
                                        }
                                        C0621pj c0621pj6 = c0621pjArr8[iS11];
                                        c0621pj6.a = (short) (c0621pj6.a | 1);
                                    }
                                    int iS12 = s(i48 + 2) + iS11;
                                    C0621pj c0621pj7 = c0621pjArr8[iS12];
                                    if (c0621pj7 == null) {
                                        if (c0621pj7 == null) {
                                            c0621pjArr8[iS12] = new C0621pj();
                                        }
                                        C0621pj c0621pj8 = c0621pjArr8[iS12];
                                        c0621pj8.a = (short) (c0621pj8.a | 1);
                                    }
                                    i48 += 10;
                                    iS10 = i49;
                                    iArrQ = iArrQ;
                                    iArr9 = iArr9;
                                } else {
                                    iArr8 = iArr9;
                                    c0621pjArr7 = c0621pjArr8;
                                    i43 = i43;
                                    i40 = i43;
                                    bArr2 = bArr3;
                                    i36 = i36;
                                }
                            }
                        } else {
                            iArr6 = iArrQ;
                            iArr7 = iArr9;
                            c0621pjArr6 = c0621pjArr8;
                            bArr = bArr3;
                            iArrQ = iArr6;
                            iArr8 = iArr7;
                            c0621pjArr7 = c0621pjArr6;
                            bArr2 = bArr;
                        }
                        i37 = i43 + iK5;
                        iArr9 = iArr8;
                        c0621pjArr8 = c0621pjArr7;
                        bArr3 = bArr2;
                        iS6 = i42;
                        i36 = i36;
                    } else {
                        int[] iArr12 = iArrQ;
                        int[] iArr13 = iArr9;
                        C0621pj[] c0621pjArr9 = c0621pjArr8;
                        byte[] bArr4 = bArr3;
                        int i50 = i36;
                        C0964z3 c0964z4 = c0964z3;
                        boolean z6 = (ba.b & 8) != 0;
                        if (i38 != 0) {
                            ba.m = -1;
                            ba.n = 0;
                            ba.o = 0;
                            ba.p = 0;
                            Object[] objArr2 = new Object[iS4];
                            ba.q = objArr2;
                            ba.r = 0;
                            ba.s = new Object[iS3];
                            if (z6) {
                                String str = ba.f;
                                if ((ba.d & 8) != 0) {
                                    i22 = 0;
                                } else if ("<init>".equals(ba.e)) {
                                    objArr2[0] = 6;
                                    i22 = 1;
                                } else {
                                    objArr2[0] = o(this.a + 2, ba.c);
                                    i22 = 1;
                                }
                                int i51 = 1;
                                while (true) {
                                    int i52 = i51 + 1;
                                    char cCharAt = str.charAt(i51);
                                    if (cCharAt == 'F') {
                                        objArr2[i22] = 2;
                                        i51 = i52;
                                        i22++;
                                    } else if (cCharAt != 'L') {
                                        if (cCharAt == 'S' || cCharAt == 'I') {
                                            i23 = i22 + 1;
                                            objArr2[i22] = 1;
                                        } else if (cCharAt == 'J') {
                                            i23 = i22 + 1;
                                            objArr2[i22] = 4;
                                        } else if (cCharAt == 'Z') {
                                            i23 = i22 + 1;
                                            objArr2[i22] = 1;
                                        } else if (cCharAt != '[') {
                                            switch (cCharAt) {
                                                case 'B':
                                                case 'C':
                                                    i23 = i22 + 1;
                                                    objArr2[i22] = 1;
                                                    break;
                                                case 'D':
                                                    i23 = i22 + 1;
                                                    objArr2[i22] = 3;
                                                    break;
                                            }
                                            ba.o = i22;
                                        } else {
                                            while (str.charAt(i52) == '[') {
                                                i52++;
                                            }
                                            if (str.charAt(i52) == 'L') {
                                                do {
                                                    i52++;
                                                } while (str.charAt(i52) != ';');
                                            }
                                            i23 = i22 + 1;
                                            i52++;
                                            objArr2[i22] = str.substring(i51, i52);
                                        }
                                        i51 = i52;
                                        i22 = i23;
                                    } else {
                                        int i53 = i52;
                                        while (str.charAt(i53) != ';') {
                                            i53++;
                                        }
                                        i51 = i53 + 1;
                                        objArr2[i22] = str.substring(i52, i53);
                                        i22++;
                                    }
                                }
                            }
                            int i54 = i38;
                            while (true) {
                                i2 = i39;
                                if (i54 < i2 - 2) {
                                    if (bArr4[i54] != 8 || (iS2 = s(i54 + 1)) < 0 || iS2 >= iK2) {
                                        c0621pjArr5 = c0621pjArr9;
                                    } else if ((bArr4[i25 + iS2] & 255) == 187) {
                                        c0621pjArr5 = c0621pjArr9;
                                        b(iS2, c0621pjArr5);
                                    } else {
                                        c0621pjArr5 = c0621pjArr9;
                                    }
                                    i54++;
                                    c0621pjArr9 = c0621pjArr5;
                                    i39 = i2;
                                } else {
                                    c0621pjArr = c0621pjArr9;
                                }
                            }
                        } else {
                            c0621pjArr = c0621pjArr9;
                            i2 = i39;
                        }
                        if (!z6 || (ba.b & 256) == 0) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            ul.visitFrame(-1, iS4, null, 0, null);
                        }
                        int[] iArr14 = iArr12;
                        int iD2 = d(i3, iArr14);
                        int[] iArr15 = iArrQ2;
                        int iD3 = d(i3, iArr15);
                        int i55 = (ba.b & 256) == 0 ? 33 : 0;
                        int iD4 = iD2;
                        int i56 = iD3;
                        int i57 = i25;
                        boolean z7 = false;
                        int i58 = 0;
                        int i59 = 0;
                        while (true) {
                            int i60 = i50;
                            if (i57 >= i60) {
                                int i61 = iS3;
                                int i62 = iS4;
                                int i63 = iK2;
                                C0621pj[] c0621pjArr10 = c0621pjArr;
                                int[] iArr16 = iArr15;
                                char[] cArr4 = cArr3;
                                int[] iArr17 = iArr14;
                                C0621pj c0621pj9 = c0621pjArr10[i63];
                                if (c0621pj9 != null) {
                                    ul.visitLabel(c0621pj9);
                                }
                                int i64 = i40;
                                if (i64 != 0 && (ba.b & 2) == 0) {
                                    int i65 = i41;
                                    if (i65 != 0) {
                                        int iS13 = s(i65) * 3;
                                        int[] iArr18 = new int[iS13];
                                        int i66 = i65 + 2;
                                        while (iS13 > 0) {
                                            iArr18[iS13 - 1] = i66 + 6;
                                            iArr18[iS13 - 2] = s(i66 + 8);
                                            iS13 -= 3;
                                            iArr18[iS13] = s(i66);
                                            i66 += 10;
                                        }
                                        iArr = iArr18;
                                    } else {
                                        iArr = null;
                                    }
                                    int iS14 = s(i64);
                                    int i67 = i64 + 2;
                                    while (true) {
                                        int i68 = iS14 - 1;
                                        if (iS14 > 0) {
                                            int iS15 = s(i67);
                                            int iS16 = s(i67 + 2);
                                            String strR6 = r(i67 + 4, cArr4);
                                            String strR7 = r(i67 + 6, cArr4);
                                            int iS17 = s(i67 + 8);
                                            int i69 = i67 + 10;
                                            if (iArr == null) {
                                                strR = null;
                                                break;
                                                break;
                                            }
                                            int i70 = 0;
                                            while (true) {
                                                if (i70 >= iArr.length) {
                                                    strR = null;
                                                    break;
                                                } else {
                                                    if (iArr[i70] == iS15 && iArr[i70 + 1] == iS17) {
                                                        strR = r(iArr[i70 + 2], cArr4);
                                                        break;
                                                    }
                                                    i70 += 3;
                                                }
                                            }
                                            ul.visitLocalVariable(strR6, strR7, strR, c0621pjArr10[iS15], c0621pjArr10[iS15 + iS16], iS17);
                                            iS14 = i68;
                                            i67 = i69;
                                        }
                                    }
                                }
                                int i71 = 65;
                                if (iArr17 != null) {
                                    int length = iArr17.length;
                                    int i72 = 0;
                                    while (i72 < length) {
                                        int i73 = iArr17[i72];
                                        int iF = f(i73);
                                        if (iF == 64 || iF == i71) {
                                            int iP = p(ba, i73);
                                            j(ul.visitLocalVariableAnnotation(ba.h, ba.i, ba.j, ba.k, ba.l, r(iP, cArr4), true), iP + 2, true, cArr4);
                                        }
                                        i72++;
                                        i71 = 65;
                                    }
                                }
                                if (iArr16 != null) {
                                    for (int i74 : iArr16) {
                                        int iF2 = f(i74);
                                        if (iF2 == 64 || iF2 == 65) {
                                            int iP2 = p(ba, i74);
                                            j(ul.visitLocalVariableAnnotation(ba.h, ba.i, ba.j, ba.k, ba.l, r(iP2, cArr4), false), iP2 + 2, true, cArr4);
                                        }
                                    }
                                }
                                C0964z3 c0964z5 = c0964z4;
                                while (c0964z5 != null) {
                                    C0964z3 c0964z6 = c0964z5.c;
                                    c0964z5.c = null;
                                    ul.visitAttribute(c0964z5);
                                    c0964z5 = c0964z6;
                                }
                                ul.visitMaxs(i61, i62);
                                return;
                            }
                            int i75 = i57 - i25;
                            int i76 = iS3;
                            C0621pj[] c0621pjArr11 = c0621pjArr;
                            C0621pj c0621pj10 = c0621pjArr11[i75];
                            int i77 = iS4;
                            if (c0621pj10 != null) {
                                i4 = iK2;
                                boolean z8 = (ba.b & 2) == 0;
                                ul.visitLabel(c0621pj10);
                                if (!z8 || (c0621pj10.a & 128) == 0) {
                                    z = z7;
                                } else {
                                    ul.visitLineNumber(c0621pj10.b & 65535, c0621pj10);
                                    if (c0621pj10.c != null) {
                                        int i78 = 1;
                                        while (true) {
                                            int[] iArr19 = c0621pj10.c;
                                            z = z7;
                                            if (i78 <= iArr19[0]) {
                                                ul.visitLineNumber(iArr19[i78], c0621pj10);
                                                i78++;
                                                z7 = z;
                                            }
                                        }
                                    } else {
                                        z = z7;
                                    }
                                }
                            } else {
                                z = z7;
                                i4 = iK2;
                            }
                            int i79 = i38;
                            while (i79 != 0) {
                                int i80 = ba.m;
                                if (i80 == i75 || i80 == -1) {
                                    if (i80 != -1) {
                                        if (!z5 || z6) {
                                            iArr15 = iArr15;
                                            iArr14 = iArr14;
                                            i18 = 64;
                                            ul.visitFrame(-1, ba.o, ba.q, ba.r, ba.s);
                                        } else {
                                            i18 = 64;
                                            iArr15 = iArr15;
                                            iArr14 = iArr14;
                                            ul.visitFrame(ba.n, ba.p, ba.q, ba.r, ba.s);
                                        }
                                        z = false;
                                    } else {
                                        i60 = i60;
                                        i57 = i57;
                                        iArr15 = iArr15;
                                        iArr14 = iArr14;
                                        cArr3 = cArr3;
                                        i18 = 64;
                                    }
                                    if (i79 < i2) {
                                        char[] cArr5 = ba.c;
                                        C0621pj[] c0621pjArr12 = ba.g;
                                        if (z5) {
                                            int i81 = i79 + 1;
                                            int i82 = bArr4[i79] & 255;
                                            i20 = 0;
                                            iV = i81;
                                            i19 = i82;
                                        } else {
                                            ba.m = -1;
                                            iV = i79;
                                            i19 = Config.RETURN_CODE_CANCEL;
                                            i20 = 0;
                                        }
                                        ba.p = i20;
                                        if (i19 < i18) {
                                            ba.n = 3;
                                            ba.r = i20;
                                            c0621pjArr4 = c0621pjArr12;
                                            i21 = 1;
                                        } else if (i19 < 128) {
                                            int i83 = i19 - 64;
                                            c0621pjArr4 = c0621pjArr12;
                                            int iV2 = v(iV, ba.s, 0, cArr5, c0621pjArr4);
                                            ba.n = 4;
                                            ba.r = 1;
                                            iV = iV2;
                                            i19 = i83;
                                            i21 = 1;
                                        } else {
                                            c0621pjArr4 = c0621pjArr12;
                                            if (i19 < 247) {
                                                throw new IllegalArgumentException();
                                            }
                                            int iS18 = s(iV);
                                            int i84 = iV + 2;
                                            if (i19 == 247) {
                                                i21 = 1;
                                                int iV3 = v(i84, ba.s, 0, cArr5, c0621pjArr4);
                                                ba.n = 4;
                                                ba.r = 1;
                                                iV = iV3;
                                            } else {
                                                i21 = 1;
                                                if (i19 >= 248 && i19 < 251) {
                                                    ba.n = 2;
                                                    int i85 = 251 - i19;
                                                    ba.p = i85;
                                                    ba.o -= i85;
                                                    ba.r = 0;
                                                } else if (i19 == 251) {
                                                    ba.n = 3;
                                                    ba.r = 0;
                                                } else if (i19 < 255) {
                                                    int i86 = i19 - 251;
                                                    int i87 = i86;
                                                    iV = i84;
                                                    int i88 = z6 ? ba.o : 0;
                                                    while (i87 > 0) {
                                                        iV = v(iV, ba.q, i88, cArr5, c0621pjArr4);
                                                        i87--;
                                                        i86 = i86;
                                                        i88++;
                                                        cArr5 = cArr5;
                                                    }
                                                    int i89 = i86;
                                                    ba.n = 1;
                                                    ba.p = i89;
                                                    ba.o += i89;
                                                    ba.r = 0;
                                                } else {
                                                    int iS19 = s(i84);
                                                    int iV4 = iV + 4;
                                                    ba.n = 0;
                                                    ba.p = iS19;
                                                    ba.o = iS19;
                                                    for (int i90 = 0; i90 < iS19; i90++) {
                                                        iV4 = v(iV4, ba.q, i90, cArr5, c0621pjArr4);
                                                    }
                                                    int iS20 = s(iV4);
                                                    iV = iV4 + 2;
                                                    ba.r = iS20;
                                                    for (int i91 = 0; i91 < iS20; i91++) {
                                                        iV = v(iV, ba.s, i91, cArr5, c0621pjArr4);
                                                    }
                                                }
                                                iV = i84;
                                            }
                                            i19 = iS18;
                                        }
                                        int i92 = i19 + i21 + ba.m;
                                        ba.m = i92;
                                        b(i92, c0621pjArr4);
                                        i79 = iV;
                                    } else {
                                        i79 = 0;
                                    }
                                } else {
                                    i5 = i60;
                                    i6 = i57;
                                    iArr2 = iArr15;
                                    iArr3 = iArr14;
                                    cArr = cArr3;
                                    i38 = i79;
                                    if (z) {
                                        if ((ba.b & 8) != 0) {
                                            ul.visitFrame(256, 0, null, 0, null);
                                        }
                                        z = false;
                                    }
                                    i7 = bArr4[i6] & 255;
                                    switch (i7) {
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case ByteOps.LSHL /* 121 */:
                                        case ByteOps.ISHR /* 122 */:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                        case 140:
                                        case 141:
                                        case 142:
                                        case 143:
                                        case 144:
                                        case 145:
                                        case 146:
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        case 151:
                                        case 152:
                                        case 172:
                                        case 173:
                                        case 174:
                                        case 175:
                                        case 176:
                                        case 177:
                                        case 190:
                                        case 191:
                                        case 194:
                                        case 195:
                                            z6 = z6;
                                            cArr = cArr;
                                            ul.visitInsn(i7);
                                            i8 = i6 + 1;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null || i58 >= iArr4.length || iD4 > i75) {
                                                boolean z9 = z2;
                                                iD = i56;
                                                i17 = i59;
                                                while (iArr2 != null && i17 < iArr2.length && iD <= i75) {
                                                    if (iD == i75) {
                                                        int iP3 = p(ba, iArr2[i17]);
                                                        j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP3, cArr), false), iP3 + 2, true, cArr);
                                                    }
                                                    i17++;
                                                    iD = d(i17, iArr2);
                                                    i8 = i8;
                                                    i75 = i75;
                                                }
                                                i56 = iD;
                                                i59 = i17;
                                                i58 = i58;
                                                iArr14 = iArr4;
                                                c0621pjArr = c0621pjArr11;
                                                cArr3 = cArr;
                                                z6 = z6;
                                                i57 = i8;
                                                iS3 = i76;
                                                iS4 = i77;
                                                i50 = i5;
                                                z7 = z9;
                                                iD4 = iD4;
                                                iArr15 = iArr2;
                                                iK2 = i4;
                                            } else {
                                                if (iD4 == i75) {
                                                    int iP4 = p(ba, iArr4[i58]);
                                                    boolean z10 = z2;
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP4, cArr), true), iP4 + 2, true, cArr);
                                                    i58++;
                                                    iD4 = d(i58, iArr4);
                                                    z2 = z10;
                                                } else {
                                                    boolean z11 = z2;
                                                    i58++;
                                                    iD4 = d(i58, iArr4);
                                                    z2 = z11;
                                                }
                                                if (iArr4 != null) {
                                                }
                                                boolean z12 = z2;
                                                iD = i56;
                                                i17 = i59;
                                                while (iArr2 != null) {
                                                    if (iD == i75) {
                                                        int iP5 = p(ba, iArr2[i17]);
                                                        j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP5, cArr), false), iP5 + 2, true, cArr);
                                                    }
                                                    i17++;
                                                    iD = d(i17, iArr2);
                                                    i8 = i8;
                                                    i75 = i75;
                                                }
                                                i56 = iD;
                                                i59 = i17;
                                                i58 = i58;
                                                iArr14 = iArr4;
                                                c0621pjArr = c0621pjArr11;
                                                cArr3 = cArr;
                                                z6 = z6;
                                                i57 = i8;
                                                iS3 = i76;
                                                iS4 = i77;
                                                i50 = i5;
                                                z7 = z12;
                                                iD4 = iD4;
                                                iArr15 = iArr2;
                                                iK2 = i4;
                                            }
                                            break;
                                        case 16:
                                        case 188:
                                            cArr = cArr;
                                            ul.visitIntInsn(i7, bArr4[i6 + 1]);
                                            i8 = i6 + 2;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z13 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP6 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP6, cArr), false), iP6 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z13;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 17:
                                            z6 = z6;
                                            cArr = cArr;
                                            ul.visitIntInsn(i7, n(i6 + 1));
                                            i8 = i6 + 3;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z14 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP7 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP7, cArr), false), iP7 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z14;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 18:
                                            cArr = cArr;
                                            ul.visitLdcInsn(h(bArr4[i6 + 1] & 255, cArr));
                                            i8 = i6 + 2;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z15 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP8 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP8, cArr), false), iP8 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z15;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 19:
                                        case 20:
                                            cArr = cArr;
                                            ul.visitLdcInsn(h(s(i6 + 1), cArr));
                                            i8 = i6 + 3;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z16 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP9 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP9, cArr), false), iP9 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z16;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 169:
                                            z6 = z6;
                                            cArr = cArr;
                                            ul.visitVarInsn(i7, bArr4[i6 + 1] & 255);
                                            i8 = i6 + 2;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z17 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP10 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP10, cArr), false), iP10 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z17;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                            int i93 = i7 - 26;
                                            ul.visitVarInsn((i93 >> 2) + 21, i93 & 3);
                                            i8 = i6 + 1;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z18 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP11 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP11, cArr), false), iP11 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z18;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                            int i94 = i7 - 59;
                                            ul.visitVarInsn((i94 >> 2) + 54, i94 & 3);
                                            i8 = i6 + 1;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z19 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP12 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP12, cArr), false), iP12 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z19;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 132:
                                            cArr = cArr;
                                            ul.visitIincInsn(bArr4[i6 + 1] & 255, bArr4[i6 + 2]);
                                            i8 = i6 + 3;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z110 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP13 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP13, cArr), false), iP13 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z110;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                        case 160:
                                        case 161:
                                        case 162:
                                        case 163:
                                        case 164:
                                        case 165:
                                        case 166:
                                        case 167:
                                        case 168:
                                        case 198:
                                        case 199:
                                            cArr = cArr;
                                            ul.visitJumpInsn(i7, c0621pjArr11[n(i6 + 1) + i75]);
                                            i8 = i6 + 3;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z111 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP14 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP14, cArr), false), iP14 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z111;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 170:
                                            z6 = z6;
                                            cArr = cArr;
                                            int i95 = (4 - (i75 & 3)) + i6;
                                            C0621pj c0621pj11 = c0621pjArr11[k(i95) + i75];
                                            int iK6 = k(i95 + 4);
                                            int iK7 = k(i95 + 8);
                                            i8 = i95 + 12;
                                            i9 = (iK7 - iK6) + 1;
                                            c0621pjArr2 = new C0621pj[i9];
                                            for (i10 = 0; i10 < i9; i10++) {
                                                c0621pjArr2[i10] = c0621pjArr11[k(i8) + i75];
                                                i8 += 4;
                                            }
                                            ul.visitTableSwitchInsn(iK6, iK7, c0621pj11, c0621pjArr2);
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z112 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP15 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP15, cArr), false), iP15 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z112;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 171:
                                            z6 = z6;
                                            cArr = cArr;
                                            int i96 = (4 - (i75 & 3)) + i6;
                                            C0621pj c0621pj12 = c0621pjArr11[k(i96) + i75];
                                            iK = k(i96 + 4);
                                            i8 = i96 + 8;
                                            iArr5 = new int[iK];
                                            c0621pjArr3 = new C0621pj[iK];
                                            for (i11 = 0; i11 < iK; i11++) {
                                                iArr5[i11] = k(i8);
                                                c0621pjArr3[i11] = c0621pjArr11[k(i8 + 4) + i75];
                                                i8 += 8;
                                            }
                                            ul.visitLookupSwitchInsn(c0621pj12, iArr5, c0621pjArr3);
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z113 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP16 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP16, cArr), false), iP16 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z113;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 178:
                                        case 179:
                                        case 180:
                                        case 181:
                                        case 182:
                                        case 183:
                                        case 184:
                                        case 185:
                                            z6 = z6;
                                            cArr = cArr;
                                            i12 = iArr13[s(i6 + 1)];
                                            int i97 = iArr13[s(i12 + 2)];
                                            strO = o(i12, cArr);
                                            strR2 = r(i97, cArr);
                                            strR3 = r(i97 + 2, cArr);
                                            if (i7 < 182) {
                                                ul.visitFieldInsn(i7, strO, strR2, strR3);
                                            } else {
                                                if (bArr4[i12 - 1] == 11) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                ul.visitMethodInsn(i7, strO, strR2, strR3, z3);
                                            }
                                            if (i7 == 185) {
                                                i8 = i6 + 5;
                                            } else {
                                                i8 = i6 + 3;
                                            }
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z114 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP17 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP17, cArr), false), iP17 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z114;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 186:
                                            int i98 = iArr13[s(i6 + 1)];
                                            int i99 = iArr13[s(i98 + 2)];
                                            String strR8 = r(i99, cArr);
                                            String strR9 = r(i99 + 2, cArr);
                                            int i100 = this.f[s(i98)];
                                            Dg dg = (Dg) h(s(i100), cArr);
                                            iS = s(i100 + 2);
                                            objArr = new Object[iS];
                                            i13 = i100 + 4;
                                            i14 = 0;
                                            while (i14 < iS) {
                                                objArr[i14] = h(s(i13), cArr);
                                                i13 += 2;
                                                i14++;
                                                z6 = z6;
                                            }
                                            z6 = z6;
                                            ul.visitInvokeDynamicInsn(strR8, strR9, dg, objArr);
                                            i8 = i6 + 5;
                                            cArr = cArr;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z115 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP18 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP18, cArr), false), iP18 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z115;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 187:
                                        case 189:
                                        case 192:
                                        case 193:
                                            cArr2 = cArr;
                                            ul.visitTypeInsn(i7, o(i6 + 1, cArr2));
                                            i8 = i6 + 3;
                                            cArr = cArr2;
                                            z6 = z6;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z116 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP19 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP19, cArr), false), iP19 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z116;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 196:
                                            cArr2 = cArr;
                                            i15 = bArr4[i6 + 1] & 255;
                                            if (i15 == 132) {
                                                ul.visitIincInsn(s(i6 + 2), n(i6 + 4));
                                                i8 = i6 + 6;
                                            } else {
                                                ul.visitVarInsn(i15, s(i6 + 2));
                                                i8 = i6 + 4;
                                            }
                                            cArr = cArr2;
                                            z6 = z6;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z117 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP110 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP110, cArr), false), iP110 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z117;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 197:
                                            cArr2 = cArr;
                                            ul.visitMultiANewArrayInsn(o(i6 + 1, cArr2), bArr4[i6 + 3] & 255);
                                            i8 = i6 + 4;
                                            cArr = cArr2;
                                            z6 = z6;
                                            iD4 = iD4;
                                            i58 = i58;
                                            z2 = z;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z118 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP111 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP111, cArr), false), iP111 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z118;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 200:
                                        case 201:
                                            ul.visitJumpInsn(i7 - i55, c0621pjArr11[k(i6 + 1) + i75]);
                                            i8 = i6 + 5;
                                            z2 = z;
                                            cArr = cArr;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z119 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP112 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP112, cArr), false), iP112 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z119;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case 202:
                                        case 203:
                                        case 204:
                                        case 205:
                                        case 206:
                                        case 207:
                                        case 208:
                                        case 209:
                                        case 210:
                                        case 211:
                                        case 212:
                                        case 213:
                                        case Opcodes.OR_INT_LIT16 /* 214 */:
                                        case Opcodes.XOR_INT_LIT16 /* 215 */:
                                        case Opcodes.ADD_INT_LIT8 /* 216 */:
                                        case Opcodes.RSUB_INT_LIT8 /* 217 */:
                                        case Opcodes.MUL_INT_LIT8 /* 218 */:
                                        case Opcodes.DIV_INT_LIT8 /* 219 */:
                                            if (i7 < 218) {
                                                i16 = i7 - 49;
                                            } else {
                                                i16 = i7 - 20;
                                            }
                                            c0621pj = c0621pjArr11[s(i6 + 1) + i75];
                                            if (i16 != 167 || i16 == 168) {
                                                ul.visitJumpInsn(i16 + 33, c0621pj);
                                                z4 = z;
                                            } else {
                                                ul.visitJumpInsn(i16 < 167 ? ((i16 + 1) ^ 1) - 1 : i16 ^ 1, b(i75 + 3, c0621pjArr11));
                                                ul.visitJumpInsn(200, c0621pj);
                                                z4 = true;
                                            }
                                            i8 = i6 + 3;
                                            z2 = z4;
                                            cArr = cArr;
                                            iArr4 = iArr3;
                                            if (iArr4 != null) {
                                            }
                                            boolean z1110 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP113 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP113, cArr), false), iP113 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z1110;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        case Opcodes.REM_INT_LIT8 /* 220 */:
                                            ul.visitJumpInsn(200, c0621pjArr11[k(i6 + 1) + i75]);
                                            i8 = i6 + 5;
                                            z6 = z6;
                                            iD4 = iD4;
                                            i58 = i58;
                                            cArr = cArr;
                                            iArr4 = iArr3;
                                            z2 = true;
                                            if (iArr4 != null) {
                                            }
                                            boolean z1111 = z2;
                                            iD = i56;
                                            i17 = i59;
                                            while (iArr2 != null) {
                                                if (iD == i75) {
                                                    int iP114 = p(ba, iArr2[i17]);
                                                    j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP114, cArr), false), iP114 + 2, true, cArr);
                                                }
                                                i17++;
                                                iD = d(i17, iArr2);
                                                i8 = i8;
                                                i75 = i75;
                                            }
                                            i56 = iD;
                                            i59 = i17;
                                            i58 = i58;
                                            iArr14 = iArr4;
                                            c0621pjArr = c0621pjArr11;
                                            cArr3 = cArr;
                                            z6 = z6;
                                            i57 = i8;
                                            iS3 = i76;
                                            iS4 = i77;
                                            i50 = i5;
                                            z7 = z1111;
                                            iD4 = iD4;
                                            iArr15 = iArr2;
                                            iK2 = i4;
                                            break;
                                        default:
                                            throw new AssertionError();
                                    }
                                }
                            }
                            i5 = i60;
                            i6 = i57;
                            iArr2 = iArr15;
                            iArr3 = iArr14;
                            cArr = cArr3;
                            i38 = i79;
                            if (z) {
                                if ((ba.b & 8) != 0) {
                                    ul.visitFrame(256, 0, null, 0, null);
                                }
                                z = false;
                            }
                            i7 = bArr4[i6] & 255;
                            switch (i7) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 46:
                                case 47:
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                case 85:
                                case 86:
                                case 87:
                                case 88:
                                case 89:
                                case 90:
                                case 91:
                                case 92:
                                case 93:
                                case 94:
                                case 95:
                                case 96:
                                case 97:
                                case 98:
                                case 99:
                                case 100:
                                case 101:
                                case 102:
                                case 103:
                                case 104:
                                case 105:
                                case 106:
                                case 107:
                                case 108:
                                case 109:
                                case 110:
                                case 111:
                                case 112:
                                case 113:
                                case 114:
                                case 115:
                                case 116:
                                case 117:
                                case 118:
                                case 119:
                                case 120:
                                case ByteOps.LSHL /* 121 */:
                                case ByteOps.ISHR /* 122 */:
                                case 123:
                                case 124:
                                case 125:
                                case 126:
                                case 127:
                                case 128:
                                case 129:
                                case 130:
                                case 131:
                                case 133:
                                case 134:
                                case 135:
                                case 136:
                                case 137:
                                case 138:
                                case 139:
                                case 140:
                                case 141:
                                case 142:
                                case 143:
                                case 144:
                                case 145:
                                case 146:
                                case 147:
                                case 148:
                                case 149:
                                case 150:
                                case 151:
                                case 152:
                                case 172:
                                case 173:
                                case 174:
                                case 175:
                                case 176:
                                case 177:
                                case 190:
                                case 191:
                                case 194:
                                case 195:
                                    z6 = z6;
                                    cArr = cArr;
                                    ul.visitInsn(i7);
                                    i8 = i6 + 1;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1112 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP115 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP115, cArr), false), iP115 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1112;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 16:
                                case 188:
                                    cArr = cArr;
                                    ul.visitIntInsn(i7, bArr4[i6 + 1]);
                                    i8 = i6 + 2;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1113 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP116 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP116, cArr), false), iP116 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1113;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 17:
                                    z6 = z6;
                                    cArr = cArr;
                                    ul.visitIntInsn(i7, n(i6 + 1));
                                    i8 = i6 + 3;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1114 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP117 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP117, cArr), false), iP117 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1114;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 18:
                                    cArr = cArr;
                                    ul.visitLdcInsn(h(bArr4[i6 + 1] & 255, cArr));
                                    i8 = i6 + 2;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1115 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP118 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP118, cArr), false), iP118 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1115;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 19:
                                case 20:
                                    cArr = cArr;
                                    ul.visitLdcInsn(h(s(i6 + 1), cArr));
                                    i8 = i6 + 3;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1116 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP119 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP119, cArr), false), iP119 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1116;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 54:
                                case 55:
                                case 56:
                                case 57:
                                case 58:
                                case 169:
                                    z6 = z6;
                                    cArr = cArr;
                                    ul.visitVarInsn(i7, bArr4[i6 + 1] & 255);
                                    i8 = i6 + 2;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1117 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1110 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1110, cArr), false), iP1110 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1117;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                case 44:
                                case 45:
                                    int i910 = i7 - 26;
                                    ul.visitVarInsn((i910 >> 2) + 21, i910 & 3);
                                    i8 = i6 + 1;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1118 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1111 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1111, cArr), false), iP1111 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1118;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 59:
                                case 60:
                                case 61:
                                case 62:
                                case 63:
                                case 64:
                                case 65:
                                case 66:
                                case 67:
                                case 68:
                                case 69:
                                case 70:
                                case 71:
                                case 72:
                                case 73:
                                case 74:
                                case 75:
                                case 76:
                                case 77:
                                case 78:
                                    int i911 = i7 - 59;
                                    ul.visitVarInsn((i911 >> 2) + 54, i911 & 3);
                                    i8 = i6 + 1;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z1119 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1112 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1112, cArr), false), iP1112 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z1119;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 132:
                                    cArr = cArr;
                                    ul.visitIincInsn(bArr4[i6 + 1] & 255, bArr4[i6 + 2]);
                                    i8 = i6 + 3;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11110 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1113 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1113, cArr), false), iP1113 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11110;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 153:
                                case 154:
                                case 155:
                                case 156:
                                case 157:
                                case 158:
                                case 159:
                                case 160:
                                case 161:
                                case 162:
                                case 163:
                                case 164:
                                case 165:
                                case 166:
                                case 167:
                                case 168:
                                case 198:
                                case 199:
                                    cArr = cArr;
                                    ul.visitJumpInsn(i7, c0621pjArr11[n(i6 + 1) + i75]);
                                    i8 = i6 + 3;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11111 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1114 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1114, cArr), false), iP1114 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11111;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 170:
                                    z6 = z6;
                                    cArr = cArr;
                                    int i912 = (4 - (i75 & 3)) + i6;
                                    C0621pj c0621pj13 = c0621pjArr11[k(i912) + i75];
                                    int iK8 = k(i912 + 4);
                                    int iK9 = k(i912 + 8);
                                    i8 = i912 + 12;
                                    i9 = (iK9 - iK8) + 1;
                                    c0621pjArr2 = new C0621pj[i9];
                                    while (i10 < i9) {
                                        c0621pjArr2[i10] = c0621pjArr11[k(i8) + i75];
                                        i8 += 4;
                                    }
                                    ul.visitTableSwitchInsn(iK8, iK9, c0621pj13, c0621pjArr2);
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11112 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1115 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1115, cArr), false), iP1115 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11112;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 171:
                                    z6 = z6;
                                    cArr = cArr;
                                    int i913 = (4 - (i75 & 3)) + i6;
                                    C0621pj c0621pj14 = c0621pjArr11[k(i913) + i75];
                                    iK = k(i913 + 4);
                                    i8 = i913 + 8;
                                    iArr5 = new int[iK];
                                    c0621pjArr3 = new C0621pj[iK];
                                    while (i11 < iK) {
                                        iArr5[i11] = k(i8);
                                        c0621pjArr3[i11] = c0621pjArr11[k(i8 + 4) + i75];
                                        i8 += 8;
                                    }
                                    ul.visitLookupSwitchInsn(c0621pj14, iArr5, c0621pjArr3);
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11113 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1116 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1116, cArr), false), iP1116 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11113;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 178:
                                case 179:
                                case 180:
                                case 181:
                                case 182:
                                case 183:
                                case 184:
                                case 185:
                                    z6 = z6;
                                    cArr = cArr;
                                    i12 = iArr13[s(i6 + 1)];
                                    int i914 = iArr13[s(i12 + 2)];
                                    strO = o(i12, cArr);
                                    strR2 = r(i914, cArr);
                                    strR3 = r(i914 + 2, cArr);
                                    if (i7 < 182) {
                                        ul.visitFieldInsn(i7, strO, strR2, strR3);
                                    } else {
                                        if (bArr4[i12 - 1] == 11) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        ul.visitMethodInsn(i7, strO, strR2, strR3, z3);
                                    }
                                    if (i7 == 185) {
                                        i8 = i6 + 5;
                                    } else {
                                        i8 = i6 + 3;
                                    }
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11114 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1117 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1117, cArr), false), iP1117 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11114;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 186:
                                    int i915 = iArr13[s(i6 + 1)];
                                    int i916 = iArr13[s(i915 + 2)];
                                    String strR10 = r(i916, cArr);
                                    String strR11 = r(i916 + 2, cArr);
                                    int i101 = this.f[s(i915)];
                                    Dg dg2 = (Dg) h(s(i101), cArr);
                                    iS = s(i101 + 2);
                                    objArr = new Object[iS];
                                    i13 = i101 + 4;
                                    i14 = 0;
                                    while (i14 < iS) {
                                        objArr[i14] = h(s(i13), cArr);
                                        i13 += 2;
                                        i14++;
                                        z6 = z6;
                                    }
                                    z6 = z6;
                                    ul.visitInvokeDynamicInsn(strR10, strR11, dg2, objArr);
                                    i8 = i6 + 5;
                                    cArr = cArr;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11115 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1118 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1118, cArr), false), iP1118 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11115;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 187:
                                case 189:
                                case 192:
                                case 193:
                                    cArr2 = cArr;
                                    ul.visitTypeInsn(i7, o(i6 + 1, cArr2));
                                    i8 = i6 + 3;
                                    cArr = cArr2;
                                    z6 = z6;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11116 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP1119 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP1119, cArr), false), iP1119 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11116;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 196:
                                    cArr2 = cArr;
                                    i15 = bArr4[i6 + 1] & 255;
                                    if (i15 == 132) {
                                        ul.visitIincInsn(s(i6 + 2), n(i6 + 4));
                                        i8 = i6 + 6;
                                    } else {
                                        ul.visitVarInsn(i15, s(i6 + 2));
                                        i8 = i6 + 4;
                                    }
                                    cArr = cArr2;
                                    z6 = z6;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11117 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP11110 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP11110, cArr), false), iP11110 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11117;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 197:
                                    cArr2 = cArr;
                                    ul.visitMultiANewArrayInsn(o(i6 + 1, cArr2), bArr4[i6 + 3] & 255);
                                    i8 = i6 + 4;
                                    cArr = cArr2;
                                    z6 = z6;
                                    iD4 = iD4;
                                    i58 = i58;
                                    z2 = z;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11118 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP11111 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP11111, cArr), false), iP11111 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11118;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 200:
                                case 201:
                                    ul.visitJumpInsn(i7 - i55, c0621pjArr11[k(i6 + 1) + i75]);
                                    i8 = i6 + 5;
                                    z2 = z;
                                    cArr = cArr;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z11119 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP11112 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP11112, cArr), false), iP11112 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z11119;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case 202:
                                case 203:
                                case 204:
                                case 205:
                                case 206:
                                case 207:
                                case 208:
                                case 209:
                                case 210:
                                case 211:
                                case 212:
                                case 213:
                                case Opcodes.OR_INT_LIT16 /* 214 */:
                                case Opcodes.XOR_INT_LIT16 /* 215 */:
                                case Opcodes.ADD_INT_LIT8 /* 216 */:
                                case Opcodes.RSUB_INT_LIT8 /* 217 */:
                                case Opcodes.MUL_INT_LIT8 /* 218 */:
                                case Opcodes.DIV_INT_LIT8 /* 219 */:
                                    if (i7 < 218) {
                                        i16 = i7 - 49;
                                    } else {
                                        i16 = i7 - 20;
                                    }
                                    c0621pj = c0621pjArr11[s(i6 + 1) + i75];
                                    if (i16 != 167) {
                                        ul.visitJumpInsn(i16 + 33, c0621pj);
                                        z4 = z;
                                    } else {
                                        ul.visitJumpInsn(i16 + 33, c0621pj);
                                        z4 = z;
                                    }
                                    i8 = i6 + 3;
                                    z2 = z4;
                                    cArr = cArr;
                                    iArr4 = iArr3;
                                    if (iArr4 != null) {
                                    }
                                    boolean z111110 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP11113 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP11113, cArr), false), iP11113 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z111110;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                case Opcodes.REM_INT_LIT8 /* 220 */:
                                    ul.visitJumpInsn(200, c0621pjArr11[k(i6 + 1) + i75]);
                                    i8 = i6 + 5;
                                    z6 = z6;
                                    iD4 = iD4;
                                    i58 = i58;
                                    cArr = cArr;
                                    iArr4 = iArr3;
                                    z2 = true;
                                    if (iArr4 != null) {
                                    }
                                    boolean z111111 = z2;
                                    iD = i56;
                                    i17 = i59;
                                    while (iArr2 != null) {
                                        if (iD == i75) {
                                            int iP11114 = p(ba, iArr2[i17]);
                                            j(ul.visitInsnAnnotation(ba.h, ba.i, r(iP11114, cArr), false), iP11114 + 2, true, cArr);
                                        }
                                        i17++;
                                        iD = d(i17, iArr2);
                                        i8 = i8;
                                        i75 = i75;
                                    }
                                    i56 = iD;
                                    i59 = i17;
                                    i58 = i58;
                                    iArr14 = iArr4;
                                    c0621pjArr = c0621pjArr11;
                                    cArr3 = cArr;
                                    z6 = z6;
                                    i57 = i8;
                                    iS3 = i76;
                                    iS4 = i77;
                                    i50 = i5;
                                    z7 = z111111;
                                    iD4 = iD4;
                                    iArr15 = iArr2;
                                    iK2 = i4;
                                    break;
                                default:
                                    throw new AssertionError();
                            }
                        }
                    }
                }
            }
        }
    }

    public final Object h(int i, char[] cArr) {
        int[] iArr = this.c;
        int i2 = iArr[i];
        byte[] bArr = this.b;
        byte b = bArr[i2 - 1];
        switch (b) {
            case 3:
                return Integer.valueOf(k(i2));
            case 4:
                return Float.valueOf(Float.intBitsToFloat(k(i2)));
            case 5:
                return Long.valueOf(l(i2));
            case 6:
                return Double.valueOf(Double.longBitsToDouble(l(i2)));
            case 7:
                String strR = r(i2, cArr);
                return new Kw(strR.charAt(0) == '[' ? 9 : 12, 0, strR.length(), strR);
            case 8:
                return r(i2, cArr);
            default:
                switch (b) {
                    case 15:
                        int iF = f(i2);
                        int i3 = iArr[s(i2 + 1)];
                        int i4 = iArr[s(i3 + 2)];
                        return new Dg(iF, o(i3, cArr), r(i4, cArr), r(i4 + 2, cArr), bArr[i3 - 1] == 11);
                    case 16:
                        String strR2 = r(i2, cArr);
                        return new Kw(11, 0, strR2.length(), strR2);
                    case 17:
                        C0432ka[] c0432kaArr = this.e;
                        C0432ka c0432ka = c0432kaArr[i];
                        if (c0432ka != null) {
                            return c0432ka;
                        }
                        int i5 = iArr[s(i2 + 2)];
                        String strR3 = r(i5, cArr);
                        String strR4 = r(i5 + 2, cArr);
                        int i6 = this.f[s(i2)];
                        Dg dg = (Dg) h(s(i6), cArr);
                        int iS = s(i6 + 2);
                        Object[] objArr = new Object[iS];
                        int i7 = i6 + 4;
                        for (int i8 = 0; i8 < iS; i8++) {
                            objArr[i8] = h(s(i7), cArr);
                            i7 += 2;
                        }
                        C0432ka c0432ka2 = new C0432ka(strR3, strR4, dg, objArr);
                        c0432kaArr[i] = c0432ka2;
                        return c0432ka2;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021e  */
    public final int i(A1 a1, int i, String str, char[] cArr) {
        byte[] bArr = this.b;
        int i2 = 0;
        if (a1 == null) {
            int i3 = bArr[i] & 255;
            if (i3 == 64) {
                return j(null, i + 3, true, cArr);
            }
            if (i3 != 91) {
                return i3 != 101 ? i + 3 : i + 5;
            }
            return j(null, i + 1, false, cArr);
        }
        int i4 = i + 1;
        int i5 = bArr[i] & 255;
        if (i5 == 64) {
            String strR = r(i4, cArr);
            B1 b1 = (B1) a1;
            b1.e++;
            boolean z = b1.b;
            Tu tu = b1.a;
            C0321h5 c0321h5 = b1.c;
            if (z) {
                c0321h5.k(tu.i(str));
            }
            c0321h5.f(64, tu.i(strR));
            c0321h5.k(0);
            return j(new B1(tu, true, c0321h5, null), i + 3, true, cArr);
        }
        if (i5 != 70) {
            int[] iArr = this.c;
            if (i5 == 83) {
                a1.a(str, Short.valueOf((short) k(iArr[s(i4)])));
            } else if (i5 == 99) {
                String strR2 = r(i4, cArr);
                a1.a(str, Kw.d(strR2, 0, strR2.length()));
            } else {
                if (i5 == 101) {
                    String strR3 = r(i4, cArr);
                    String strR4 = r(i + 3, cArr);
                    B1 b2 = (B1) a1;
                    b2.e++;
                    boolean z2 = b2.b;
                    C0321h5 c0321h6 = b2.c;
                    Tu tu2 = b2.a;
                    if (z2) {
                        c0321h6.k(tu2.i(str));
                    }
                    c0321h6.f(101, tu2.i(strR3));
                    c0321h6.k(tu2.i(strR4));
                    return i + 5;
                }
                if (i5 == 115) {
                    a1.a(str, r(i4, cArr));
                } else if (i5 == 73 || i5 == 74) {
                    a1.a(str, h(s(i4), cArr));
                } else if (i5 == 90) {
                    a1.a(str, k(iArr[s(i4)]) == 0 ? Boolean.FALSE : Boolean.TRUE);
                } else {
                    if (i5 == 91) {
                        int iS = s(i4);
                        int i6 = i + 3;
                        if (iS == 0) {
                            return j(a1.b(str), i4, false, cArr);
                        }
                        int i7 = bArr[i6] & 255;
                        if (i7 == 70) {
                            float[] fArr = new float[iS];
                            while (i2 < iS) {
                                fArr[i2] = Float.intBitsToFloat(k(iArr[s(i6 + 1)]));
                                i6 += 3;
                                i2++;
                            }
                            a1.a(str, fArr);
                        } else if (i7 == 83) {
                            short[] sArr = new short[iS];
                            while (i2 < iS) {
                                sArr[i2] = (short) k(iArr[s(i6 + 1)]);
                                i6 += 3;
                                i2++;
                            }
                            a1.a(str, sArr);
                        } else if (i7 == 90) {
                            boolean[] zArr = new boolean[iS];
                            for (int i8 = 0; i8 < iS; i8++) {
                                zArr[i8] = k(iArr[s(i6 + 1)]) != 0;
                                i6 += 3;
                            }
                            a1.a(str, zArr);
                        } else if (i7 == 73) {
                            int[] iArr2 = new int[iS];
                            while (i2 < iS) {
                                iArr2[i2] = k(iArr[s(i6 + 1)]);
                                i6 += 3;
                                i2++;
                            }
                            a1.a(str, iArr2);
                        } else if (i7 != 74) {
                            switch (i7) {
                                case 66:
                                    byte[] bArr2 = new byte[iS];
                                    while (i2 < iS) {
                                        bArr2[i2] = (byte) k(iArr[s(i6 + 1)]);
                                        i6 += 3;
                                        i2++;
                                    }
                                    a1.a(str, bArr2);
                                    break;
                                case 67:
                                    char[] cArr2 = new char[iS];
                                    while (i2 < iS) {
                                        cArr2[i2] = (char) k(iArr[s(i6 + 1)]);
                                        i6 += 3;
                                        i2++;
                                    }
                                    a1.a(str, cArr2);
                                    break;
                                case 68:
                                    double[] dArr = new double[iS];
                                    while (i2 < iS) {
                                        dArr[i2] = Double.longBitsToDouble(l(iArr[s(i6 + 1)]));
                                        i6 += 3;
                                        i2++;
                                    }
                                    a1.a(str, dArr);
                                    break;
                                default:
                                    return j(a1.b(str), i4, false, cArr);
                            }
                        } else {
                            long[] jArr = new long[iS];
                            while (i2 < iS) {
                                jArr[i2] = l(iArr[s(i6 + 1)]);
                                i6 += 3;
                                i2++;
                            }
                            a1.a(str, jArr);
                        }
                        return i6;
                    }
                    switch (i5) {
                        case 66:
                            a1.a(str, Byte.valueOf((byte) k(iArr[s(i4)])));
                            break;
                        case 67:
                            a1.a(str, Character.valueOf((char) k(iArr[s(i4)])));
                            break;
                        case 68:
                            a1.a(str, h(s(i4), cArr));
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                }
            }
        } else {
            a1.a(str, h(s(i4), cArr));
        }
        return i + 3;
    }

    public final int j(A1 a1, int i, boolean z, char[] cArr) {
        int iS = s(i);
        int i2 = i + 2;
        if (!z) {
            while (true) {
                int i3 = iS - 1;
                if (iS <= 0) {
                    break;
                }
                i2 = i(a1, i2, null, cArr);
                iS = i3;
            }
        } else {
            while (true) {
                int i4 = iS - 1;
                if (iS <= 0) {
                    break;
                }
                i2 = i(a1, i2 + 2, r(i2, cArr), cArr);
                iS = i4;
            }
        }
        if (a1 != null) {
            a1.c();
        }
        return i2;
    }

    public final int k(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final long l(int i) {
        return (((long) k(i)) << 32) | (((long) k(i + 4)) & 4294967295L);
    }

    public final void m(Ul ul, Ba ba, int i, boolean z) {
        int iJ = i + 1;
        int i2 = this.b[i] & 255;
        ul.visitAnnotableParameterCount(i2, z);
        char[] cArr = ba.c;
        for (int i3 = 0; i3 < i2; i3++) {
            int iS = s(iJ);
            iJ += 2;
            while (true) {
                int i4 = iS - 1;
                if (iS > 0) {
                    iJ = j(ul.visitParameterAnnotation(i3, r(iJ, cArr), z), iJ + 2, true, cArr);
                    iS = i4;
                }
            }
        }
    }

    public final short n(int i) {
        byte[] bArr = this.b;
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    public final String o(int i, char[] cArr) {
        return r(this.c[s(i)], cArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    public final int p(Ba ba, int i) {
        int i2;
        int i3;
        int iK = k(i);
        int i4 = iK >>> 24;
        if (i4 != 0 && i4 != 1) {
            switch (i4) {
                case 16:
                case 17:
                case 18:
                case 23:
                    i2 = iK & (-256);
                    i3 = i + 3;
                    break;
                case 19:
                case 20:
                case 21:
                    i2 = iK & (-16777216);
                    i3 = i + 1;
                    break;
                case 22:
                    i2 = iK & RectSnap.VERTICAL_MASK;
                    i3 = i + 2;
                    break;
                default:
                    switch (i4) {
                        case 64:
                        case 65:
                            i2 = iK & (-16777216);
                            int iS = s(i + 1);
                            i3 = i + 3;
                            ba.j = new C0621pj[iS];
                            ba.k = new C0621pj[iS];
                            ba.l = new int[iS];
                            for (int i5 = 0; i5 < iS; i5++) {
                                int iS2 = s(i3);
                                int iS3 = s(i3 + 2);
                                int iS4 = s(i3 + 4);
                                i3 += 6;
                                ba.j[i5] = b(iS2, ba.g);
                                ba.k[i5] = b(iS2 + iS3, ba.g);
                                ba.l[i5] = iS4;
                            }
                            break;
                        case 66:
                            i2 = iK & (-256);
                            i3 = i + 3;
                            break;
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                            i2 = iK & (-16777216);
                            i3 = i + 3;
                            break;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            i2 = iK & (-16776961);
                            i3 = i + 4;
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                    break;
            }
        } else {
            i2 = iK & RectSnap.VERTICAL_MASK;
            i3 = i + 2;
        }
        ba.h = i2;
        int iF = f(i3);
        ba.i = iF == 0 ? null : new Mw(this.b, i3);
        return (iF * 2) + i3 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d A[FALL_THROUGH] */
    public final int[] q(Ul ul, Ba ba, int i, boolean z) {
        int i2;
        char[] cArr = ba.c;
        int iS = s(i);
        int[] iArr = new int[iS];
        int iJ = i + 2;
        for (int i3 = 0; i3 < iS; i3++) {
            iArr[i3] = iJ;
            int iK = k(iJ);
            int i4 = iK >>> 24;
            if (i4 != 23) {
                switch (i4) {
                    default:
                        switch (i4) {
                            case 64:
                            case 65:
                                int iS2 = s(iJ + 1);
                                i2 = iJ + 3;
                                while (true) {
                                    int i5 = iS2 - 1;
                                    if (iS2 > 0) {
                                        int iS3 = s(i2);
                                        int iS4 = s(i2 + 2);
                                        i2 += 6;
                                        b(iS3, ba.g);
                                        b(iS3 + iS4, ba.g);
                                        iS2 = i5;
                                    }
                                    break;
                                }
                                break;
                            case 66:
                            case 67:
                            case 68:
                            case 69:
                            case 70:
                                break;
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                                i2 = iJ + 4;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    case 16:
                    case 17:
                    case 18:
                        i2 = iJ + 3;
                        break;
                }
            } else {
                i2 = iJ + 3;
            }
            int iF = f(i2);
            if (i4 == 66) {
                Mw mw = iF != 0 ? new Mw(this.b, i2) : null;
                int iM = V0.m(iF, 2, 1, i2);
                iJ = j(ul.visitTryCatchAnnotation(iK & (-256), mw, r(iM, cArr), z), iM + 2, true, cArr);
            } else {
                iJ = j(null, V0.m(iF, 2, 3, i2), true, cArr);
            }
        }
        return iArr;
    }

    public final String r(int i, char[] cArr) {
        int iS = s(i);
        if (i == 0 || iS == 0) {
            return null;
        }
        return t(iS, cArr);
    }

    public final int s(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    public final String t(int i, char[] cArr) {
        String[] strArr = this.d;
        String str = strArr[i];
        if (str != null) {
            return str;
        }
        int i2 = this.c[i];
        String strU = u(cArr, i2 + 2, s(i2));
        strArr[i] = strU;
        return strU;
    }

    public final String u(char[] cArr, int i, int i2) {
        int i3;
        int i4 = i2 + i;
        int i5 = 0;
        while (i < i4) {
            int i6 = i + 1;
            byte[] bArr = this.b;
            byte b = bArr[i];
            if ((b & MidiToneConstants.MIDI_NOTE_OFF) == 0) {
                cArr[i5] = (char) (b & 127);
                i5++;
                i = i6;
            } else {
                if ((b & 224) == 192) {
                    i3 = i5 + 1;
                    i += 2;
                    cArr[i5] = (char) (((b & 31) << 6) + (bArr[i6] & 63));
                } else {
                    i3 = i5 + 1;
                    int i7 = i + 2;
                    i += 3;
                    cArr[i5] = (char) (((b & 15) << 12) + ((bArr[i6] & 63) << 6) + (bArr[i7] & 63));
                }
                i5 = i3;
            }
        }
        return new String(cArr, 0, i5);
    }

    public final int v(int i, Object[] objArr, int i2, char[] cArr, C0621pj[] c0621pjArr) {
        int i3 = i + 1;
        switch (this.b[i] & 255) {
            case 0:
                objArr[i2] = 0;
                return i3;
            case 1:
                objArr[i2] = 1;
                return i3;
            case 2:
                objArr[i2] = 2;
                return i3;
            case 3:
                objArr[i2] = 3;
                return i3;
            case 4:
                objArr[i2] = 4;
                return i3;
            case 5:
                objArr[i2] = 5;
                return i3;
            case 6:
                objArr[i2] = 6;
                return i3;
            case 7:
                objArr[i2] = o(i3, cArr);
                break;
            case 8:
                objArr[i2] = b(s(i3), c0621pjArr);
                break;
            default:
                throw new IllegalArgumentException();
        }
        return i + 3;
    }
}
