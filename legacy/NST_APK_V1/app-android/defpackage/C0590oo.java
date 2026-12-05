package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: oo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0590oo<A, B> implements Serializable {
    public final A b;
    public final B c;

    public C0590oo(A a, B b) {
        this.b = a;
        this.c = b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0590oo)) {
            return false;
        }
        C0590oo c0590oo = (C0590oo) obj;
        return Bi.a(this.b, c0590oo.b) && Bi.a(this.c, c0590oo.c);
    }

    public final int hashCode() {
        A a = this.b;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.c;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.b + ", " + this.c + ')';
    }
}
