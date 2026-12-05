package defpackage;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.logging.Logger;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: kh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IdatSet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0439kh extends Lb {
    public static final Logger s = Logger.getLogger(C0439kh.class.getName());
    public byte[] m;
    public byte[] n;
    public final Dh o;
    public final Mb p;
    public final C0772tr q;
    public final int[] r;

    public C0439kh(String str, boolean z, Dh dh, Mb mb) {
        super(str, z, (mb != null ? ((mb.a.h * mb.d) + 7) / 8 : dh.j) + 1, dh.j + 1);
        this.r = new int[5];
        this.o = dh;
        this.p = mb;
        this.q = new C0772tr(dh, mb);
        s.fine("Creating IDAT set ");
    }

    @Override // defpackage.Lb
    public final void a() {
        Inflater inflater;
        try {
            if (this.e != 4) {
                this.e = 4;
            }
            if (this.g && (inflater = this.f) != null) {
                inflater.end();
                this.f = null;
            }
        } catch (Exception unused) {
        }
        this.m = null;
        this.n = null;
    }

    @Override // defpackage.Lb
    public final void d() {
        int i;
        int i2 = this.d;
        C0772tr c0772tr = this.q;
        boolean z = c0772tr.c;
        Dh dh = c0772tr.a;
        if (z) {
            Mb mb = c0772tr.b;
            mb.getClass();
            c0772tr.d = mb.f;
            c0772tr.e = mb.h;
            c0772tr.f = mb.j;
            c0772tr.g = mb.i;
            c0772tr.h = ((dh.h * mb.d) + 7) / 8;
        } else {
            c0772tr.d = 1;
            c0772tr.e = 0;
            c0772tr.g = i2;
            c0772tr.f = i2;
            int i3 = dh.b;
            c0772tr.h = dh.j;
        }
        int i4 = c0772tr.h;
        byte[] bArr = this.m;
        if (bArr == null || bArr.length < this.a.length) {
            byte[] bArr2 = this.a;
            this.m = new byte[bArr2.length];
            this.n = new byte[bArr2.length];
        }
        if (c0772tr.g == 0) {
            Arrays.fill(this.m, (byte) 0);
        }
        byte[] bArr3 = this.m;
        this.m = this.n;
        this.n = bArr3;
        byte b = this.a[0];
        HashMap<Integer, Ce> map = Ce.c;
        if (b < 0 || b > 4) {
            s.warning(V0.p("Filter type ", b, " invalid"));
            b = 0;
        }
        Ce ce = Ce.c.get(Integer.valueOf(b));
        int[] iArr = this.r;
        iArr[b] = iArr[b] + 1;
        this.m[0] = this.a[0];
        int iOrdinal = ce.ordinal();
        if (iOrdinal != 0) {
            Dh dh2 = this.o;
            if (iOrdinal == 1) {
                int i5 = 1;
                while (true) {
                    i = dh2.i;
                    if (i5 > i) {
                        break;
                    }
                    this.m[i5] = this.a[i5];
                    i5++;
                }
                int i6 = i + 1;
                int i7 = 1;
                while (i6 <= i4) {
                    byte[] bArr4 = this.m;
                    bArr4[i6] = (byte) (this.a[i6] + bArr4[i7]);
                    i6++;
                    i7++;
                }
            } else if (iOrdinal == 2) {
                for (int i8 = 1; i8 <= i4; i8++) {
                    this.m[i8] = (byte) (this.a[i8] + this.n[i8]);
                }
            } else if (iOrdinal == 3) {
                int i9 = 1 - dh2.i;
                int i10 = 1;
                while (i10 <= i4) {
                    this.m[i10] = (byte) ((((i9 > 0 ? this.m[i9] & 255 : 0) + (this.n[i10] & 255)) / 2) + this.a[i10]);
                    i10++;
                    i9++;
                }
            } else {
                if (iOrdinal != 4) {
                    throw new C0090ap(V0.p("Filter type ", b, " not implemented"));
                }
                int i11 = 1 - dh2.i;
                int i12 = 1;
                while (i12 <= i4) {
                    int i13 = i11 > 0 ? this.m[i11] & 255 : 0;
                    int i14 = i11 > 0 ? this.n[i11] & 255 : 0;
                    byte[] bArr5 = this.m;
                    byte b2 = this.a[i12];
                    int i15 = this.n[i12] & 255;
                    Charset charset = Vo.a;
                    int i16 = (i13 + i15) - i14;
                    int i17 = i16 >= i13 ? i16 - i13 : i13 - i16;
                    int i18 = i16 >= i15 ? i16 - i15 : i15 - i16;
                    int i19 = i16 >= i14 ? i16 - i14 : i14 - i16;
                    if (i17 > i18 || i17 > i19) {
                        i13 = i18 <= i19 ? i15 : i14;
                    }
                    bArr5[i12] = (byte) (b2 + i13);
                    i12++;
                    i11++;
                }
            }
        } else {
            for (int i20 = 1; i20 <= i4; i20++) {
                this.m[i20] = this.a[i20];
            }
        }
        c0772tr.i = c0772tr.h + 1;
    }

    public final int f() {
        int i;
        int i2 = 0;
        Mb mb = this.p;
        if (mb == null) {
            int i3 = this.d;
            Dh dh = this.o;
            if (i3 < dh.b - 1) {
                i = dh.j;
                i2 = i + 1;
            }
        } else if (mb.a()) {
            i = ((mb.a.h * mb.d) + 7) / 8;
            i2 = i + 1;
        }
        if (!this.i) {
            e(i2);
        }
        return i2;
    }
}
