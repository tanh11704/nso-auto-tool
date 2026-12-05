package defpackage;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0534n4 extends Ku {
    public final Size a;
    public final Map<Integer, Size> b;
    public final Size c;
    public final Map<Integer, Size> d;
    public final Size e;
    public final Map<Integer, Size> f;
    public final Map<Integer, Size> g;

    public C0534n4(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.g = map4;
    }

    @Override // defpackage.Ku
    public final Size a() {
        return this.a;
    }

    @Override // defpackage.Ku
    public final Map<Integer, Size> b() {
        return this.f;
    }

    @Override // defpackage.Ku
    public final Size c() {
        return this.c;
    }

    @Override // defpackage.Ku
    public final Size d() {
        return this.e;
    }

    @Override // defpackage.Ku
    public final Map<Integer, Size> e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Ku)) {
            return false;
        }
        Ku ku = (Ku) obj;
        return this.a.equals(ku.a()) && this.b.equals(ku.f()) && this.c.equals(ku.c()) && this.d.equals(ku.e()) && this.e.equals(ku.d()) && this.f.equals(ku.b()) && this.g.equals(ku.g());
    }

    @Override // defpackage.Ku
    public final Map<Integer, Size> f() {
        return this.b;
    }

    @Override // defpackage.Ku
    public final Map<Integer, Size> g() {
        return this.g;
    }

    public final int hashCode() {
        return ((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode();
    }

    public final String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.a + ", s720pSizeMap=" + this.b + ", previewSize=" + this.c + ", s1440pSizeMap=" + this.d + ", recordSize=" + this.e + ", maximumSizeMap=" + this.f + ", ultraMaximumSizeMap=" + this.g + "}";
    }
}
