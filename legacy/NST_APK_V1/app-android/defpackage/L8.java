package defpackage;

import java.io.Closeable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.microedition.pki.CertificateException;

/* JADX INFO: compiled from: ChunkSeqReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class L8 implements InterfaceC0076ah, Closeable {
    public static final Logger m = Logger.getLogger(L8.class.getName());
    public final int b;
    public final byte[] c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public Lb j;
    public K8 k;
    public final int l;

    /* JADX INFO: compiled from: ChunkSeqReader.java */
    public class a extends Kb {
        public a(int i, String str, boolean z, long j, Lb lb) {
            super(i, str, j, lb);
        }

        @Override // defpackage.K8
        public final void b() {
            int iE;
            if (!this.i || !this.c.c.equals("fdAT") || this.k < 0 || (iE = Vo.e(0, this.j)) == this.k) {
                L8.this.t(this);
                return;
            }
            throw new C0090ap("bad chunk sequence for fDAT chunk " + iE + " expected " + this.k);
        }
    }

    public L8() {
        Charset charset = Vo.a;
        this.c = new byte[8];
        this.d = 0;
        this.f = false;
        this.g = false;
        this.h = 0;
        this.i = 0L;
        this.l = 1;
        this.b = 8;
        this.e = false;
    }

    @Override // defpackage.InterfaceC0076ah
    public int a(int i, int i2, byte[] bArr) {
        if (this.g) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            throw new C0090ap(Yt.c(i2, "This should not happen. Bad length: "));
        }
        boolean z = this.e;
        byte[] bArr2 = this.c;
        if (z) {
            K8 k8 = this.k;
            if (k8 != null && !k8.isDone()) {
                int iA = this.k.a(i, i2, bArr);
                if (iA < 0) {
                    return -1;
                }
                this.i += (long) iA;
                return iA;
            }
            int i3 = this.d;
            int i4 = 8 - i3;
            if (i4 <= i2) {
                i2 = i4;
            }
            System.arraycopy(bArr, i, bArr2, i3, i2);
            int i5 = this.d + i2;
            this.d = i5;
            this.i += (long) i2;
            if (i5 == 8) {
                this.h++;
                int iE = Vo.e(0, bArr2);
                byte[] bArr3 = I8.a;
                x(iE, bArr2.length < 8 ? "?" : I8.b(4, 4, bArr2), this.i - 8);
                this.d = 0;
            }
        } else {
            int i6 = this.d;
            int i7 = this.b;
            int i8 = i7 - i6;
            if (i8 <= i2) {
                i2 = i8;
            }
            System.arraycopy(bArr, i, bArr2, i6, i2);
            int i9 = this.d + i2;
            this.d = i9;
            if (i9 == i7) {
                Charset charset = Vo.a;
                if (!Arrays.equals(bArr2, new byte[]{-119, 80, 78, 71, CertificateException.UNSUPPORTED_PUBLIC_KEY_TYPE, 10, 26, 10})) {
                    throw new Yo("Bad signature:" + Arrays.toString(bArr2));
                }
                this.d = 0;
                this.e = true;
            }
            this.i += (long) i2;
        }
        return i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Lb lb = this.j;
        if (lb != null) {
            lb.a();
        }
        this.g = true;
    }

    @Override // defpackage.InterfaceC0076ah
    public final boolean isDone() {
        return this.f;
    }

    public abstract C0439kh o(String str);

    public boolean q(String str) {
        return false;
    }

    public void t(K8 k8) {
        if (this.h == 1 && !"IHDR".equals(k8.c.c)) {
            String strD = Yt.d(new StringBuilder("Bad first chunk: "), k8.c.c, " expected: IHDR");
            int i = this.l;
            char c = 1;
            if (i == 1) {
                c = 0;
            } else if (i != 2) {
                c = 3;
                if (i != 3) {
                    if (i != 4) {
                        throw null;
                    }
                    c = 5;
                }
            }
            if (c < 5) {
                throw new C0090ap(strD);
            }
            m.warning(strD);
        }
        if (k8.c.c.equals("IEND")) {
            this.f = true;
            close();
        }
    }

    public boolean u() {
        return true;
    }

    public boolean v(int i, String str) {
        return false;
    }

    public void x(int i, String str, long j) {
        boolean z;
        int i2;
        Level level = Level.FINE;
        Logger logger = m;
        if (logger.isLoggable(level)) {
            logger.fine("New chunk: " + str + " " + i + " off:" + j);
        }
        if (str.length() != 4 || !I8.b.matcher(str).matches()) {
            throw new C0090ap("Bad chunk id: ".concat(str));
        }
        if (i < 0) {
            throw new C0090ap(Yt.c(i, "Bad chunk len: "));
        }
        str.equals("IDAT");
        boolean zU = u();
        boolean zV = v(i, str);
        boolean zQ = q(str);
        Lb lb = this.j;
        if (lb == null || (i2 = lb.e) == 4 || i2 == 4) {
            z = false;
        } else {
            String str2 = lb.l;
            if (str.equals(str2)) {
                z = true;
            } else {
                if (!V0.k(lb.e)) {
                    throw new C0090ap("Unexpected chunk " + str + " while " + str2 + " set is not done");
                }
                if (lb.e != 4) {
                    lb.a();
                }
                z = false;
            }
        }
        if (!zQ || zV) {
            this.k = new M8(this, i, str, j, zV ? 3 : 1);
        } else {
            if (!z) {
                Lb lb2 = this.j;
                if (lb2 != null && !V0.k(lb2.e)) {
                    throw new C0090ap("new IDAT-like chunk when previous was not done");
                }
                this.j = o(str);
            }
            this.k = new a(i, str, zU, j, this.j);
        }
        K8 k8 = this.k;
        if (k8 == null || zU) {
            return;
        }
        k8.f = false;
    }
}
