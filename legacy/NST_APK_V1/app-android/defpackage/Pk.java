package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: Maps.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Pk extends Vi {
    public static final Map A(Map map) {
        Bi.e("<this>", map);
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        Bi.d("with(entries.iterator().…ingletonMap(key, value) }", mapSingletonMap);
        return mapSingletonMap;
    }

    public static <K, V> V w(Map<K, ? extends V> map, K k) {
        Bi.e("<this>", map);
        if (map instanceof Lk) {
            return (V) ((Lk) map).b(k);
        }
        V v = map.get(k);
        if (v != null || map.containsKey(k)) {
            return v;
        }
        throw new NoSuchElementException("Key " + k + " is missing in the map.");
    }

    public static int x(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : ReverbSourceControl.DISCONNECT;
    }

    public static Map y(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return C0866wd.b;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(x(arrayList.size()));
            z(arrayList, linkedHashMap);
            return linkedHashMap;
        }
        C0590oo c0590oo = (C0590oo) arrayList.get(0);
        Bi.e("pair", c0590oo);
        Map mapSingletonMap = Collections.singletonMap(c0590oo.b, c0590oo.c);
        Bi.d("singletonMap(pair.first, pair.second)", mapSingletonMap);
        return mapSingletonMap;
    }

    public static void z(ArrayList arrayList, AbstractMap abstractMap) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0590oo c0590oo = (C0590oo) it.next();
            abstractMap.put(c0590oo.b, c0590oo.c);
        }
    }
}
