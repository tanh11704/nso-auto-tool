package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: AesCipherInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class U0 extends O8<C0172d> {
    public final byte[] g;
    public final byte[] h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public U0(nz nzVar, C0193dk c0193dk, char[] cArr, int i) {
        super(nzVar, c0193dk, cArr, i);
        this.g = new byte[1];
        this.h = new byte[16];
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
    }

    @Override // defpackage.O8
    public final void a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[10];
        if (Vi.o(inputStream, bArr) != 10) {
            throw new oz("Invalid AES Mac bytes. Could not read sufficient data");
        }
        C0193dk c0193dk = this.f;
        if (c0193dk.m && P5.g(2, Vi.i(c0193dk))) {
            return;
        }
        byte[] bArr2 = new byte[10];
        System.arraycopy(((C0172d) this.c).c.a.doFinal(), 0, bArr2, 0, 10);
        if (!Arrays.equals(bArr, bArr2)) {
            throw new IOException("Reached end of data for this entry, but aes verification failed");
        }
    }

    @Override // defpackage.O8
    public final InterfaceC0649qb o(C0193dk c0193dk, char[] cArr) throws IOException {
        C0243f c0243f = c0193dk.o;
        if (c0243f == null) {
            throw new IOException("invalid aes extra data record");
        }
        int i = c0243f.d;
        if (i == 0) {
            throw new IOException("Invalid aes key strength in aes extra data record");
        }
        byte[] bArr = new byte[P5.i(i)];
        q(bArr);
        byte[] bArr2 = new byte[2];
        q(bArr2);
        return new C0172d(c0243f, cArr, bArr, bArr2);
    }

    @Override // defpackage.O8, java.io.InputStream
    public final int read() {
        byte[] bArr = this.g;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0];
    }

    public final void t(int i, byte[] bArr) {
        int i2 = this.k;
        int i3 = this.j;
        if (i2 >= i3) {
            i2 = i3;
        }
        this.n = i2;
        System.arraycopy(this.h, this.i, bArr, i, i2);
        int i4 = this.n;
        int i5 = this.i + i4;
        this.i = i5;
        if (i5 >= 15) {
            this.i = 15;
        }
        int i6 = this.j - i4;
        this.j = i6;
        if (i6 <= 0) {
            this.j = 0;
        }
        this.m += i4;
        this.k -= i4;
        this.l += i4;
    }

    @Override // defpackage.O8, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // defpackage.O8, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.k = i2;
        this.l = i;
        this.m = 0;
        if (this.j != 0) {
            t(i, bArr);
            int i3 = this.m;
            if (i3 == i2) {
                return i3;
            }
        }
        if (this.k < 16) {
            byte[] bArr2 = this.h;
            int i4 = super.read(bArr2, 0, bArr2.length);
            this.i = 0;
            if (i4 == -1) {
                this.j = 0;
                int i5 = this.m;
                if (i5 > 0) {
                    return i5;
                }
                return -1;
            }
            this.j = i4;
            t(this.l, bArr);
            int i6 = this.m;
            if (i6 == i2) {
                return i6;
            }
        }
        int i7 = this.l;
        int i8 = this.k;
        int i9 = super.read(bArr, i7, i8 - (i8 % 16));
        if (i9 == -1) {
            int i10 = this.m;
            if (i10 > 0) {
                return i10;
            }
            return -1;
        }
        return i9 + this.m;
    }
}
