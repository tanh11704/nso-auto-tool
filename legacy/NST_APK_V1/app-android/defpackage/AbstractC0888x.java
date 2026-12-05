package defpackage;

import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapEntry.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0888x<K, V> implements Map.Entry<K, V> {
    @Override // java.util.Map.Entry
    public final boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Vh vh = (Vh) this;
        Object key = entry.getKey();
        K k = vh.b;
        if (k != key && (k == null || !k.equals(key))) {
            return false;
        }
        Object value = entry.getValue();
        V v = vh.c;
        return v == value || (v != null && v.equals(value));
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Vh vh = (Vh) this;
        Object key = vh.getKey();
        Object value = vh.getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final String toString() {
        Vh vh = (Vh) this;
        String strValueOf = String.valueOf(vh.getKey());
        String strValueOf2 = String.valueOf(vh.getValue());
        StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 1);
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
