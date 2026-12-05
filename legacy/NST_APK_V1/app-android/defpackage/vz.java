package defpackage;

/* JADX INFO: compiled from: ZoomStateImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class vz {
    public float a;
    public final float b;
    public final float c;
    public float d;

    public vz(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public final float a() {
        return this.d;
    }

    public final float b() {
        return this.b;
    }

    public final float c() {
        return this.c;
    }

    public final float d() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final void e() {
        float f = 1.0f;
        float f2 = this.c;
        float f3 = this.b;
        if (1.0f > f3 || 1.0f < f2) {
            throw new IllegalArgumentException("Requested zoomRatio 1.0 is not within valid range [" + f2 + " , " + f3 + "]");
        }
        this.a = 1.0f;
        if (f3 == f2) {
            f = 0.0f;
        } else if (1.0f != f3) {
            if (1.0f == f2) {
                f = 0.0f;
            } else {
                float f4 = 1.0f / f2;
                f = (1.0f - f4) / ((1.0f / f3) - f4);
            }
        }
        this.d = f;
    }
}
