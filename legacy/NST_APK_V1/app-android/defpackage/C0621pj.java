package defpackage;

import javax.microedition.pim.RepeatRule;

/* JADX INFO: renamed from: pj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0621pj {
    public static final C0621pj n = new C0621pj();
    public short a;
    public short b;
    public int[] c;
    public int d;
    public int[] e;
    public short f;
    public short g;
    public short h;
    public short i;
    public If j;
    public C0621pj k;
    public X2 l;
    public C0621pj m;

    public final void a(int i, int i2, int i3) {
        if (this.e == null) {
            this.e = new int[6];
        }
        int[] iArr = this.e;
        int i4 = iArr[0];
        int i5 = i4 + 2;
        if (i5 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.e = iArr2;
        }
        int[] iArr3 = this.e;
        iArr3[i4 + 1] = i;
        iArr3[i5] = i2 | i3;
        iArr3[0] = i5;
    }

    public final C0621pj b() {
        If r0 = this.j;
        return r0 == null ? this : r0.a;
    }

    public final C0621pj c(C0621pj c0621pj) {
        for (X2 x2 = this.l; x2 != null; x2 = (X2) x2.c) {
            if ((this.a & 16) == 0 || x2 != ((X2) this.l.c)) {
                C0621pj c0621pj2 = (C0621pj) x2.b;
                if (c0621pj2.m == null) {
                    c0621pj2.m = c0621pj;
                    c0621pj = c0621pj2;
                }
            }
        }
        return c0621pj;
    }

    public final void d(C0321h5 c0321h5, int i, boolean z) {
        if ((this.a & 4) != 0) {
            if (z) {
                c0321h5.j(this.d - i);
                return;
            } else {
                c0321h5.k(this.d - i);
                return;
            }
        }
        if (z) {
            a(i, 536870912, c0321h5.a);
            c0321h5.j(-1);
        } else {
            a(i, RepeatRule.DECEMBER, c0321h5.a);
            c0321h5.k(-1);
        }
    }

    public final boolean e(byte[] bArr, C0321h5 c0321h5, int i) {
        this.a = (short) (this.a | 4);
        this.d = i;
        int[] iArr = this.e;
        boolean z = false;
        if (iArr == null) {
            return false;
        }
        for (int i2 = iArr[0]; i2 > 0; i2 -= 2) {
            int[] iArr2 = this.e;
            int i3 = iArr2[i2 - 1];
            int i4 = iArr2[i2];
            int i5 = i - i3;
            int i6 = 268435455 & i4;
            int i7 = i4 & (-268435456);
            if (i7 == 268435456) {
                if (i5 < -32768 || i5 > 32767) {
                    int i8 = bArr[i3] & 255;
                    if (i8 < 198) {
                        bArr[i3] = (byte) (i8 + 49);
                    } else {
                        bArr[i3] = (byte) (i8 + 20);
                    }
                    z = true;
                }
                bArr[i6] = (byte) (i5 >>> 8);
                bArr[i6 + 1] = (byte) i5;
            } else if (i7 == 536870912) {
                bArr[i6] = (byte) (i5 >>> 24);
                bArr[i6 + 1] = (byte) (i5 >>> 16);
                bArr[i6 + 2] = (byte) (i5 >>> 8);
                bArr[i6 + 3] = (byte) i5;
            } else {
                byte[] bArr2 = (byte[]) c0321h5.b;
                bArr2[i6] = (byte) (i >>> 8);
                bArr2[i6 + 1] = (byte) i;
            }
        }
        return z;
    }

    public final String toString() {
        return Yt.c(System.identityHashCode(this), "L");
    }
}
