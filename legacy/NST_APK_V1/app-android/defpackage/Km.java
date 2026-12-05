package defpackage;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: MutableTagBundle.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Km extends C0381iv {
    public Km(Map<String, Object> map) {
        super(map);
    }

    public static Km b() {
        return new Km(new ArrayMap());
    }

    public static Km c(C0381iv c0381iv) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c0381iv.a.keySet()) {
            arrayMap.put(str, c0381iv.a.get(str));
        }
        return new Km(arrayMap);
    }
}
