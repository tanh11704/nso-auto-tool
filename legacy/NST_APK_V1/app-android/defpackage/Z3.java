package defpackage;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: AutoValue_OpenGlRenderer_OutputSurface.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Z3 extends Xn.a {
    public final EGLSurface a;
    public final int b;
    public final int c;

    public Z3(EGLSurface eGLSurface, int i, int i2) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.a = eGLSurface;
        this.b = i;
        this.c = i2;
    }

    @Override // Xn.a
    public final EGLSurface a() {
        return this.a;
    }

    @Override // Xn.a
    public final int b() {
        return this.c;
    }

    @Override // Xn.a
    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Xn.a)) {
            return false;
        }
        Xn.a aVar = (Xn.a) obj;
        return this.a.equals(aVar.a()) && this.b == aVar.c() && this.c == aVar.b();
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return P5.m(sb, this.c, "}");
    }
}
