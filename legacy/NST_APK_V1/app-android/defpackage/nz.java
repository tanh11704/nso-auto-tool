package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ZipEntryInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class nz extends InputStream {
    public final InputStream b;
    public long c = 0;
    public final byte[] d = new byte[1];
    public final long e;

    public nz(InputStream inputStream, long j) {
        this.b = inputStream;
        this.e = j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.d;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.e;
        if (j != -1) {
            long j2 = this.c;
            if (j2 >= j) {
                return -1;
            }
            if (i2 > j - j2) {
                i2 = (int) (j - j2);
            }
        }
        int i3 = this.b.read(bArr, i, i2);
        if (i3 > 0) {
            this.c += (long) i3;
        }
        return i3;
    }
}
