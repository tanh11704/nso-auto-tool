package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: MutableOptionsBundle.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hm extends Zn implements Cm {
    public Hm(TreeMap<W9.a<?>, Map<W9.b, Object>> treeMap) {
        super(treeMap);
    }

    public static Hm L() {
        return new Hm(new TreeMap(Zn.F));
    }

    public static Hm M(W9 w9) {
        TreeMap treeMap = new TreeMap(Zn.F);
        for (W9.a<?> aVar : w9.w()) {
            Set<W9.b> setE = w9.e(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (W9.b bVar : setE) {
                arrayMap.put(bVar, w9.a(aVar, bVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new Hm(treeMap);
    }

    public final <ValueT> void N(W9.a<ValueT> aVar, W9.b bVar, ValueT valuet) {
        W9.b bVar2;
        W9.b bVar3;
        TreeMap<W9.a<?>, Map<W9.b, Object>> treeMap = this.E;
        Map<W9.b, Object> map = treeMap.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put((W9.a<?>) aVar, arrayMap);
            arrayMap.put(bVar, valuet);
            return;
        }
        W9.b bVar4 = (W9.b) Collections.min(map.keySet());
        Object obj = map.get(bVar4);
        if (obj == valuet || ((obj != null && obj.equals(valuet)) || !((bVar4 == (bVar2 = W9.b.ALWAYS_OVERRIDE) && bVar == bVar2) || (bVar4 == (bVar3 = W9.b.REQUIRED) && bVar == bVar3)))) {
            map.put(bVar, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.b() + ", existing value (" + bVar4 + ")=" + map.get(bVar4) + ", conflicting (" + bVar + ")=" + valuet);
    }

    public final <ValueT> void O(W9.a<ValueT> aVar, ValueT valuet) {
        N(aVar, W9.b.OPTIONAL, valuet);
    }
}
