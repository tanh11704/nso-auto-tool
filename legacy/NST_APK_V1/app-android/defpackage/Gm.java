package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.acra.collector.ConfigurationCollector;

/* JADX INFO: compiled from: MapWithDefault.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gm<K, V> implements Fm<K, V> {
    public final Map<K, V> b;
    public final Uf<K, V> c;

    public Gm(Map map) {
        ConfigurationCollector.c cVar = ConfigurationCollector.c.b;
        Bi.e("map", map);
        this.b = map;
        this.c = cVar;
    }

    @Override // defpackage.Fm
    public final Map<K, V> a() {
        return this.b;
    }

    @Override // defpackage.Lk
    public final V b(K k) {
        Map<K, V> map = this.b;
        V v = map.get(k);
        return (v != null || map.containsKey(k)) ? v : this.c.d(k);
    }

    @Override // java.util.Map
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.b.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return this.b.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return this.b.equals(obj);
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        return this.b.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return this.b.keySet();
    }

    @Override // java.util.Map
    public final V put(K k, V v) {
        return this.b.put(k, v);
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        Bi.e("from", map);
        this.b.putAll(map);
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        return this.b.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.b.size();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return this.b.values();
    }
}
