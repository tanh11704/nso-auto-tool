package defpackage;

/* JADX INFO: renamed from: i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0356i4 extends Au.a {
    public final int a = 0;
    public final Au b;

    public C0356i4(Au au) {
        if (au == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.b = au;
    }

    @Override // Au.a
    public final int a() {
        return this.a;
    }

    @Override // Au.a
    public final Au b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Au.a)) {
            return false;
        }
        Au.a aVar = (Au.a) obj;
        return this.a == aVar.a() && this.b.equals(aVar.b());
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Event{eventCode=" + this.a + ", surfaceOutput=" + this.b + "}";
    }
}
