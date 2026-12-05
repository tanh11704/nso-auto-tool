package defpackage;

/* JADX INFO: renamed from: cj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonObject.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0156cj extends Zi {
    public final Hj<String, Zi> b = new Hj<>();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof C0156cj) && ((C0156cj) obj).b.equals(this.b));
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
