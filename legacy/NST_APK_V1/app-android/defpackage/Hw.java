package defpackage;

import android.view.Surface;
import java.io.Serializable;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hw<A, B, C> implements Serializable {
    public final A b;
    public final B c;
    public final C d;

    /* JADX WARN: Multi-variable type inference failed */
    public Hw(Surface surface, Object obj, Object obj2) {
        this.b = surface;
        this.c = obj;
        this.d = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Hw)) {
            return false;
        }
        Hw hw = (Hw) obj;
        return Bi.a(this.b, hw.b) && Bi.a(this.c, hw.c) && Bi.a(this.d, hw.d);
    }

    public final int hashCode() {
        A a = this.b;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.c;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.d;
        return iHashCode2 + (c != null ? c.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.b + ", " + this.c + ", " + this.d + ')';
    }
}
