package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0498m4 extends Iu.d {
    public final Rect a;
    public final int b;
    public final int c;
    public final boolean d;
    public final Matrix e;

    public C0498m4(Rect rect, int i, int i2, boolean z, Matrix matrix) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.a = rect;
        this.b = i;
        this.c = i2;
        this.d = z;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.e = matrix;
    }

    @Override // Iu.d
    public final Rect a() {
        return this.a;
    }

    @Override // Iu.d
    public final int b() {
        return this.b;
    }

    @Override // Iu.d
    public final Matrix c() {
        return this.e;
    }

    @Override // Iu.d
    public final int d() {
        return this.c;
    }

    @Override // Iu.d
    public final boolean e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Iu.d)) {
            return false;
        }
        Iu.d dVar = (Iu.d) obj;
        return this.a.equals(dVar.a()) && this.b == dVar.b() && this.c == dVar.d() && this.d == dVar.e() && this.e.equals(dVar.c());
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ (this.d ? 1231 : 1237)) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "TransformationInfo{getCropRect=" + this.a + ", getRotationDegrees=" + this.b + ", getTargetRotation=" + this.c + ", hasCameraTransform=" + this.d + ", getSensorToBufferTransform=" + this.e + "}";
    }
}
