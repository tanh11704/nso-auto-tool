package defpackage;

import com.arthenica.mobileffmpeg.Config;
import java.util.Arrays;

/* JADX INFO: renamed from: d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AESDecrypter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0172d implements InterfaceC0649qb {
    public final C0207e b;
    public final C0909xk c;
    public int d = 1;
    public final byte[] e = new byte[16];
    public final byte[] f = new byte[16];

    public C0172d(C0243f c0243f, char[] cArr, byte[] bArr, byte[] bArr2) throws oz {
        int i = 16;
        if (cArr == null || cArr.length <= 0) {
            throw new oz("empty or null password provided for AES decryption", 0);
        }
        int i2 = c0243f.d;
        int iH = P5.h(i2);
        if (i2 != 1) {
            if (i2 == 2) {
                i = 24;
            } else {
                if (i2 != 3) {
                    throw null;
                }
                i = 32;
            }
        }
        int i3 = iH + i + 2;
        byte[] bArrB = Vi.b(cArr);
        C0909xk c0909xk = new C0909xk("HmacSHA1");
        int i4 = c0909xk.b;
        c0909xk.a(bArrB);
        int i5 = i3 == 0 ? i4 : i3;
        int i6 = (i5 / i4) + (i5 % i4 > 0 ? 1 : 0);
        int i7 = i5 - ((i6 - 1) * i4);
        byte[] bArr3 = new byte[i6 * i4];
        int i8 = 1;
        int i9 = 0;
        while (i8 <= i6) {
            byte[] bArr4 = new byte[i4];
            byte[] bArrDoFinal = new byte[bArr.length + 4];
            int i10 = i6;
            int i11 = iH;
            System.arraycopy(bArr, 0, bArrDoFinal, 0, bArr.length);
            int length = bArr.length;
            bArrDoFinal[length] = (byte) (i8 / 16777216);
            bArrDoFinal[length + 1] = (byte) (i8 / 65536);
            bArrDoFinal[length + 2] = (byte) (i8 / 256);
            bArrDoFinal[length + 3] = (byte) i8;
            for (int i12 = 0; i12 < 1000; i12++) {
                bArrDoFinal = c0909xk.a.doFinal(bArrDoFinal);
                for (int i13 = 0; i13 < i4; i13++) {
                    bArr4[i13] = (byte) (bArr4[i13] ^ bArrDoFinal[i13]);
                }
            }
            int i14 = i9;
            System.arraycopy(bArr4, 0, bArr3, i14, i4);
            i9 = i14 + i4;
            i8++;
            i6 = i10;
            iH = i11;
        }
        int i15 = iH;
        if (i7 < i4) {
            byte[] bArr5 = new byte[i5];
            System.arraycopy(bArr3, 0, bArr5, 0, i5);
            bArr3 = bArr5;
        }
        if (bArr3.length != i3) {
            throw new oz(String.format("Derived Key invalid for Key Length [%d] MAC Length [%d]", Integer.valueOf(i15), Integer.valueOf(i)));
        }
        byte[] bArr6 = new byte[2];
        int iH2 = P5.h(i2);
        System.arraycopy(bArr3, iH2 + i, bArr6, 0, 2);
        if (!Arrays.equals(bArr2, bArr6)) {
            throw new oz("Wrong Password", 0);
        }
        byte[] bArr7 = new byte[iH2];
        System.arraycopy(bArr3, 0, bArr7, 0, iH2);
        this.b = new C0207e(bArr7);
        byte[] bArr8 = new byte[i];
        System.arraycopy(bArr3, iH2, bArr8, 0, i);
        C0909xk c0909xk2 = new C0909xk("HmacSHA1");
        c0909xk2.a(bArr8);
        this.c = c0909xk2;
    }

    @Override // defpackage.InterfaceC0649qb
    public final int d(int i, int i2, byte[] bArr) throws oz {
        int[] iArr;
        C0172d c0172d = this;
        int i3 = i;
        while (true) {
            int i4 = i + i2;
            if (i3 >= i4) {
                return i2;
            }
            int i5 = i3 + 16;
            int i6 = 16;
            int i7 = i5 <= i4 ? 16 : i4 - i3;
            C0909xk c0909xk = c0172d.c;
            c0909xk.getClass();
            try {
                c0909xk.a.update(bArr, i3, i7);
                int i8 = c0172d.d;
                byte[] bArr2 = c0172d.e;
                bArr2[0] = (byte) i8;
                bArr2[1] = (byte) (i8 >> 8);
                bArr2[2] = (byte) (i8 >> 16);
                bArr2[3] = (byte) (i8 >> 24);
                for (int i9 = 4; i9 <= 15; i9++) {
                    bArr2[i9] = 0;
                }
                C0207e c0207e = c0172d.b;
                int[][] iArr2 = c0207e.b;
                if (iArr2 == null) {
                    throw new oz("AES engine not initialised");
                }
                if (16 > bArr2.length) {
                    throw new oz("input buffer too short");
                }
                byte[] bArr3 = c0172d.f;
                if (16 > bArr3.length) {
                    throw new oz("output buffer too short");
                }
                int i10 = bArr2[0] & 255;
                c0207e.c = i10;
                int i11 = i10 | ((bArr2[1] & 255) << 8);
                c0207e.c = i11;
                int i12 = i11 | ((bArr2[2] & 255) << 16);
                c0207e.c = i12;
                int i13 = i12 | (bArr2[3] << 24);
                c0207e.c = i13;
                int i14 = bArr2[4] & 255;
                c0207e.d = i14;
                int i15 = i14 | ((bArr2[5] & 255) << 8);
                c0207e.d = i15;
                int i16 = i15 | ((bArr2[6] & 255) << 16);
                c0207e.d = i16;
                int i17 = i16 | (bArr2[7] << 24);
                c0207e.d = i17;
                int i18 = bArr2[8] & 255;
                c0207e.e = i18;
                int i19 = ((bArr2[9] & 255) << 8) | i18;
                c0207e.e = i19;
                int i20 = ((bArr2[10] & 255) << 16) | i19;
                c0207e.e = i20;
                int i21 = i20 | (bArr2[11] << 24);
                c0207e.e = i21;
                int i22 = bArr2[12] & 255;
                c0207e.f = i22;
                int i23 = i22 | ((bArr2[13] & 255) << 8);
                c0207e.f = i23;
                int i24 = ((bArr2[14] & 255) << 16) | i23;
                c0207e.f = i24;
                int i25 = i24 | (bArr2[15] << 24);
                c0207e.f = i25;
                int[] iArr3 = iArr2[0];
                c0207e.c = i13 ^ iArr3[0];
                c0207e.d = iArr3[1] ^ i17;
                c0207e.e = i21 ^ iArr3[2];
                c0207e.f = i25 ^ iArr3[3];
                int i26 = 1;
                while (true) {
                    int i27 = c0207e.a - 1;
                    iArr = C0207e.i;
                    if (i26 >= i27) {
                        break;
                    }
                    int iA = (((iArr[c0207e.c & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.d >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.e >> i6) & Config.RETURN_CODE_CANCEL], i6)) ^ C0207e.a(iArr[(c0207e.f >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][0];
                    int iA2 = (((iArr[c0207e.d & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.e >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.f >> i6) & Config.RETURN_CODE_CANCEL], i6)) ^ C0207e.a(iArr[(c0207e.c >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][1];
                    int iA3 = (((iArr[c0207e.e & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.f >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.c >> i6) & Config.RETURN_CODE_CANCEL], i6)) ^ C0207e.a(iArr[(c0207e.d >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][2];
                    int i28 = i26 + 1;
                    int iA4 = (((C0207e.a(iArr[(c0207e.c >> 8) & Config.RETURN_CODE_CANCEL], 24) ^ iArr[c0207e.f & Config.RETURN_CODE_CANCEL]) ^ C0207e.a(iArr[(c0207e.d >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(c0207e.e >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][3];
                    c0207e.c = (((iArr[iA & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(iA2 >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(iA3 >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(iA4 >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i28][0];
                    c0207e.d = (((iArr[iA2 & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(iA3 >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(iA4 >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(iA >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i28][1];
                    c0207e.e = (((iArr[iA3 & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(iA4 >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(iA >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(iA2 >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i28][2];
                    i26 += 2;
                    c0207e.f = (((iArr[iA4 & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(iA >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(iA2 >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(iA3 >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i28][3];
                    i6 = 16;
                    i5 = i5;
                }
                int i29 = i5;
                int iA5 = (((iArr[c0207e.c & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.d >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.e >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(c0207e.f >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][0];
                int iA6 = (((iArr[c0207e.d & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.e >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.f >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(c0207e.c >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][1];
                int iA7 = (((iArr[c0207e.e & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.f >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.c >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(c0207e.d >> 24) & Config.RETURN_CODE_CANCEL], 8)) ^ iArr2[i26][2];
                int iA8 = ((iArr[c0207e.f & Config.RETURN_CODE_CANCEL] ^ C0207e.a(iArr[(c0207e.c >> 8) & Config.RETURN_CODE_CANCEL], 24)) ^ C0207e.a(iArr[(c0207e.d >> 16) & Config.RETURN_CODE_CANCEL], 16)) ^ C0207e.a(iArr[(c0207e.e >> 24) & Config.RETURN_CODE_CANCEL], 8);
                int i30 = i26 + 1;
                int i31 = iArr2[i26][3] ^ iA8;
                byte[] bArr4 = C0207e.g;
                int i32 = (((bArr4[iA5 & Config.RETURN_CODE_CANCEL] & 255) ^ ((bArr4[(iA6 >> 8) & Config.RETURN_CODE_CANCEL] & 255) << 8)) ^ ((bArr4[(iA7 >> 16) & Config.RETURN_CODE_CANCEL] & 255) << 16)) ^ (bArr4[(i31 >> 24) & Config.RETURN_CODE_CANCEL] << 24);
                int[] iArr4 = iArr2[i30];
                int i33 = i32 ^ iArr4[0];
                c0207e.c = i33;
                int i34 = ((((bArr4[iA6 & Config.RETURN_CODE_CANCEL] & 255) ^ ((bArr4[(iA7 >> 8) & Config.RETURN_CODE_CANCEL] & 255) << 8)) ^ ((bArr4[(i31 >> 16) & Config.RETURN_CODE_CANCEL] & 255) << 16)) ^ (bArr4[(iA5 >> 24) & Config.RETURN_CODE_CANCEL] << 24)) ^ iArr4[1];
                c0207e.d = i34;
                int i35 = ((((bArr4[iA7 & Config.RETURN_CODE_CANCEL] & 255) ^ ((bArr4[(i31 >> 8) & Config.RETURN_CODE_CANCEL] & 255) << 8)) ^ ((bArr4[(iA5 >> 16) & Config.RETURN_CODE_CANCEL] & 255) << 16)) ^ (bArr4[(iA6 >> 24) & Config.RETURN_CODE_CANCEL] << 24)) ^ iArr4[2];
                c0207e.e = i35;
                int i36 = (((((bArr4[(iA5 >> 8) & Config.RETURN_CODE_CANCEL] & 255) << 8) ^ (bArr4[i31 & Config.RETURN_CODE_CANCEL] & 255)) ^ ((bArr4[(iA6 >> 16) & Config.RETURN_CODE_CANCEL] & 255) << 16)) ^ (bArr4[(iA7 >> 24) & Config.RETURN_CODE_CANCEL] << 24)) ^ iArr4[3];
                c0207e.f = i36;
                bArr3[0] = (byte) i33;
                bArr3[1] = (byte) (i33 >> 8);
                bArr3[2] = (byte) (i33 >> 16);
                bArr3[3] = (byte) (i33 >> 24);
                bArr3[4] = (byte) i34;
                bArr3[5] = (byte) (i34 >> 8);
                bArr3[6] = (byte) (i34 >> 16);
                bArr3[7] = (byte) (i34 >> 24);
                bArr3[8] = (byte) i35;
                bArr3[9] = (byte) (i35 >> 8);
                bArr3[10] = (byte) (i35 >> 16);
                bArr3[11] = (byte) (i35 >> 24);
                bArr3[12] = (byte) i36;
                bArr3[13] = (byte) (i36 >> 8);
                bArr3[14] = (byte) (i36 >> 16);
                bArr3[15] = (byte) (i36 >> 24);
                for (int i37 = 0; i37 < i7; i37++) {
                    int i38 = i3 + i37;
                    bArr[i38] = (byte) (bArr[i38] ^ bArr3[i37]);
                }
                c0172d = this;
                c0172d.d++;
                i3 = i29;
            } catch (IllegalStateException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
