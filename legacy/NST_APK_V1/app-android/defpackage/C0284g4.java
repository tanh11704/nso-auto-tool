package defpackage;

/* JADX INFO: renamed from: g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0284g4 extends C0739su.b {
    public final int a;
    public final int b;

    public C0284g4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.C0739su.b
    public final int a() {
        return this.a;
    }

    @Override // defpackage.C0739su.b
    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0739su.b)) {
            return false;
        }
        C0739su.b bVar = (C0739su.b) obj;
        return this.a == bVar.a() && this.b == bVar.b();
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureSettings{cameraMode=");
        sb.append(this.a);
        sb.append(", requiredMaxBitDepth=");
        return P5.m(sb, this.b, "}");
    }
}
