package defpackage;

/* JADX INFO: renamed from: c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0141c4 extends Gp.a {
    public final Uc<Gp.b> a;
    public final int b;
    public final int c;

    public C0141c4(Uc<Gp.b> uc, int i, int i2) {
        this.a = uc;
        this.b = i;
        this.c = i2;
    }

    @Override // Gp.a
    public final Uc<Gp.b> a() {
        return this.a;
    }

    @Override // Gp.a
    public final int b() {
        return this.b;
    }

    @Override // Gp.a
    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Gp.a)) {
            return false;
        }
        Gp.a aVar = (Gp.a) obj;
        return this.a.equals(aVar.a()) && this.b == aVar.b() && this.c == aVar.c();
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{edge=");
        sb.append(this.a);
        sb.append(", inputFormat=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return P5.m(sb, this.c, "}");
    }
}
