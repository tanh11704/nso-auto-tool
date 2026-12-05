package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: sn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NumberedSplitRandomAccessFile.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0732sn extends RandomAccessFile {
    public final long b;
    public final File[] c;
    public RandomAccessFile d;
    public final byte[] e;
    public int f;
    public final String g;

    public C0732sn(File file, File[] fileArr) throws IOException {
        super(file, "r");
        this.e = new byte[1];
        this.f = 0;
        close();
        int i = 1;
        for (File file2 : fileArr) {
            String name = file2.getName();
            String strSubstring = !name.contains(".") ? "" : name.substring(name.lastIndexOf(".") + 1);
            try {
                if (i != Integer.parseInt(strSubstring)) {
                    throw new IOException("Split file number " + i + " does not exist");
                }
                i++;
            } catch (NumberFormatException unused) {
                throw new IOException(V0.r("Split file extension not in expected format. Found: ", strSubstring, " expected of format: .001, .002, etc"));
            }
        }
        this.d = new RandomAccessFile(file, "r");
        this.c = fileArr;
        this.b = file.length();
        this.g = "r";
    }

    public final void a(int i) throws IOException {
        if (this.f == i) {
            return;
        }
        File[] fileArr = this.c;
        if (i > fileArr.length - 1) {
            throw new IOException("split counter greater than number of split files");
        }
        RandomAccessFile randomAccessFile = this.d;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.d = new RandomAccessFile(fileArr[i], this.g);
        this.f = i;
    }

    @Override // java.io.RandomAccessFile
    public final long getFilePointer() {
        return this.d.getFilePointer();
    }

    @Override // java.io.RandomAccessFile
    public final long length() {
        return this.d.length();
    }

    @Override // java.io.RandomAccessFile
    public final int read() {
        byte[] bArr = this.e;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.RandomAccessFile
    public final void seek(long j) throws IOException {
        long j2 = this.b;
        int i = (int) (j / j2);
        if (i != this.f) {
            a(i);
        }
        this.d.seek(j - (((long) i) * j2));
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        throw null;
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public final void write(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d.read(bArr, i, i2);
        if (i3 != -1) {
            return i3;
        }
        int i4 = this.f;
        if (i4 == this.c.length - 1) {
            return -1;
        }
        a(i4 + 1);
        return read(bArr, i, i2);
    }
}
