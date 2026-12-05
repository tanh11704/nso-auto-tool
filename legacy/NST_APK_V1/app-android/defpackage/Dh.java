package defpackage;

/* JADX INFO: compiled from: ImageInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Dh {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public Dh(int i, boolean z, int i2, boolean z2, boolean z3, int i3) {
        this.a = i;
        this.b = i2;
        this.e = z;
        this.g = z3;
        this.f = z2;
        if (z2 && z3) {
            throw new Zo("palette and greyscale are mutually exclusive");
        }
        int i4 = (z2 || z3) ? z ? 2 : 1 : z ? 4 : 3;
        this.d = i4;
        this.c = i3;
        int i5 = i4 * i3;
        this.h = i5;
        this.i = (i5 + 7) / 8;
        this.j = ((i5 * i) + 7) / 8;
        int i6 = i4 * i;
        this.k = i6;
        if (i3 == 1 || i3 == 2 || i3 == 4) {
            if (!z3 && !z2) {
                throw new Zo(Yt.c(i3, "only indexed or grayscale can have bitdepth="));
            }
        } else if (i3 != 8) {
            if (i3 != 16) {
                throw new Zo(Yt.c(i3, "invalid bitdepth="));
            }
            if (z3) {
                throw new Zo(Yt.c(i3, "indexed can't have bitdepth="));
            }
        }
        if (i < 1 || i > 16777216) {
            throw new Zo(V0.p("invalid cols=", i, " ???"));
        }
        if (i2 < 1 || i2 > 16777216) {
            throw new Zo(V0.p("invalid rows=", i2, " ???"));
        }
        if (i6 < 1) {
            throw new Zo("invalid image parameters (overflow?)");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Dh.class != obj.getClass()) {
            return false;
        }
        Dh dh = (Dh) obj;
        return this.e == dh.e && this.c == dh.c && this.a == dh.a && this.f == dh.f && this.g == dh.g && this.b == dh.b;
    }

    public final int hashCode() {
        return (((((((((((this.e ? 1231 : 1237) + 31) * 31) + this.c) * 31) + this.a) * 31) + (this.f ? 1231 : 1237)) * 31) + (this.g ? 1231 : 1237)) * 31) + this.b;
    }

    public final String toString() {
        return "ImageInfo [cols=" + this.a + ", rows=" + this.b + ", bitDepth=" + this.c + ", channels=" + this.d + ", alpha=" + this.e + ", greyscale=" + this.f + ", indexed=" + this.g + "]";
    }
}
