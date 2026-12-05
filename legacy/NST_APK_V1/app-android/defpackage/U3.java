package defpackage;

/* JADX INFO: compiled from: AutoValue_Identifier.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class U3 extends AbstractC0475lh {
    public final Object a;

    public U3(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.AbstractC0475lh
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0475lh) {
            return this.a.equals(((AbstractC0475lh) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Identifier{value=" + this.a + "}";
    }
}
