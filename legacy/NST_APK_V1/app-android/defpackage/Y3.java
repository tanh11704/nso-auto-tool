package defpackage;

/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Y3 extends Ti.a {
    public final AbstractC0518mo<byte[]> a;

    public Y3(AbstractC0518mo<byte[]> abstractC0518mo, C0690rh.f fVar) {
        if (abstractC0518mo == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = abstractC0518mo;
        throw new NullPointerException("Null outputFileOptions");
    }

    @Override // Ti.a
    public final C0690rh.f a() {
        return null;
    }

    @Override // Ti.a
    public final AbstractC0518mo<byte[]> b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Ti.a)) {
            return false;
        }
        Ti.a aVar = (Ti.a) obj;
        if (!this.a.equals(aVar.b())) {
            return false;
        }
        aVar.a();
        throw null;
    }

    public final int hashCode() {
        this.a.hashCode();
        throw null;
    }

    public final String toString() {
        return "In{packet=" + this.a + ", outputFileOptions=" + ((Object) null) + "}";
    }
}
