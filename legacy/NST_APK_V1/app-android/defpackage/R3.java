package defpackage;

import androidx.camera.core.c;

/* JADX INFO: compiled from: AutoValue_CaptureNode_Out.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class R3 extends C0110b8.c {
    public final Uc<c> a;
    public final Uc<Hp> b;
    public final int c;
    public final int d;

    public R3(Uc<c> uc, Uc<Hp> uc2, int i, int i2) {
        this.a = uc;
        this.b = uc2;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.C0110b8.c
    public final Uc<c> a() {
        return this.a;
    }

    @Override // defpackage.C0110b8.c
    public final int b() {
        return this.c;
    }

    @Override // defpackage.C0110b8.c
    public final int c() {
        return this.d;
    }

    @Override // defpackage.C0110b8.c
    public final Uc<Hp> d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0110b8.c)) {
            return false;
        }
        C0110b8.c cVar = (C0110b8.c) obj;
        return this.a.equals(cVar.a()) && this.b.equals(cVar.d()) && this.c == cVar.b() && this.d == cVar.c();
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Out{imageEdge=");
        sb.append(this.a);
        sb.append(", requestEdge=");
        sb.append(this.b);
        sb.append(", inputFormat=");
        sb.append(this.c);
        sb.append(", outputFormat=");
        return P5.m(sb, this.d, "}");
    }
}
