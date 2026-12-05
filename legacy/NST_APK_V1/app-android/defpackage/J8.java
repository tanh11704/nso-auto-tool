package defpackage;

import java.util.logging.Logger;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ChunkRaw.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class J8 {
    public static final Logger h = Logger.getLogger(J8.class.getName());
    public final int a;
    public final byte[] b;
    public final String c;
    public final byte[] d;
    public long e = 0;
    public final byte[] f = new byte[4];
    public CRC32 g;

    public J8(int i, String str, boolean z) {
        this.d = null;
        this.a = i;
        this.c = str;
        byte[] bArr = I8.a;
        this.b = str.getBytes(Vo.a);
        for (int i2 = 0; i2 < 4; i2++) {
            byte b = this.b[i2];
            if (b < 65 || b > 122 || (b > 90 && b < 97)) {
                throw new Zo("Bad id chunk: must be ascii letters ".concat(str));
            }
        }
        if (z) {
            byte[] bArr2 = this.d;
            int i3 = this.a;
            if (bArr2 == null || bArr2.length < i3) {
                this.d = new byte[i3];
            }
        }
    }

    public final void a(int i, int i2, byte[] bArr) {
        if (this.g == null) {
            this.g = new CRC32();
        }
        this.g.update(bArr, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || J8.class != obj.getClass()) {
            return false;
        }
        J8 j8 = (J8) obj;
        String str = j8.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return this.e == j8.e;
    }

    public final int hashCode() {
        String str = this.c;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.e;
        return ((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("chunkid=");
        byte[] bArr = I8.a;
        sb.append(new String(this.b, Vo.a));
        sb.append(" len=");
        sb.append(this.a);
        return sb.toString();
    }
}
