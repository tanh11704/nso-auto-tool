package defpackage;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: DeflatedChunksSet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Lb {
    public byte[] a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Inflater f;
    public final boolean g;
    public Kb h;
    public final boolean i;
    public long j = 0;
    public long k = 0;
    public final String l;

    public Lb(String str, boolean z, int i, int i2) {
        this.e = 1;
        this.l = str;
        this.i = z;
        this.c = i;
        if (i < 1 || i2 < i) {
            throw new Zo(Yt.c(i, "bad inital row len "));
        }
        this.f = new Inflater();
        this.g = true;
        this.a = new byte[i2];
        this.d = -1;
        this.e = 1;
        try {
            e(i);
        } catch (RuntimeException e) {
            a();
            throw e;
        }
    }

    public void a() {
        throw null;
    }

    public final boolean b() {
        int i;
        try {
            int i2 = this.e;
            if (i2 == 2) {
                throw new Zo("invalid state");
            }
            if (V0.k(i2)) {
                return false;
            }
            byte[] bArr = this.a;
            if (bArr == null || bArr.length < this.c) {
                this.a = new byte[this.c];
            }
            if (this.b < this.c && !this.f.finished()) {
                try {
                    Inflater inflater = this.f;
                    byte[] bArr2 = this.a;
                    int i3 = this.b;
                    int iInflate = inflater.inflate(bArr2, i3, this.c - i3);
                    this.b += iInflate;
                    this.k += (long) iInflate;
                } catch (DataFormatException e) {
                    throw new C0090ap("error decompressing zlib stream ", e);
                }
            }
            if (this.b != this.c) {
                if (this.f.finished()) {
                    i = this.b > 0 ? 2 : 3;
                } else {
                    i = 1;
                }
            }
            this.e = i;
            if (i != 2) {
                return false;
            }
            d();
            return true;
        } catch (RuntimeException e2) {
            a();
            throw e2;
        }
    }

    public final void c() {
        if (V0.k(this.e)) {
            return;
        }
        this.e = 3;
    }

    public void d() {
        throw null;
    }

    public final void e(int i) {
        this.b = 0;
        this.d++;
        if (i < 1) {
            this.c = 0;
            c();
        } else {
            if (this.f.finished()) {
                this.c = 0;
                c();
                return;
            }
            this.e = 1;
            this.c = i;
            if (this.i) {
                return;
            }
            b();
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("idatSet : ");
        sb.append(this.h.c.c);
        sb.append(" state=");
        int i = this.e;
        if (i == 1) {
            str = "WAITING_FOR_INPUT";
        } else if (i == 2) {
            str = "ROW_READY";
        } else if (i != 3) {
            str = i != 4 ? "null" : "CLOSED";
        } else {
            str = "DONE";
        }
        sb.append(str);
        sb.append(" rows=");
        sb.append(this.d);
        sb.append(" bytes=");
        sb.append(this.j);
        sb.append("/");
        sb.append(this.k);
        return new StringBuilder(sb.toString()).toString();
    }
}
