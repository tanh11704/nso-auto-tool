package defpackage;

/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class T3 extends Cb.a {
    public final int a;
    public final int b;
    public final C0607p5.a<Void> c;

    public T3(int i, int i2, C0607p5.a<Void> aVar) {
        this.a = i;
        this.b = i2;
        this.c = aVar;
    }

    @Override // Cb.a
    public final C0607p5.a<Void> a() {
        return this.c;
    }

    @Override // Cb.a
    public final int b() {
        return this.a;
    }

    @Override // Cb.a
    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Cb.a)) {
            return false;
        }
        Cb.a aVar = (Cb.a) obj;
        return this.a == aVar.b() && this.b == aVar.c() && this.c.equals(aVar.a());
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PendingSnapshot{jpegQuality=" + this.a + ", rotationDegrees=" + this.b + ", completer=" + this.c + "}";
    }
}
