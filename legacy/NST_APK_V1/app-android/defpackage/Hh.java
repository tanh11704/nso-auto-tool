package defpackage;

import java.util.HashMap;
import javax.microedition.m3g.Texture2D;

/* JADX INFO: compiled from: ImageLineInt.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hh implements InterfaceC0154ch {
    public final Dh a;
    public final int[] b;
    public final int c;

    public Hh(Dh dh) {
        HashMap<Integer, Ce> map = Ce.c;
        this.a = dh;
        int i = dh.k;
        this.c = i;
        this.b = new int[i];
    }

    @Override // defpackage.InterfaceC0154ch
    public final void a(int i, int i2, int i3, byte[] bArr) {
        int i4 = 0;
        Ce.c.get(Integer.valueOf(bArr[0]));
        int i5 = i - 1;
        Dh dh = this.a;
        int i6 = dh.d;
        int i7 = (i3 - 1) * i6;
        int i8 = dh.d;
        int i9 = dh.c;
        int i10 = this.c;
        int[] iArr = this.b;
        if (i9 == 8) {
            if (i3 == 1) {
                while (i4 < i10) {
                    int i11 = i4 + 1;
                    iArr[i4] = bArr[i11] & 255;
                    i4 = i11;
                }
                return;
            }
            int i12 = i2 * i6;
            int i13 = 1;
            int i14 = 0;
            while (i13 <= i5) {
                iArr[i12] = bArr[i13] & 255;
                i14++;
                if (i14 == i8) {
                    i12 += i7;
                    i14 = 0;
                }
                i13++;
                i12++;
            }
            return;
        }
        if (i9 == 16) {
            if (i3 == 1) {
                int i15 = 1;
                while (i4 < i10) {
                    int i16 = i15 + 1;
                    int i17 = (bArr[i15] & 255) << 8;
                    i15 += 2;
                    iArr[i4] = (bArr[i16] & 255) | i17;
                    i4++;
                }
                return;
            }
            int i18 = i2 != 0 ? i2 * i6 : 0;
            int i19 = 1;
            int i20 = 0;
            while (i19 <= i5) {
                iArr[i18] = (bArr[i19 + 1] & 255) | ((bArr[i19] & 255) << 8);
                i20++;
                if (i20 == i8) {
                    i18 += i7;
                    i20 = 0;
                }
                i19 += 2;
                i18++;
            }
            return;
        }
        int[] iArr2 = Gh.a;
        int i21 = i9 == 4 ? Texture2D.WRAP_CLAMP : i9 == 2 ? 192 : 128;
        int i22 = i2 * i6;
        int i23 = 0;
        for (int i24 = 1; i24 < i; i24++) {
            int i25 = 8 - i9;
            int i26 = i21;
            do {
                int i27 = i22 + 1;
                iArr[i22] = (bArr[i24] & i26) >> i25;
                i26 >>= i9;
                i25 -= i9;
                i23++;
                if (i23 == i8) {
                    i22 = i27 + i7;
                    i23 = 0;
                } else {
                    i22 = i27;
                }
                if (i26 == 0) {
                    break;
                }
            } while (i22 < i10);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" cols=");
        Dh dh = this.a;
        sb.append(dh.a);
        sb.append(" bpc=");
        sb.append(dh.c);
        sb.append(" size=");
        sb.append(this.b.length);
        return sb.toString();
    }
}
