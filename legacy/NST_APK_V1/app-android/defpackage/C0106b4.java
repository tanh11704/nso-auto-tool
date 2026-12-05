package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: renamed from: b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0106b4<T> extends AbstractC0518mo<T> {
    public final T a;
    public final Nd b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final InterfaceC0751t6 h;

    public C0106b4(T t, Nd nd, int i, Size size, Rect rect, int i2, Matrix matrix, InterfaceC0751t6 interfaceC0751t6) {
        if (t == null) {
            throw new NullPointerException("Null data");
        }
        this.a = t;
        this.b = nd;
        this.c = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.e = rect;
        this.f = i2;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        if (interfaceC0751t6 == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.h = interfaceC0751t6;
    }

    @Override // defpackage.AbstractC0518mo
    public final InterfaceC0751t6 a() {
        return this.h;
    }

    @Override // defpackage.AbstractC0518mo
    public final Rect b() {
        return this.e;
    }

    @Override // defpackage.AbstractC0518mo
    public final T c() {
        return this.a;
    }

    @Override // defpackage.AbstractC0518mo
    public final Nd d() {
        return this.b;
    }

    @Override // defpackage.AbstractC0518mo
    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        Nd nd;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0518mo)) {
            return false;
        }
        AbstractC0518mo abstractC0518mo = (AbstractC0518mo) obj;
        return this.a.equals(abstractC0518mo.c()) && ((nd = this.b) != null ? nd.equals(abstractC0518mo.d()) : abstractC0518mo.d() == null) && this.c == abstractC0518mo.e() && this.d.equals(abstractC0518mo.h()) && this.e.equals(abstractC0518mo.b()) && this.f == abstractC0518mo.f() && this.g.equals(abstractC0518mo.g()) && this.h.equals(abstractC0518mo.a());
    }

    @Override // defpackage.AbstractC0518mo
    public final int f() {
        return this.f;
    }

    @Override // defpackage.AbstractC0518mo
    public final Matrix g() {
        return this.g;
    }

    @Override // defpackage.AbstractC0518mo
    public final Size h() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Nd nd = this.b;
        return ((((((((((((iHashCode ^ (nd == null ? 0 : nd.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    public final String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
