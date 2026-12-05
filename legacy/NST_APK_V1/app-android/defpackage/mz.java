package defpackage;

import com.arthenica.mobileffmpeg.Config;

/* JADX INFO: compiled from: ZipCryptoEngine.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class mz {
    public static final int[] b = new int[256];
    public final int[] a = new int[3];

    static {
        for (int i = 0; i < 256; i++) {
            int i2 = i;
            for (int i3 = 0; i3 < 8; i3++) {
                i2 = (i2 & 1) == 1 ? (i2 >>> 1) ^ (-306674912) : i2 >>> 1;
            }
            b[i] = i2;
        }
    }

    public final byte a() {
        int i = this.a[2] | 2;
        return (byte) ((i * (i ^ 1)) >>> 8);
    }

    public final void b(byte b2) {
        int[] iArr = this.a;
        int i = iArr[0];
        int[] iArr2 = b;
        int i2 = iArr2[(b2 ^ i) & Config.RETURN_CODE_CANCEL] ^ (i >>> 8);
        iArr[0] = i2;
        int i3 = iArr[1] + (i2 & Config.RETURN_CODE_CANCEL);
        iArr[1] = i3;
        int i4 = (i3 * 134775813) + 1;
        iArr[1] = i4;
        int i5 = iArr[2];
        iArr[2] = iArr2[(i5 ^ ((byte) (i4 >> 24))) & Config.RETURN_CODE_CANCEL] ^ (i5 >>> 8);
    }
}
