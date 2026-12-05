package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: me, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0508me<K, V> extends Er<K, V> {
    public final HashMap<K, Er.c<K, V>> f = new HashMap<>();

    @Override // defpackage.Er
    public final Er.c<K, V> b(K k) {
        return this.f.get(k);
    }

    @Override // defpackage.Er
    public final V c(K k, V v) {
        Er.c<K, V> cVarB = b(k);
        if (cVarB != null) {
            return cVarB.c;
        }
        HashMap<K, Er.c<K, V>> map = this.f;
        Er.c<K, V> cVar = new Er.c<>(k, v);
        this.e++;
        Er.c<K, V> cVar2 = this.c;
        if (cVar2 == null) {
            this.b = cVar;
            this.c = cVar;
        } else {
            cVar2.d = cVar;
            cVar.e = cVar2;
            this.c = cVar;
        }
        map.put(k, cVar);
        return null;
    }

    @Override // defpackage.Er
    public final V d(K k) {
        V v = (V) super.d(k);
        this.f.remove(k);
        return v;
    }
}
