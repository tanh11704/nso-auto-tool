package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: OptionsBundle.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Zn implements W9 {
    public static final C0230em F;
    public static final Zn G;
    public final TreeMap<W9.a<?>, Map<W9.b, Object>> E;

    static {
        C0230em c0230em = new C0230em(1);
        F = c0230em;
        G = new Zn(new TreeMap(c0230em));
    }

    public Zn(TreeMap<W9.a<?>, Map<W9.b, Object>> treeMap) {
        this.E = treeMap;
    }

    public static Zn K(W9 w9) {
        if (Zn.class.equals(w9.getClass())) {
            return (Zn) w9;
        }
        TreeMap treeMap = new TreeMap(F);
        for (W9.a<?> aVar : w9.w()) {
            Set<W9.b> setE = w9.e(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (W9.b bVar : setE) {
                arrayMap.put(bVar, w9.a(aVar, bVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new Zn(treeMap);
    }

    @Override // defpackage.W9
    public final boolean C(W9.a<?> aVar) {
        return this.E.containsKey(aVar);
    }

    @Override // defpackage.W9
    public final void G(J1 j1) {
        for (Map.Entry<W9.a<?>, Map<W9.b, Object>> entry : this.E.tailMap(W9.a.a(Void.class, "camera2.captureRequest.option.")).entrySet()) {
            if (!entry.getKey().b().startsWith("camera2.captureRequest.option.")) {
                return;
            }
            W9.a<?> key = entry.getKey();
            Hm hm = ((C0145c8.a) j1.c).a;
            W9 w9 = (W9) j1.d;
            hm.N(key, w9.I(key), w9.j(key));
        }
    }

    @Override // defpackage.W9
    public final W9.b I(W9.a<?> aVar) {
        Map<W9.b, Object> map = this.E.get(aVar);
        if (map != null) {
            return (W9.b) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // defpackage.W9
    public final <ValueT> ValueT a(W9.a<ValueT> aVar, W9.b bVar) {
        Map<W9.b, Object> map = this.E.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(bVar)) {
            return (ValueT) map.get(bVar);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + bVar);
    }

    @Override // defpackage.W9
    public final Set<W9.b> e(W9.a<?> aVar) {
        Map<W9.b, Object> map = this.E.get(aVar);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.W9
    public final <ValueT> ValueT j(W9.a<ValueT> aVar) {
        Map<W9.b, Object> map = this.E.get(aVar);
        if (map != null) {
            return (ValueT) map.get((W9.b) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // defpackage.W9
    public final <ValueT> ValueT q(W9.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) j(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // defpackage.W9
    public final Set<W9.a<?>> w() {
        return Collections.unmodifiableSet(this.E.keySet());
    }
}
