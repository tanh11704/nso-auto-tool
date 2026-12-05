package defpackage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: ChunkSeqReaderPng.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class N8 extends L8 {
    public Dh n;
    public Dh o;
    public Mb p;
    public int q = -1;
    public V1 r = null;
    public long t = 0;
    public boolean u = true;
    public final HashSet v = new HashSet();
    public long w = 0;
    public long x = 0;
    public long y = 0;
    public final int A = 4;
    public final boolean s = false;
    public final C0548ni z = new C0548ni(18);

    public final C0439kh D() {
        Lb lb = this.j;
        if (lb instanceof C0439kh) {
            return (C0439kh) lb;
        }
        return null;
    }

    @Override // defpackage.L8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.q != 6) {
            this.q = 6;
        }
        super.close();
    }

    @Override // defpackage.L8
    public final C0439kh o(String str) {
        return new C0439kh(str, this.s, this.o, this.p);
    }

    @Override // defpackage.L8
    public final boolean q(String str) {
        return str.equals("IDAT");
    }

    @Override // defpackage.L8
    public final void t(K8 k8) {
        Go jo;
        super.t(k8);
        J8 j8 = k8.c;
        boolean zEquals = j8.c.equals("IHDR");
        int i = j8.a;
        if (zEquals) {
            byte[] bArr = I8.a;
            Character.isUpperCase("IHDR".charAt(0));
            Character.isUpperCase("IHDR".charAt(1));
            Character.isUpperCase("IHDR".charAt(3));
            if (i != 13) {
                throw new Zo("Bad IDHR len " + i);
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(j8.d);
            int iD = Vo.d(byteArrayInputStream);
            int iD2 = Vo.d(byteArrayInputStream);
            int iA = Vo.a(byteArrayInputStream);
            int iA2 = Vo.a(byteArrayInputStream);
            int iA3 = Vo.a(byteArrayInputStream);
            int iA4 = Vo.a(byteArrayInputStream);
            int iA5 = Vo.a(byteArrayInputStream);
            if (iD < 1 || iD2 < 1 || iA3 != 0 || iA4 != 0) {
                throw new C0090ap("bad IHDR: col/row/compmethod/filmethod invalid");
            }
            if (iA != 1 && iA != 2 && iA != 4 && iA != 8 && iA != 16) {
                throw new C0090ap("bad IHDR: bitdepth invalid");
            }
            if (iA5 < 0 || iA5 > 1) {
                throw new C0090ap("bad IHDR: interlace invalid");
            }
            if (iA2 != 0) {
                if (iA2 == 6 || iA2 == 2) {
                    if (iA != 8 && iA != 16) {
                        throw new C0090ap("bad IHDR: bitdepth invalid");
                    }
                } else if (iA2 != 3) {
                    if (iA2 != 4) {
                        throw new C0090ap("bad IHDR: invalid colormodel");
                    }
                    if (iA != 8) {
                        throw new C0090ap("bad IHDR: bitdepth invalid");
                    }
                } else if (iA == 16) {
                    throw new C0090ap("bad IHDR: bitdepth invalid");
                }
            }
            Dh dh = new Dh(iD, (iA2 & 4) != 0, iD2, iA2 == 0 || iA2 == 4, (iA2 & 1) != 0, iA);
            this.n = dh;
            this.o = dh;
            if (iA5 == 1) {
                this.p = new Mb(dh);
            }
            this.r = new V1(2);
        }
        int i2 = k8.b;
        if (i2 == 1) {
            byte[] bArr2 = I8.a;
            if (!Character.isUpperCase(j8.c.charAt(0))) {
                this.t += (long) i;
            }
        }
        if (i2 != 1) {
            return;
        }
        C0548ni c0548ni = this.z;
        Dh dh2 = this.n;
        c0548ni.getClass();
        String str = j8.c;
        Go io = null;
        if (str.equals("IDAT")) {
            jo = new Ko(dh2, 1);
        } else if (str.equals("IHDR")) {
            jo = new Ho(dh2, 2);
        } else if (str.equals("PLTE")) {
            jo = new Oo(dh2);
        } else if (str.equals("IEND")) {
            jo = new Io(dh2, 3);
        } else if (str.equals("tEXt")) {
            jo = new Ro(dh2);
        } else if (str.equals("iTXt")) {
            jo = new Mo(dh2);
        } else if (str.equals("zTXt")) {
            jo = new Uo(dh2);
        } else if (str.equals("bKGD")) {
            jo = new Io(dh2, 0);
        } else if (str.equals("gAMA")) {
            jo = new Io(dh2, 1);
        } else if (str.equals("pHYs")) {
            jo = new Io(dh2, 4);
        } else if (str.equals("iCCP")) {
            jo = new Io(dh2, 2);
        } else if (str.equals("tIME")) {
            jo = new Io(dh2, 6);
        } else if (str.equals("tRNS")) {
            jo = new So(dh2);
        } else if (str.equals("cHRM")) {
            jo = new Ho(dh2, 1);
        } else if (str.equals("sBIT")) {
            jo = new Ho(dh2, 4);
        } else if (str.equals("sRGB")) {
            jo = new Ho(dh2, 5);
        } else if (str.equals("hIST")) {
            jo = new Lo(dh2);
        } else if (str.equals("sPLT")) {
            jo = new Po(dh2);
        } else if (str.equals("fdAT")) {
            jo = new Ko(dh2, 0);
        } else if (str.equals("acTL")) {
            jo = new Ho(dh2, 0);
        } else {
            jo = str.equals("fcTL") ? new Jo(dh2) : null;
        }
        String str2 = j8.c;
        if (jo == null) {
            if (str2.equals("oFFs")) {
                io = new Ho(dh2, 3);
            } else if (str2.equals("sTER")) {
                io = new Io(dh2, 5);
            }
            jo = io;
        }
        if (jo == null) {
            jo = new Ko(str2, dh2);
        }
        jo.c = j8;
        if (j8.d != null) {
            jo.b(j8);
        }
        V1 v1 = this.r;
        v1.getClass();
        ((ArrayList) v1.c).add(jo);
        jo.a.equals("PLTE");
    }

    @Override // defpackage.L8
    public final boolean u() {
        return this.u;
    }

    @Override // defpackage.L8
    public final boolean v(int i, String str) {
        int iS;
        long j = this.w;
        if (j > 0 && ((long) i) + this.i > j) {
            throw new C0090ap("Maximum total bytes to read exceeeded: " + this.w + " offset:" + this.i + " len=" + i);
        }
        if (this.v.contains(str)) {
            return true;
        }
        byte[] bArr = I8.a;
        if (Character.isUpperCase(str.charAt(0))) {
            return false;
        }
        long j2 = this.x;
        if (j2 > 0 && i > j2) {
            return true;
        }
        long j3 = this.y;
        if ((j3 <= 0 || i <= j3 - this.t) && (iS = P5.s(this.A)) != 0) {
            return iS == 1 && !(Character.isUpperCase(str.charAt(3)) ^ true);
        }
        return true;
    }

    @Override // defpackage.L8
    public final void x(int i, String str, long j) {
        if (str.equals("IHDR")) {
            if (this.q >= 0) {
                throw new C0090ap("unexpected chunk ".concat(str));
            }
            this.q = 0;
        } else if (str.equals("PLTE")) {
            int i2 = this.q;
            if (i2 != 0 && i2 != 1) {
                throw new C0090ap("unexpected chunk here ".concat(str));
            }
            this.q = 2;
        } else if (str.equals("IDAT")) {
            int i3 = this.q;
            if (i3 < 0 || i3 > 4) {
                throw new C0090ap("unexpected chunk ".concat(str));
            }
            this.q = 4;
        } else if (!str.equals("IEND")) {
            int i4 = this.q;
            if (i4 <= 1) {
                this.q = 1;
            } else if (i4 <= 3) {
                this.q = 3;
            } else {
                this.q = 5;
            }
        } else {
            if (this.q < 4) {
                throw new C0090ap("unexpected chunk ".concat(str));
            }
            this.q = 6;
        }
        super.x(i, str, j);
    }
}
