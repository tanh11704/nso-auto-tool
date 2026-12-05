package defpackage;

import com.arthenica.mobileffmpeg.Config;

/* JADX INFO: compiled from: ImageLineHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gh {
    public static final int[] a = new int[2];
    public static final int[] b;
    public static final int[] c;
    public static final int[][] d;

    static {
        for (int i = 0; i < 2; i++) {
            a[i] = i * Config.RETURN_CODE_CANCEL;
        }
        b = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            b[i2] = (i2 * Config.RETURN_CODE_CANCEL) / 3;
        }
        c = new int[16];
        for (int i3 = 0; i3 < 16; i3++) {
            c[i3] = (i3 * Config.RETURN_CODE_CANCEL) / 15;
        }
        d = new int[][]{null, a, b, null, c};
    }
}
