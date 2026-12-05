package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Q3 extends C0110b8.b {
    public final Size c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Oh g;
    public final Uc<Hp> h;
    public final Uc<C0798uh> i;

    public Q3(Size size, int i, int i2, boolean z, Oh oh, Uc<Hp> uc, Uc<C0798uh> uc2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = oh;
        this.h = uc;
        this.i = uc2;
    }

    @Override // defpackage.C0110b8.b
    public final Uc<C0798uh> a() {
        return this.i;
    }

    @Override // defpackage.C0110b8.b
    public final Oh b() {
        return this.g;
    }

    @Override // defpackage.C0110b8.b
    public final int c() {
        return this.d;
    }

    @Override // defpackage.C0110b8.b
    public final int d() {
        return this.e;
    }

    @Override // defpackage.C0110b8.b
    public final Uc<Hp> e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        Oh oh;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0110b8.b)) {
            return false;
        }
        C0110b8.b bVar = (C0110b8.b) obj;
        return this.c.equals(bVar.f()) && this.d == bVar.c() && this.e == bVar.d() && this.f == bVar.g() && ((oh = this.g) != null ? oh.equals(bVar.b()) : bVar.b() == null) && this.h.equals(bVar.e()) && this.i.equals(bVar.a());
    }

    @Override // defpackage.C0110b8.b
    public final Size f() {
        return this.c;
    }

    @Override // defpackage.C0110b8.b
    public final boolean g() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.c.hashCode() ^ 1000003) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003;
        Oh oh = this.g;
        return ((((iHashCode ^ (oh == null ? 0 : oh.hashCode())) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }

    public final String toString() {
        return "In{size=" + this.c + ", inputFormat=" + this.d + ", outputFormat=" + this.e + ", virtualCamera=" + this.f + ", imageReaderProxyProvider=" + this.g + ", requestEdge=" + this.h + ", errorEdge=" + this.i + "}";
    }
}
