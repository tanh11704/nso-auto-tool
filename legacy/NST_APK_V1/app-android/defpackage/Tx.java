package defpackage;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: ViewModelStore.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Tx {
    public final HashMap<String, Ox> a = new HashMap<>();

    public final void a() {
        for (Ox ox : this.a.values()) {
            ox.c = true;
            HashMap map = ox.a;
            if (map != null) {
                synchronized (map) {
                    try {
                        Iterator it = ox.a.values().iterator();
                        while (it.hasNext()) {
                            Ox.a(it.next());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            LinkedHashSet linkedHashSet = ox.b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = ox.b.iterator();
                        while (it2.hasNext()) {
                            Ox.a((Closeable) it2.next());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            ox.b();
        }
        this.a.clear();
    }
}
