package defpackage;

import android.view.Surface;

/* JADX INFO: renamed from: l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0462l4 extends Iu.c {
    public final int a;
    public final Surface b;

    public C0462l4(int i, Surface surface) {
        this.a = i;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.b = surface;
    }

    @Override // Iu.c
    public final int a() {
        return this.a;
    }

    @Override // Iu.c
    public final Surface b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Iu.c)) {
            return false;
        }
        Iu.c cVar = (Iu.c) obj;
        return this.a == cVar.a() && this.b.equals(cVar.b());
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Result{resultCode=" + this.a + ", surface=" + this.b + "}";
    }
}
