package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class K3 extends AbstractC0928y3 {
    public final AbstractC0811uu a;
    public final int b;
    public final Size c;
    public final Nc d;
    public final List<InterfaceC0563nx.b> e;
    public final W9 f;
    public final Range<Integer> g;

    public K3(C0320h4 c0320h4, int i, Size size, Nc nc, ArrayList arrayList, W9 w9, Range range) {
        if (c0320h4 == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.a = c0320h4;
        this.b = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        if (nc == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.d = nc;
        this.e = arrayList;
        this.f = w9;
        this.g = range;
    }

    @Override // defpackage.AbstractC0928y3
    public final List<InterfaceC0563nx.b> a() {
        return this.e;
    }

    @Override // defpackage.AbstractC0928y3
    public final Nc b() {
        return this.d;
    }

    @Override // defpackage.AbstractC0928y3
    public final int c() {
        return this.b;
    }

    @Override // defpackage.AbstractC0928y3
    public final W9 d() {
        return this.f;
    }

    @Override // defpackage.AbstractC0928y3
    public final Size e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        W9 w9;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0928y3)) {
            return false;
        }
        AbstractC0928y3 abstractC0928y3 = (AbstractC0928y3) obj;
        if (this.a.equals(abstractC0928y3.f()) && this.b == abstractC0928y3.c() && this.c.equals(abstractC0928y3.e()) && this.d.equals(abstractC0928y3.b()) && this.e.equals(abstractC0928y3.a()) && ((w9 = this.f) != null ? w9.equals(abstractC0928y3.d()) : abstractC0928y3.d() == null)) {
            Range<Integer> range = this.g;
            if (range == null) {
                if (abstractC0928y3.g() == null) {
                    return true;
                }
            } else if (range.equals(abstractC0928y3.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC0928y3
    public final AbstractC0811uu f() {
        return this.a;
    }

    @Override // defpackage.AbstractC0928y3
    public final Range<Integer> g() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        W9 w9 = this.f;
        int iHashCode2 = (iHashCode ^ (w9 == null ? 0 : w9.hashCode())) * 1000003;
        Range<Integer> range = this.g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", dynamicRange=" + this.d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f + ", targetFrameRate=" + this.g + "}";
    }
}
