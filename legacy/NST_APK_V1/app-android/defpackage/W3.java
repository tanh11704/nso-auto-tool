package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class W3 extends Wh {
    public final C0381iv a;
    public final long b;
    public final int c;
    public final Matrix d;

    public W3(C0381iv c0381iv, long j, int i, Matrix matrix) {
        if (c0381iv == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.a = c0381iv;
        this.b = j;
        this.c = i;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.d = matrix;
    }

    @Override // defpackage.Eh
    public final C0381iv b() {
        return this.a;
    }

    @Override // defpackage.Eh
    public final int c() {
        return this.c;
    }

    @Override // defpackage.Wh
    public final Matrix d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Wh)) {
            return false;
        }
        Wh wh = (Wh) obj;
        W3 w3 = (W3) wh;
        if (this.a.equals(w3.a)) {
            if (this.b == w3.b && this.c == w3.c && this.d.equals(wh.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.Eh
    public final long getTimestamp() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + "}";
    }
}
