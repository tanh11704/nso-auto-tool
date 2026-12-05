package defpackage;

import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMultimap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0924y<K, V> implements Am<K, V> {

    @CheckForNull
    public transient AbstractC0852w.b b;

    @CheckForNull
    public transient AbstractC0852w.a c;

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Am) {
            return ((E) this).a().equals(((Am) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().d.hashCode();
    }

    public final String toString() {
        return a().d.toString();
    }
}
