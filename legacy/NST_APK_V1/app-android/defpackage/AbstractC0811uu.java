package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: uu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SurfaceConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0811uu {
    public static C0320h4 a(int i, int i2) {
        return new C0320h4(i, i2, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    public static C0320h4 e(int i, int i2, Size size, C0534n4 c0534n4) {
        int i3;
        int i4 = 4;
        if (i2 == 35) {
            i3 = 2;
        } else if (i2 == 256) {
            i3 = 3;
        } else {
            i3 = i2 == 32 ? 4 : 1;
        }
        int iA = C0131bt.a(size);
        if (i == 1) {
            if (iA <= C0131bt.a(C0946yl.j(c0534n4.b.get(Integer.valueOf(i2))))) {
                i4 = 2;
            } else {
                if (iA > C0131bt.a(C0946yl.j(c0534n4.d.get(Integer.valueOf(i2))))) {
                    i4 = 8;
                }
            }
        } else if (iA <= C0131bt.a(c0534n4.a)) {
            i4 = 1;
        } else if (iA <= C0131bt.a(c0534n4.c)) {
            i4 = 3;
        } else if (iA <= C0131bt.a(c0534n4.e)) {
            i4 = 5;
        } else if (iA <= C0131bt.a(C0946yl.j(c0534n4.b().get(Integer.valueOf(i2))))) {
            i4 = 6;
        } else {
            Size sizeJ = C0946yl.j(c0534n4.g.get(Integer.valueOf(i2)));
            if (sizeJ != null) {
                if (iA <= sizeJ.getHeight() * sizeJ.getWidth()) {
                    i4 = 7;
                } else {
                    i4 = 8;
                }
            } else {
                i4 = 8;
            }
        }
        return a(i3, i4);
    }

    public abstract int b();

    public abstract int c();

    public abstract long d();
}
