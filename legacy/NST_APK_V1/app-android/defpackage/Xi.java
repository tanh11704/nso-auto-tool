package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: JsonArray.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Xi extends Zi implements Iterable<Zi> {
    public final ArrayList b = new ArrayList();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof Xi) && ((Xi) obj).b.equals(this.b));
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<Zi> iterator() {
        return this.b.iterator();
    }
}
