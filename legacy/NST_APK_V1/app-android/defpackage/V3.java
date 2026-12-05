package defpackage;

import androidx.camera.core.c;

/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class V3 extends C0511mh.a {
    public final AbstractC0518mo<c> a;
    public final int b;

    public V3(AbstractC0518mo<c> abstractC0518mo, int i) {
        if (abstractC0518mo == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = abstractC0518mo;
        this.b = i;
    }

    @Override // defpackage.C0511mh.a
    public final int a() {
        return this.b;
    }

    @Override // defpackage.C0511mh.a
    public final AbstractC0518mo<c> b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0511mh.a)) {
            return false;
        }
        C0511mh.a aVar = (C0511mh.a) obj;
        return this.a.equals(aVar.b()) && this.b == aVar.a();
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{packet=");
        sb.append(this.a);
        sb.append(", jpegQuality=");
        return P5.m(sb, this.b, "}");
    }
}
