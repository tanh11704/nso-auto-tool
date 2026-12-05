package defpackage;

/* JADX INFO: renamed from: po, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0626po<F, S> {
    public final F a;
    public final S b;

    public C0626po(F f, S s) {
        this.a = f;
        this.b = s;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0626po)) {
            return false;
        }
        C0626po c0626po = (C0626po) obj;
        return C0876wn.a(c0626po.a, this.a) && C0876wn.a(c0626po.b, this.b);
    }

    public final int hashCode() {
        F f = this.a;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.b;
        return (s != null ? s.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.a + " " + this.b + "}";
    }
}
