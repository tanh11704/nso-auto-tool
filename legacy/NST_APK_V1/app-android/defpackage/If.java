package defpackage;

import com.android.dx.cf.code.ByteOps;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: Frame.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class If {
    public C0621pj a;
    public int[] b;
    public int[] c;
    public int[] d;
    public int[] e;
    public short f;
    public short g;
    public int h;
    public int[] i;

    public If(C0621pj c0621pj) {
        this.a = c0621pj;
    }

    public static int c(Tu tu, Object obj) {
        int iL;
        int i;
        if (obj instanceof Integer) {
            iL = ((Integer) obj).intValue();
            i = 4194304;
        } else {
            if (obj instanceof String) {
                String str = (String) obj;
                char c = str.charAt(0) == '[' ? '\t' : '\f';
                int length = str.length();
                return d(tu, c == '\n' ? str.substring(0 - 1, length + 1) : c == '\f' ? V0.r("L", str.substring(0, length), ";") : str.substring(0, length), 0);
            }
            C0621pj c0621pj = (C0621pj) obj;
            if ((c0621pj.a & 4) != 0) {
                iL = tu.m(c0621pj.d, "");
                i = 12582912;
            } else {
                if (tu.o == null) {
                    tu.o = new Tu.b[16];
                    tu.n = new Tu.b[16];
                }
                int iIdentityHashCode = System.identityHashCode(c0621pj);
                Tu.b[] bVarArr = tu.o;
                Tu.b bVar = bVarArr[iIdentityHashCode % bVarArr.length];
                while (bVar != null && bVar.b != c0621pj) {
                    bVar = bVar.c;
                }
                if (bVar == null) {
                    int i2 = tu.m;
                    Tu.b[] bVarArr2 = tu.o;
                    if (i2 > (bVarArr2.length * 3) / 4) {
                        int length2 = (bVarArr2.length * 2) + 1;
                        Tu.b[] bVarArr3 = new Tu.b[length2];
                        for (int i3 = r3 - 1; i3 >= 0; i3--) {
                            Tu.b bVar2 = tu.o[i3];
                            while (bVar2 != null) {
                                int iIdentityHashCode2 = System.identityHashCode(bVar2.b) % length2;
                                Tu.b bVar3 = bVar2.c;
                                bVar2.c = bVarArr3[iIdentityHashCode2];
                                bVarArr3[iIdentityHashCode2] = bVar2;
                                bVar2 = bVar3;
                            }
                        }
                        tu.o = bVarArr3;
                    }
                    int i4 = tu.m;
                    Tu.b[] bVarArr4 = tu.n;
                    if (i4 == bVarArr4.length) {
                        Tu.b[] bVarArr5 = new Tu.b[bVarArr4.length * 2];
                        System.arraycopy(bVarArr4, 0, bVarArr5, 0, bVarArr4.length);
                        tu.n = bVarArr5;
                    }
                    int i5 = tu.m;
                    bVar = new Tu.b(i5, c0621pj);
                    Tu.b[] bVarArr6 = tu.o;
                    int length3 = iIdentityHashCode % bVarArr6.length;
                    bVar.c = bVarArr6[length3];
                    bVarArr6[length3] = bVar;
                    Tu.b[] bVarArr7 = tu.n;
                    tu.m = i5 + 1;
                    bVarArr7[i5] = bVar;
                }
                int i6 = bVar.a;
                int i7 = (130 + i6) & ReverbSourceControl.DISCONNECT;
                Tu.a aVarN = tu.n(i7);
                while (true) {
                    if (aVarN == null) {
                        iL = tu.l(new Tu.a(tu.k, 130, "", i6, i7));
                        break;
                    }
                    if (aVarN.b == 130 && aVarN.h == i7 && aVarN.f == i6 && aVarN.e.equals("")) {
                        iL = aVarN.a;
                        break;
                    }
                    aVarN = aVarN.i;
                }
                i = 16777216;
            }
        }
        return iL | i;
    }

    public static int d(Tu tu, String str, int i) {
        char cCharAt = str.charAt(i);
        int iK = 4194306;
        if (cCharAt == 'F') {
            return 4194306;
        }
        if (cCharAt == 'L') {
            return tu.k(str.substring(i + 1, str.length() - 1)) | 8388608;
        }
        if (cCharAt != 'S') {
            if (cCharAt == 'V') {
                return 0;
            }
            if (cCharAt != 'I') {
                if (cCharAt == 'J') {
                    return 4194308;
                }
                if (cCharAt != 'Z') {
                    if (cCharAt == '[') {
                        int i2 = i + 1;
                        while (str.charAt(i2) == '[') {
                            i2++;
                        }
                        char cCharAt2 = str.charAt(i2);
                        if (cCharAt2 != 'F') {
                            if (cCharAt2 == 'L') {
                                iK = tu.k(str.substring(i2 + 1, str.length() - 1)) | 8388608;
                            } else if (cCharAt2 == 'S') {
                                iK = 4194316;
                            } else if (cCharAt2 == 'Z') {
                                iK = 4194313;
                            } else if (cCharAt2 == 'I') {
                                iK = 4194305;
                            } else if (cCharAt2 != 'J') {
                                switch (cCharAt2) {
                                    case 'B':
                                        iK = 4194314;
                                        break;
                                    case 'C':
                                        iK = 4194315;
                                        break;
                                    case 'D':
                                        iK = 4194307;
                                        break;
                                    default:
                                        throw new IllegalArgumentException(P5.l("Invalid descriptor fragment: ", str.substring(i2)));
                                }
                            } else {
                                iK = 4194308;
                            }
                        }
                        return ((i2 - i) << 26) | iK;
                    }
                    switch (cCharAt) {
                        case 'B':
                        case 'C':
                            break;
                        case 'D':
                            return 4194307;
                        default:
                            throw new IllegalArgumentException(P5.l("Invalid descriptor: ", str.substring(i)));
                    }
                }
            }
        }
        return 4194305;
    }

    public static boolean h(Tu tu, int i, int[] iArr, int i2) {
        int iMin;
        int iK;
        long j;
        long j2;
        int i3;
        int i4 = i;
        int i5 = iArr[i2];
        if (i5 == i4) {
            return false;
        }
        if ((67108863 & i4) == 4194309) {
            if (i5 == 4194309) {
                return false;
            }
            i4 = 4194309;
        }
        if (i5 == 0) {
            iArr[i2] = i4;
            return true;
        }
        int i6 = i5 & (-67108864);
        int i7 = 4194304;
        if (i6 != 0 || (i5 & 62914560) == 8388608) {
            if (i4 == 4194309) {
                return false;
            }
            String strReplace = "java/lang/Object";
            if ((i4 & (-4194304)) != ((-4194304) & i5)) {
                int i8 = i4 & (-67108864);
                if (i8 != 0 || (i4 & 62914560) == 8388608) {
                    if (i8 != 0 && (i4 & 62914560) != 8388608) {
                        i8 -= 67108864;
                    }
                    if (i6 != 0 && (i5 & 62914560) != 8388608) {
                        i6 -= 67108864;
                    }
                    iMin = Math.min(i8, i6) | 8388608;
                    iK = tu.k("java/lang/Object");
                    i7 = iMin | iK;
                }
            } else if ((i5 & 62914560) == 8388608) {
                int i9 = (i4 & (-67108864)) | 8388608;
                int i10 = i4 & 1048575;
                int i11 = 1048575 & i5;
                tu.getClass();
                if (i10 < i11) {
                    j = i10;
                    j2 = i11;
                } else {
                    j = i11;
                    j2 = i10;
                }
                long j3 = j | (j2 << 32);
                int i12 = (i10 + i11 + 131) & ReverbSourceControl.DISCONNECT;
                Tu.a aVarN = tu.n(i12);
                while (true) {
                    if (aVarN == null) {
                        Tu.a[] aVarArr = tu.l;
                        String str = aVarArr[i10].e;
                        String str2 = aVarArr[i11].e;
                        tu.a.getClass();
                        ClassLoader classLoader = C0068a9.class.getClassLoader();
                        try {
                            Class<?> cls = Class.forName(str.replace('/', '.'), false, classLoader);
                            try {
                                Class<?> cls2 = Class.forName(str2.replace('/', '.'), false, classLoader);
                                if (cls.isAssignableFrom(cls2)) {
                                    strReplace = str;
                                } else if (cls2.isAssignableFrom(cls)) {
                                    strReplace = str2;
                                } else if (!cls.isInterface() && !cls2.isInterface()) {
                                    do {
                                        cls = cls.getSuperclass();
                                    } while (!cls.isAssignableFrom(cls2));
                                    strReplace = cls.getName().replace('.', '/');
                                }
                                int iK2 = tu.k(strReplace);
                                Tu.a aVar = new Tu.a(tu.k, 131, i12, j3);
                                tu.o(aVar);
                                aVar.g = iK2;
                                i3 = iK2;
                                break;
                            } catch (ClassNotFoundException e) {
                                throw new TypeNotPresentException(str2, e);
                            }
                        } catch (ClassNotFoundException e2) {
                            throw new TypeNotPresentException(str, e2);
                        }
                    }
                    if (aVarN.b == 131 && aVarN.h == i12 && aVarN.f == j3) {
                        i3 = aVarN.g;
                        break;
                    }
                    aVarN = aVarN.i;
                }
                i7 = i9 | i3;
            } else {
                iMin = ((i4 & (-67108864)) - 67108864) | 8388608;
                iK = tu.k("java/lang/Object");
                i7 = iMin | iK;
            }
        } else if (i5 == 4194309) {
            if ((i4 & (-67108864)) == 0 && (i4 & 62914560) != 8388608) {
                i4 = 4194304;
            }
            i7 = i4;
        }
        if (i7 == i5) {
            return false;
        }
        iArr[i2] = i7;
        return true;
    }

    public final void a(Vl vl) {
        int i;
        int[] iArr = this.b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            while (true) {
                if (i3 >= iArr.length) {
                    break loop0;
                }
                int i5 = iArr[i3];
                i3 += (i5 == 4194308 || i5 == 4194307) ? 2 : 1;
                i = i5 == 4194304 ? i + 1 : 0;
            }
            i4 += i + 1;
        }
        int[] iArr2 = this.c;
        int i6 = 0;
        int i7 = 0;
        while (i6 < iArr2.length) {
            int i8 = iArr2[i6];
            i6 += (i8 == 4194308 || i8 == 4194307) ? 2 : 1;
            i7++;
        }
        vl.f(this.a.d, i4, i7);
        int i9 = 3;
        int i10 = 0;
        while (true) {
            int i11 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            int i12 = iArr[i10];
            i10 += (i12 == 4194308 || i12 == 4194307) ? 2 : 1;
            vl.T[i9] = i12;
            i4 = i11;
            i9++;
        }
        while (true) {
            int i13 = i7 - 1;
            if (i7 <= 0) {
                vl.e();
                return;
            }
            int i14 = iArr2[i2];
            i2 += (i14 == 4194308 || i14 == 4194307) ? 2 : 1;
            vl.T[i9] = i14;
            i9++;
            i7 = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:103:0x02da  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:121:0x0354  */
    /* JADX WARN: Code duplicated, block: B:122:0x035b  */
    /* JADX WARN: Code duplicated, block: B:123:0x035f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0366  */
    public void b(int i, int i2, Tu.a aVar, Tu tu) {
        switch (i) {
            case 0:
                return;
            case 1:
                m(4194309);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
                m(4194305);
                return;
            case 9:
            case 10:
                m(4194308);
                m(4194304);
                return;
            case 11:
            case 12:
            case 13:
                m(4194306);
                return;
            case 14:
            case 15:
                m(4194307);
                m(4194304);
                return;
            case 18:
                int i3 = aVar.b;
                switch (i3) {
                    case 3:
                        m(4194305);
                        return;
                    case 4:
                        m(4194306);
                        return;
                    case 5:
                        m(4194308);
                        m(4194304);
                        return;
                    case 6:
                        m(4194307);
                        m(4194304);
                        return;
                    case 7:
                        m(tu.k("java/lang/Class") | 8388608);
                        return;
                    case 8:
                        m(tu.k("java/lang/String") | 8388608);
                        return;
                    default:
                        switch (i3) {
                            case 15:
                                m(tu.k("java/lang/invoke/MethodHandle") | 8388608);
                                return;
                            case 16:
                                m(tu.k("java/lang/invoke/MethodType") | 8388608);
                                return;
                            case 17:
                                n(tu, aVar.e);
                                return;
                            default:
                                throw new AssertionError();
                        }
                }
            default:
                switch (i) {
                    case 21:
                        m(4194305);
                        return;
                    case 22:
                        m(4194308);
                        m(4194304);
                        return;
                    case 23:
                        m(4194306);
                        return;
                    case 24:
                        m(4194307);
                        m(4194304);
                        return;
                    case 25:
                        m(g(i2));
                        return;
                    default:
                        switch (i) {
                            case 46:
                            case 51:
                            case 52:
                            case 53:
                                k(2);
                                m(4194305);
                                return;
                            case 47:
                                k(2);
                                m(4194308);
                                m(4194304);
                                return;
                            case 48:
                                k(2);
                                m(4194306);
                                return;
                            case 49:
                                k(2);
                                m(4194307);
                                m(4194304);
                                return;
                            case 50:
                                k(1);
                                int iJ = j();
                                if (iJ != 4194309) {
                                    iJ -= 67108864;
                                }
                                m(iJ);
                                return;
                            case 54:
                            case 56:
                            case 58:
                                p(i2, j());
                                if (i2 > 0) {
                                    int i4 = i2 - 1;
                                    int iG = g(i4);
                                    if (iG == 4194308 || iG == 4194307) {
                                        p(i4, 4194304);
                                        return;
                                    }
                                    int i5 = iG & 62914560;
                                    if (i5 == 20971520 || i5 == 25165824) {
                                        p(i4, iG | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 55:
                            case 57:
                                k(1);
                                p(i2, j());
                                p(i2 + 1, 4194304);
                                if (i2 > 0) {
                                    int i6 = i2 - 1;
                                    int iG2 = g(i6);
                                    if (iG2 == 4194308 || iG2 == 4194307) {
                                        p(i6, 4194304);
                                        return;
                                    }
                                    int i7 = iG2 & 62914560;
                                    if (i7 == 20971520 || i7 == 25165824) {
                                        p(i6, iG2 | 1048576);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                switch (i) {
                                    case 79:
                                    case 81:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                        k(3);
                                        return;
                                    case 80:
                                    case 82:
                                        k(4);
                                        return;
                                    case 87:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 170:
                                    case 171:
                                    case 172:
                                    case 174:
                                    case 176:
                                    case 191:
                                    case 194:
                                    case 195:
                                        break;
                                    case 88:
                                    case 159:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                    case 173:
                                    case 175:
                                        k(2);
                                        return;
                                    case 89:
                                        int iJ2 = j();
                                        m(iJ2);
                                        m(iJ2);
                                        return;
                                    case 90:
                                        int iJ3 = j();
                                        int iJ4 = j();
                                        m(iJ3);
                                        m(iJ4);
                                        m(iJ3);
                                        return;
                                    case 91:
                                        int iJ5 = j();
                                        int iJ6 = j();
                                        int iJ7 = j();
                                        m(iJ5);
                                        m(iJ7);
                                        m(iJ6);
                                        m(iJ5);
                                        return;
                                    case 92:
                                        int iJ8 = j();
                                        int iJ9 = j();
                                        m(iJ9);
                                        m(iJ8);
                                        m(iJ9);
                                        m(iJ8);
                                        return;
                                    case 93:
                                        int iJ10 = j();
                                        int iJ11 = j();
                                        int iJ12 = j();
                                        m(iJ11);
                                        m(iJ10);
                                        m(iJ12);
                                        m(iJ11);
                                        m(iJ10);
                                        return;
                                    case 94:
                                        int iJ13 = j();
                                        int iJ14 = j();
                                        int iJ15 = j();
                                        int iJ16 = j();
                                        m(iJ14);
                                        m(iJ13);
                                        m(iJ16);
                                        m(iJ15);
                                        m(iJ14);
                                        m(iJ13);
                                        return;
                                    case 95:
                                        int iJ17 = j();
                                        int iJ18 = j();
                                        m(iJ17);
                                        m(iJ18);
                                        return;
                                    case 96:
                                    case 100:
                                    case 104:
                                    case 108:
                                    case 112:
                                    case 120:
                                    case ByteOps.ISHR /* 122 */:
                                    case 124:
                                    case 126:
                                    case 128:
                                    case 130:
                                    case 136:
                                    case 142:
                                    case 149:
                                    case 150:
                                        k(2);
                                        m(4194305);
                                        return;
                                    case 97:
                                    case 101:
                                    case 105:
                                    case 109:
                                    case 113:
                                    case 127:
                                    case 129:
                                    case 131:
                                        k(4);
                                        m(4194308);
                                        m(4194304);
                                        return;
                                    case 98:
                                    case 102:
                                    case 106:
                                    case 110:
                                    case 114:
                                    case 137:
                                    case 144:
                                        k(2);
                                        m(4194306);
                                        return;
                                    case 99:
                                    case 103:
                                    case 107:
                                    case 111:
                                    case 115:
                                        k(4);
                                        m(4194307);
                                        m(4194304);
                                        return;
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 145:
                                    case 146:
                                    case 147:
                                    case 167:
                                    case 177:
                                        return;
                                    case ByteOps.LSHL /* 121 */:
                                    case 123:
                                    case 125:
                                        k(3);
                                        m(4194308);
                                        m(4194304);
                                        return;
                                    case 132:
                                        p(i2, 4194305);
                                        return;
                                    case 133:
                                    case 140:
                                        k(1);
                                        m(4194308);
                                        m(4194304);
                                        return;
                                    case 134:
                                        k(1);
                                        m(4194306);
                                        return;
                                    case 135:
                                    case 141:
                                        k(1);
                                        m(4194307);
                                        m(4194304);
                                        return;
                                    case 138:
                                        k(2);
                                        m(4194307);
                                        m(4194304);
                                        return;
                                    case 139:
                                    case 190:
                                    case 193:
                                        k(1);
                                        m(4194305);
                                        return;
                                    case 143:
                                        k(2);
                                        m(4194308);
                                        m(4194304);
                                        return;
                                    case 148:
                                    case 151:
                                    case 152:
                                        k(4);
                                        m(4194305);
                                        return;
                                    case 168:
                                    case 169:
                                        throw new IllegalArgumentException("JSR/RET are not supported with computeFrames option");
                                    case 178:
                                        n(tu, aVar.e);
                                        return;
                                    case 179:
                                        l(aVar.e);
                                        return;
                                    case 180:
                                        k(1);
                                        n(tu, aVar.e);
                                        return;
                                    case 181:
                                        l(aVar.e);
                                        j();
                                        return;
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                        l(aVar.e);
                                        if (i != 184) {
                                            int iJ19 = j();
                                            if (i == 183 && aVar.d.charAt(0) == '<') {
                                                if (this.i == null) {
                                                    this.i = new int[2];
                                                }
                                                int length = this.i.length;
                                                int i8 = this.h;
                                                if (i8 >= length) {
                                                    int[] iArr = new int[Math.max(i8 + 1, length * 2)];
                                                    System.arraycopy(this.i, 0, iArr, 0, length);
                                                    this.i = iArr;
                                                }
                                                int[] iArr2 = this.i;
                                                int i9 = this.h;
                                                this.h = i9 + 1;
                                                iArr2[i9] = iJ19;
                                            }
                                        }
                                        n(tu, aVar.e);
                                        return;
                                    case 186:
                                        l(aVar.e);
                                        n(tu, aVar.e);
                                        return;
                                    case 187:
                                        m(tu.m(i2, aVar.e) | 12582912);
                                        return;
                                    case 188:
                                        j();
                                        switch (i2) {
                                            case 4:
                                                m(71303177);
                                                return;
                                            case 5:
                                                m(71303179);
                                                return;
                                            case 6:
                                                m(71303170);
                                                return;
                                            case 7:
                                                m(71303171);
                                                return;
                                            case 8:
                                                m(71303178);
                                                return;
                                            case 9:
                                                m(71303180);
                                                return;
                                            case 10:
                                                m(71303169);
                                                return;
                                            case 11:
                                                m(71303172);
                                                return;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                    case 189:
                                        String str = aVar.e;
                                        j();
                                        if (str.charAt(0) == '[') {
                                            n(tu, "[".concat(str));
                                            return;
                                        } else {
                                            m(tu.k(str) | 75497472);
                                            return;
                                        }
                                    case 192:
                                        String str2 = aVar.e;
                                        j();
                                        if (str2.charAt(0) == '[') {
                                            n(tu, str2);
                                            return;
                                        } else {
                                            m(tu.k(str2) | 8388608);
                                            return;
                                        }
                                    default:
                                        switch (i) {
                                            case 197:
                                                k(i2);
                                                n(tu, aVar.e);
                                                return;
                                            case 198:
                                            case 199:
                                                break;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                        break;
                                }
                                k(1);
                                return;
                        }
                }
        }
    }

    public final int e(int i, int i2) {
        int i3 = (-67108864) & i;
        int i4 = 62914560 & i;
        if (i4 == 20971520) {
            int i5 = i3 + this.b[i & 1048575];
            if ((i & 1048576) == 0 || !(i5 == 4194308 || i5 == 4194307)) {
                return i5;
            }
            return 4194304;
        }
        if (i4 != 25165824) {
            return i;
        }
        int i6 = i3 + this.c[i2 - (i & 1048575)];
        if ((i & 1048576) == 0 || !(i6 == 4194308 || i6 == 4194307)) {
            return i6;
        }
        return 4194304;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053 A[LOOP:0: B:9:0x0011->B:25:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x003b A[SYNTHETIC] */
    public final int f(Tu tu, int i) {
        int i2;
        int iK;
        int i3;
        if (i == 4194310 || (i3 = (-4194304) & i) == 12582912 || i3 == 16777216) {
            for (int i4 = 0; i4 < this.h; i4++) {
                int i5 = this.i[i4];
                int i6 = (-67108864) & i5;
                int i7 = 62914560 & i5;
                int i8 = i5 & 1048575;
                if (i7 == 20971520) {
                    i2 = this.b[i8];
                } else {
                    if (i7 == 25165824) {
                        int[] iArr = this.c;
                        i2 = iArr[iArr.length - i8];
                    }
                    if (i == i5) {
                        if (i == 4194310) {
                            iK = tu.k(tu.d);
                        } else {
                            iK = tu.k(tu.l[i & 1048575].e);
                        }
                        return iK | 8388608;
                    }
                }
                i5 = i2 + i6;
                if (i == i5) {
                    if (i == 4194310) {
                        iK = tu.k(tu.d);
                    } else {
                        iK = tu.k(tu.l[i & 1048575].e);
                    }
                    return iK | 8388608;
                }
            }
        }
        return i;
    }

    public final int g(int i) {
        int[] iArr = this.d;
        if (iArr == null || i >= iArr.length) {
            return i | 20971520;
        }
        int i2 = iArr[i];
        if (i2 != 0) {
            return i2;
        }
        int i3 = i | 20971520;
        iArr[i] = i3;
        return i3;
    }

    public final boolean i(Tu tu, If r10, int i) {
        boolean zH;
        int i2;
        int length = this.b.length;
        int length2 = this.c.length;
        boolean zH2 = true;
        if (r10.b == null) {
            r10.b = new int[length];
            zH = true;
        } else {
            zH = false;
        }
        int i3 = 0;
        while (i3 < length) {
            int[] iArr = this.d;
            int iF = (iArr == null || i3 >= iArr.length || (i2 = iArr[i3]) == 0) ? this.b[i3] : e(i2, length2);
            if (this.i != null) {
                iF = f(tu, iF);
            }
            zH |= h(tu, iF, r10.b, i3);
            i3++;
        }
        if (i > 0) {
            for (int i4 = 0; i4 < length; i4++) {
                zH |= h(tu, this.b[i4], r10.b, i4);
            }
            if (r10.c == null) {
                r10.c = new int[1];
            } else {
                zH2 = zH;
            }
            return h(tu, i, r10.c, 0) | zH2;
        }
        int length3 = this.c.length + this.f;
        if (r10.c == null) {
            r10.c = new int[this.g + length3];
        } else {
            zH2 = zH;
        }
        for (int i5 = 0; i5 < length3; i5++) {
            int iF2 = this.c[i5];
            if (this.i != null) {
                iF2 = f(tu, iF2);
            }
            zH2 |= h(tu, iF2, r10.c, i5);
        }
        for (int i6 = 0; i6 < this.g; i6++) {
            int iE = e(this.e[i6], length2);
            if (this.i != null) {
                iE = f(tu, iE);
            }
            zH2 |= h(tu, iE, r10.c, length3 + i6);
        }
        return zH2;
    }

    public final int j() {
        short s = this.g;
        if (s <= 0) {
            short s2 = (short) (this.f - 1);
            this.f = s2;
            return (-s2) | 25165824;
        }
        int[] iArr = this.e;
        short s3 = (short) (s - 1);
        this.g = s3;
        return iArr[s3];
    }

    public final void k(int i) {
        short s = this.g;
        if (s >= i) {
            this.g = (short) (s - i);
        } else {
            this.f = (short) (this.f - (i - s));
            this.g = (short) 0;
        }
    }

    public final void l(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == '(') {
            k((Kw.b(str) >> 2) - 1);
        } else if (cCharAt == 'J' || cCharAt == 'D') {
            k(2);
        } else {
            k(1);
        }
    }

    public final void m(int i) {
        if (this.e == null) {
            this.e = new int[10];
        }
        int length = this.e.length;
        short s = this.g;
        if (s >= length) {
            int[] iArr = new int[Math.max(s + 1, length * 2)];
            System.arraycopy(this.e, 0, iArr, 0, length);
            this.e = iArr;
        }
        int[] iArr2 = this.e;
        short s2 = this.g;
        short s3 = (short) (s2 + 1);
        this.g = s3;
        iArr2[s2] = i;
        short s4 = (short) (this.f + s3);
        C0621pj c0621pj = this.a;
        if (s4 > c0621pj.h) {
            c0621pj.h = s4;
        }
    }

    public final void n(Tu tu, String str) {
        int i = 0;
        if (str.charAt(0) == '(') {
            int iMax = 1;
            while (str.charAt(iMax) != ')') {
                while (str.charAt(iMax) == '[') {
                    iMax++;
                }
                int i2 = iMax + 1;
                iMax = str.charAt(iMax) == 'L' ? Math.max(i2, str.indexOf(59, i2) + 1) : i2;
            }
            i = 1 + iMax;
        }
        int iD = d(tu, str, i);
        if (iD != 0) {
            m(iD);
            if (iD == 4194308 || iD == 4194307) {
                m(4194304);
            }
        }
    }

    public final void o(Tu tu, int i, String str, int i2) {
        int i3;
        int[] iArr = new int[i2];
        this.b = iArr;
        this.c = new int[0];
        if ((i & 8) == 0) {
            if ((i & 262144) == 0) {
                iArr[0] = tu.k(tu.d) | 8388608;
            } else {
                iArr[0] = 4194310;
            }
            i3 = 1;
        } else {
            i3 = 0;
        }
        int iA = Kw.a(str);
        Kw[] kwArr = new Kw[iA];
        int i4 = 1;
        int i5 = 0;
        while (str.charAt(i4) != ')') {
            int i6 = i4;
            while (str.charAt(i6) == '[') {
                i6++;
            }
            int iMax = i6 + 1;
            if (str.charAt(i6) == 'L') {
                iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
            }
            kwArr[i5] = Kw.d(str, i4, iMax);
            i5++;
            i4 = iMax;
        }
        for (int i7 = 0; i7 < iA; i7++) {
            int iD = d(tu, kwArr[i7].c(), 0);
            int[] iArr2 = this.b;
            int i8 = i3 + 1;
            iArr2[i3] = iD;
            if (iD == 4194308 || iD == 4194307) {
                i3 += 2;
                iArr2[i8] = 4194304;
            } else {
                i3 = i8;
            }
        }
        while (i3 < i2) {
            this.b[i3] = 4194304;
            i3++;
        }
    }

    public final void p(int i, int i2) {
        if (this.d == null) {
            this.d = new int[10];
        }
        int length = this.d.length;
        if (i >= length) {
            int[] iArr = new int[Math.max(i + 1, length * 2)];
            System.arraycopy(this.d, 0, iArr, 0, length);
            this.d = iArr;
        }
        this.d[i] = i2;
    }
}
