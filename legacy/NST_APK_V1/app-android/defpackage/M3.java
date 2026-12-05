package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class M3 extends O5.f {
    public final String a;
    public final Class<?> b;
    public final C0414js c;
    public final InterfaceC0527mx<?> d;
    public final Size e;

    public M3(String str, Class<?> cls, C0414js c0414js, InterfaceC0527mx<?> interfaceC0527mx, Size size) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.a = str;
        this.b = cls;
        if (c0414js == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.c = c0414js;
        if (interfaceC0527mx == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.d = interfaceC0527mx;
        this.e = size;
    }

    @Override // O5.f
    public final C0414js a() {
        return this.c;
    }

    @Override // O5.f
    public final Size b() {
        return this.e;
    }

    @Override // O5.f
    public final InterfaceC0527mx<?> c() {
        return this.d;
    }

    @Override // O5.f
    public final String d() {
        return this.a;
    }

    @Override // O5.f
    public final Class<?> e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof O5.f)) {
            return false;
        }
        O5.f fVar = (O5.f) obj;
        if (this.a.equals(fVar.d()) && this.b.equals(fVar.e()) && this.c.equals(fVar.a()) && this.d.equals(fVar.c())) {
            Size size = this.e;
            if (size == null) {
                if (fVar.b() == null) {
                    return true;
                }
            } else if (size.equals(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        return iHashCode ^ (size == null ? 0 : size.hashCode());
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.a + ", useCaseType=" + this.b + ", sessionConfig=" + this.c + ", useCaseConfig=" + this.d + ", surfaceResolution=" + this.e + "}";
    }
}
