package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ZipInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class qz extends InputStream {
    public final PushbackInputStream b;
    public AbstractC0541nb c;
    public final C0391j5 d;
    public final char[] e;
    public C0193dk f;
    public final CRC32 g;
    public boolean h;
    public final C0321h5 i;
    public boolean j;
    public boolean k;

    public qz(AbstractC0667qt abstractC0667qt, char[] cArr) {
        C0321h5 c0321h5 = new C0321h5(4096, 2);
        this.d = new C0391j5(3);
        this.g = new CRC32();
        this.h = false;
        this.j = false;
        this.k = false;
        this.b = new PushbackInputStream(abstractC0667qt, 4096);
        this.e = cArr;
        this.i = c0321h5;
    }

    public final void a() throws IOException {
        boolean z;
        long jO;
        long jO2;
        AbstractC0541nb abstractC0541nb = this.c;
        PushbackInputStream pushbackInputStream = this.b;
        abstractC0541nb.o(pushbackInputStream);
        this.c.a(pushbackInputStream);
        C0193dk c0193dk = this.f;
        if (c0193dk.m && !this.h) {
            List<C0222ee> list = c0193dk.q;
            if (list != null) {
                Iterator<C0222ee> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (it.next().c == 1) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            C0391j5 c0391j5 = this.d;
            c0391j5.getClass();
            byte[] bArr = new byte[4];
            Vi.o(pushbackInputStream, bArr);
            C0391j5 c0391j6 = (C0391j5) c0391j5.b;
            long jP = c0391j6.p(0, bArr);
            if (jP == 134695760) {
                Vi.o(pushbackInputStream, bArr);
                jP = c0391j6.p(0, bArr);
            }
            if (z) {
                byte[] bArr2 = (byte[]) c0391j6.c;
                C0391j5.m(pushbackInputStream, bArr2, bArr2.length);
                jO = c0391j6.p(0, bArr2);
                C0391j5.m(pushbackInputStream, bArr2, bArr2.length);
                jO2 = c0391j6.p(0, bArr2);
            } else {
                jO = c0391j6.o(pushbackInputStream);
                jO2 = c0391j6.o(pushbackInputStream);
            }
            C0193dk c0193dk2 = this.f;
            c0193dk2.g = jO;
            c0193dk2.h = jO2;
            c0193dk2.f = jP;
        }
        C0193dk c0193dk3 = this.f;
        int i = c0193dk3.l;
        CRC32 crc32 = this.g;
        if ((i == 4 && P5.g(c0193dk3.o.c, 2)) || this.f.f == crc32.getValue()) {
            this.f = null;
            crc32.reset();
            this.k = true;
        } else {
            C0193dk c0193dk4 = this.f;
            if (c0193dk4.k) {
                P5.g(2, c0193dk4.l);
            }
            throw new oz("Reached end of entry, but crc verification failed for " + this.f.j, 0);
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (this.j) {
            throw new IOException("Stream closed");
        }
        return !this.k ? 1 : 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.j) {
            return;
        }
        AbstractC0541nb abstractC0541nb = this.c;
        if (abstractC0541nb != null) {
            abstractC0541nb.close();
        }
        this.j = true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0236  */
    /* JADX WARN: Code duplicated, block: B:106:0x023c  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d7  */
    public final C0193dk o(C0759te c0759te) throws IOException {
        String str;
        List<C0222ee> listEmptyList;
        int i;
        int i2;
        long j;
        int i3;
        O8 szVar;
        AbstractC0541nb dt;
        PushbackInputStream pushbackInputStream = this.b;
        C0321h5 c0321h5 = this.i;
        Charset charset = (Charset) c0321h5.b;
        C0391j5 c0391j5 = this.d;
        c0391j5.getClass();
        C0193dk c0193dk = new C0193dk();
        byte[] bArr = new byte[4];
        C0391j5 c0391j6 = (C0391j5) c0391j5.b;
        int iO = c0391j6.o(pushbackInputStream);
        if (iO == 808471376) {
            iO = c0391j6.o(pushbackInputStream);
        }
        long j2 = -1;
        if (iO != 67324752) {
            str = "/";
            c0193dk = null;
        } else {
            byte[] bArr2 = (byte[]) c0391j6.a;
            C0391j5.m(pushbackInputStream, bArr2, bArr2.length);
            C0391j5.q(0, bArr2);
            byte[] bArr3 = new byte[2];
            if (Vi.o(pushbackInputStream, bArr3) != 2) {
                throw new oz("Could not read enough bytes for generalPurposeFlags");
            }
            c0193dk.k = C0505mb.A(bArr3[0], 0);
            c0193dk.m = C0505mb.A(bArr3[0], 3);
            c0193dk.p = C0505mb.A(bArr3[1], 3);
            c0193dk.c = (byte[]) bArr3.clone();
            C0391j5.m(pushbackInputStream, bArr2, bArr2.length);
            c0193dk.d = P5.f(C0391j5.q(0, bArr2));
            c0193dk.e = c0391j6.o(pushbackInputStream);
            Vi.o(pushbackInputStream, bArr);
            c0193dk.f = c0391j6.p(0, bArr);
            byte[] bArr4 = (byte[]) c0391j6.c;
            Arrays.fill(bArr4, (byte) 0);
            C0391j5.m(pushbackInputStream, bArr4, 4);
            c0193dk.g = c0391j6.p(0, bArr4);
            Arrays.fill(bArr4, (byte) 0);
            C0391j5.m(pushbackInputStream, bArr4, 4);
            c0193dk.h = c0391j6.p(0, bArr4);
            C0391j5.m(pushbackInputStream, bArr2, bArr2.length);
            int iQ = C0391j5.q(0, bArr2);
            C0391j5.m(pushbackInputStream, bArr2, bArr2.length);
            c0193dk.i = C0391j5.q(0, bArr2);
            if (iQ <= 0) {
                throw new oz("Invalid entry name in local file header");
            }
            byte[] bArr5 = new byte[iQ];
            Vi.o(pushbackInputStream, bArr5);
            String strO = C0509mf.o(bArr5, c0193dk.p, charset);
            c0193dk.j = strO;
            str = "/";
            c0193dk.r = strO.endsWith(str) || strO.endsWith("\\");
            int i4 = c0193dk.i;
            if (i4 > 0) {
                if (i4 < 4) {
                    if (i4 > 0) {
                        pushbackInputStream.skip(i4);
                    }
                    listEmptyList = null;
                } else {
                    byte[] bArr6 = new byte[i4];
                    Vi.o(pushbackInputStream, bArr6);
                    try {
                        listEmptyList = c0391j5.i(i4, bArr6);
                    } catch (Exception unused) {
                        listEmptyList = Collections.emptyList();
                    }
                }
                c0193dk.q = listEmptyList;
            }
            List<C0222ee> list = c0193dk.q;
            if (list != null && list.size() > 0) {
                lz lzVarR = C0391j5.r(c0193dk.q, (C0391j5) c0391j5.b, c0193dk.h, c0193dk.g, 0L, 0);
                if (lzVarR != null) {
                    c0193dk.n = lzVarR;
                    long j3 = lzVarR.d;
                    if (j3 != -1) {
                        c0193dk.h = j3;
                    }
                    long j4 = lzVarR.c;
                    if (j4 != -1) {
                        c0193dk.g = j4;
                    }
                }
            }
            C0391j5.j(c0193dk, c0391j6);
            if (c0193dk.k && c0193dk.l != 4) {
                if (C0505mb.A(c0193dk.c[0], 6)) {
                    c0193dk.l = 3;
                } else {
                    c0193dk.l = 2;
                }
            }
        }
        this.f = c0193dk;
        if (c0193dk == null) {
            return null;
        }
        String str2 = c0193dk.j;
        if (!str2.endsWith(str) && !str2.endsWith("\\") && c0193dk.d == 1 && c0193dk.h < 0) {
            throw new IOException(Yt.d(new StringBuilder("Invalid local file header for: "), c0193dk.j, ". Uncompressed size has to be set for entry of compression type store which is not a directory"));
        }
        this.g.reset();
        C0193dk c0193dk2 = this.f;
        c0193dk2.f = c0759te.f;
        c0193dk2.g = c0759te.g;
        c0193dk2.h = c0759te.h;
        c0193dk2.r = c0759te.r;
        this.h = true;
        if (P5.g(Vi.i(c0193dk2), 1)) {
            j = c0193dk2.h;
        } else {
            if (!c0193dk2.m || this.h) {
                long j5 = c0193dk2.g;
                if (c0193dk2.k) {
                    i = 12;
                    if (P5.g(c0193dk2.l, 4)) {
                        C0243f c0243f = c0193dk2.o;
                        if (c0243f == null || (i2 = c0243f.d) == 0) {
                            throw new oz("AesExtraDataRecord not found or invalid for Aes encrypted entry");
                        }
                        i = 12 + P5.i(i2);
                    } else if (!P5.g(c0193dk2.l, 2)) {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
                j2 = j5 - ((long) i);
            }
            j = j2;
        }
        nz nzVar = new nz(pushbackInputStream, j);
        boolean z = c0193dk2.k;
        int i5 = c0321h5.a;
        if (z) {
            int i6 = c0193dk2.l;
            if (i6 == 4) {
                szVar = new U0(nzVar, c0193dk2, this.e, i5);
            } else {
                i3 = 2;
                if (i6 != 2) {
                    throw new oz(V0.r("Entry [", c0193dk2.j, "] Strong Encryption not supported"), 0);
                }
                szVar = new sz(nzVar, c0193dk2, this.e, i5);
            }
            if (Vi.i(c0193dk2) == i3) {
                dt = new C0155ci(szVar, i5);
            } else {
                dt = new Dt(szVar);
            }
            this.c = dt;
            this.k = false;
            return this.f;
        }
        szVar = new C0196dn(nzVar, c0193dk2, this.e, i5);
        i3 = 2;
        if (Vi.i(c0193dk2) == i3) {
            dt = new C0155ci(szVar, i5);
        } else {
            dt = new Dt(szVar);
        }
        this.c = dt;
        this.k = false;
        return this.f;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.j) {
            throw new IOException("Stream closed");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Negative read length");
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.f == null) {
            return -1;
        }
        try {
            int i3 = this.c.read(bArr, i, i2);
            if (i3 == -1) {
                a();
            } else {
                this.g.update(bArr, i, i3);
            }
            return i3;
        } catch (IOException e) {
            C0193dk c0193dk = this.f;
            if (c0193dk.k && P5.g(2, c0193dk.l)) {
                throw new oz(e.getMessage(), e.getCause());
            }
            throw e;
        }
    }
}
