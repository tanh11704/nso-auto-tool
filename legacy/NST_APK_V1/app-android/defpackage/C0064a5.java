package defpackage;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BufferedStreamFeeder.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0064a5 implements Closeable {
    public InputStream b;
    public int d;
    public int e;
    public boolean f = false;
    public boolean g = true;
    public byte[] c = new byte[16384];

    public C0064a5(ByteArrayInputStream byteArrayInputStream) {
        this.b = byteArrayInputStream;
    }

    public final int a(InterfaceC0076ah interfaceC0076ah, int i) {
        if (this.d <= 0 && !this.f) {
            try {
                this.e = 0;
                int i2 = this.b.read(this.c);
                this.d = i2;
                if (i2 == 0) {
                    throw new C0090ap("This should not happen: stream.read(buf) returned 0");
                }
                if (i2 < 0) {
                    close();
                }
            } catch (IOException e) {
                throw new C0090ap(e);
            }
        }
        if (i <= 0 || i >= this.d) {
            i = this.d;
        }
        if (i <= 0) {
            if (this.f) {
                return interfaceC0076ah.isDone() ? -1 : 0;
            }
            throw new C0090ap("This should not happen");
        }
        int iA = interfaceC0076ah.a(this.e, i, this.c);
        if (iA > 0) {
            this.e += iA;
            this.d -= iA;
        }
        if (iA > 0) {
            return iA;
        }
        if (interfaceC0076ah.isDone()) {
            return -1;
        }
        throw new C0090ap("This should not happen!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f = true;
        this.c = null;
        this.d = 0;
        this.e = 0;
        InputStream inputStream = this.b;
        if (inputStream != null && this.g) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
        this.b = null;
    }
}
