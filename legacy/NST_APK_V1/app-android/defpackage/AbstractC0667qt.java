package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: qt, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SplitInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0667qt extends InputStream {
    public RandomAccessFile b;
    public final File c;
    public final boolean d;
    public int e;
    public final byte[] f = new byte[1];

    public AbstractC0667qt(File file, boolean z, int i) {
        this.e = 0;
        this.b = new RandomAccessFile(file, "r");
        this.c = file;
        this.d = z;
        if (z) {
            this.e = i;
        }
    }

    public abstract File a(int i);

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        RandomAccessFile randomAccessFile = this.b;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    public final void o(int i) throws IOException {
        File fileA = a(i);
        if (fileA.exists()) {
            this.b.close();
            this.b = new RandomAccessFile(fileA, "r");
        } else {
            throw new FileNotFoundException("zip split file does not exist: " + fileA);
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f;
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
        int i3 = this.b.read(bArr, i, i2);
        if ((i3 == i2 && i3 != -1) || !this.d) {
            return i3;
        }
        o(this.e + 1);
        this.e++;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.b.read(bArr, i3, i2 - i3);
        return i4 > 0 ? i3 + i4 : i3;
    }
}
