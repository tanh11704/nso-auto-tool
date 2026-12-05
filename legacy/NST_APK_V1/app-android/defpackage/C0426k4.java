package defpackage;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: renamed from: k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_OutConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0426k4 extends Du.d {
    public final UUID a;
    public final int b;
    public final int c;
    public final Rect d;
    public final Size e;
    public final int f;
    public final boolean g;

    public C0426k4(UUID uuid, int i, int i2, Rect rect, Size size, int i3, boolean z) {
        if (uuid == null) {
            throw new NullPointerException("Null uuid");
        }
        this.a = uuid;
        this.b = i;
        this.c = i2;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.d = rect;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.e = size;
        this.f = i3;
        this.g = z;
    }

    @Override // Du.d
    public final Rect a() {
        return this.d;
    }

    @Override // Du.d
    public final int b() {
        return this.c;
    }

    @Override // Du.d
    public final boolean c() {
        return this.g;
    }

    @Override // Du.d
    public final int d() {
        return this.f;
    }

    @Override // Du.d
    public final Size e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Du.d)) {
            return false;
        }
        Du.d dVar = (Du.d) obj;
        return this.a.equals(dVar.g()) && this.b == dVar.f() && this.c == dVar.b() && this.d.equals(dVar.a()) && this.e.equals(dVar.e()) && this.f == dVar.d() && this.g == dVar.c();
    }

    @Override // Du.d
    public final int f() {
        return this.b;
    }

    @Override // Du.d
    public final UUID g() {
        return this.a;
    }

    public final int hashCode() {
        return ((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ (this.g ? 1231 : 1237);
    }

    public final String toString() {
        return "OutConfig{uuid=" + this.a + ", targets=" + this.b + ", format=" + this.c + ", cropRect=" + this.d + ", size=" + this.e + ", rotationDegrees=" + this.f + ", mirroring=" + this.g + "}";
    }
}
