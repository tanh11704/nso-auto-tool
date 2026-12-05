package defpackage;

import defpackage.InterfaceC0649qb;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: CipherInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class O8<T extends InterfaceC0649qb> extends InputStream {
    public final nz b;
    public final T c;
    public final byte[] d;
    public final byte[] e = new byte[1];
    public final C0193dk f;

    public O8(nz nzVar, C0193dk c0193dk, char[] cArr, int i) {
        this.b = nzVar;
        this.c = (T) o(c0193dk, cArr);
        this.f = c0193dk;
        if (P5.g(Vi.i(c0193dk), 2)) {
            this.d = new byte[i];
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    public abstract T o(C0193dk c0193dk, char[] cArr);

    public final void q(byte[] bArr) throws IOException {
        InputStream inputStream = this.b.b;
        int i = inputStream.read(bArr);
        if (i == -1) {
            throw new IOException("Unexpected EOF reached when trying to read stream");
        }
        if (i != bArr.length) {
            int length = bArr.length - i;
            int i2 = 0;
            for (int i3 = 0; i < bArr.length && i2 != -1 && i3 < 15; i3++) {
                i2 += inputStream.read(bArr, i, length);
                if (i2 > 0) {
                    i += i2;
                    length -= i2;
                }
            }
            if (i != bArr.length) {
                throw new IOException("Cannot read fully into byte buffer");
            }
        }
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.e;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int iP = Vi.p(this.b, bArr, i, i2);
        if (iP > 0) {
            byte[] bArr2 = this.d;
            if (bArr2 != null) {
                System.arraycopy(bArr, 0, bArr2, 0, iP);
            }
            this.c.d(i, iP, bArr);
        }
        return iP;
    }

    public void a(InputStream inputStream) {
    }
}
