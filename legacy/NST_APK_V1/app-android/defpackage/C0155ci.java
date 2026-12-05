package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: ci, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InflaterInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0155ci extends AbstractC0541nb {
    public Inflater d;
    public final byte[] e;
    public final byte[] f;
    public int g;

    public C0155ci(O8 o8, int i) {
        super(o8);
        this.f = new byte[1];
        this.d = new Inflater(true);
        this.e = new byte[i];
    }

    @Override // defpackage.AbstractC0541nb
    public final void a(InputStream inputStream) {
        Inflater inflater = this.d;
        if (inflater != null) {
            inflater.end();
            this.d = null;
        }
        super.a(inputStream);
    }

    @Override // defpackage.AbstractC0541nb, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Inflater inflater = this.d;
        if (inflater != null) {
            inflater.end();
        }
        super.close();
    }

    @Override // defpackage.AbstractC0541nb
    public final void o(PushbackInputStream pushbackInputStream) throws IOException {
        int remaining = this.d.getRemaining();
        if (remaining > 0) {
            pushbackInputStream.unread(this.b.d, this.g - remaining, remaining);
        }
    }

    @Override // defpackage.AbstractC0541nb, java.io.InputStream
    public final int read() {
        byte[] bArr = this.f;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // defpackage.AbstractC0541nb, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // defpackage.AbstractC0541nb, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        while (true) {
            try {
                int iInflate = this.d.inflate(bArr, i, i2);
                if (iInflate != 0) {
                    return iInflate;
                }
                if (!this.d.finished() && !this.d.needsDictionary()) {
                    if (this.d.needsInput()) {
                        byte[] bArr2 = this.e;
                        int i3 = this.b.read(bArr2, 0, bArr2.length);
                        this.g = i3;
                        if (i3 != -1) {
                            this.d.setInput(bArr2, 0, i3);
                        } else {
                            throw new EOFException("Unexpected end of input stream");
                        }
                    }
                }
                return -1;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
    }
}
