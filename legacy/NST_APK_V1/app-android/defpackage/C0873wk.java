package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: wk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0873wk<K, V> {
    public final LinkedHashMap<K, V> a;
    public int b;
    public final int c;
    public int d;
    public int e;

    public C0873wk(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i;
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V a(K k) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v = this.a.get(k);
                if (v != null) {
                    this.d++;
                    return v;
                }
                this.e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final V b(K k, V v) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.b++;
                vPut = this.a.put(k, v);
                if (vPut != null) {
                    this.b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c(this.c);
        return vPut;
    }

    public final void c(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.b < 0 || (this.a.isEmpty() && this.b != 0)) {
                        break;
                    }
                    if (this.b > i && !this.a.isEmpty()) {
                        Map.Entry<K, V> next = this.a.entrySet().iterator().next();
                        K key = next.getKey();
                        next.getValue();
                        this.a.remove(key);
                        this.b--;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i;
        try {
            int i2 = this.d;
            int i3 = this.e + i2;
            i = i3 != 0 ? (i2 * 100) / i3 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.c + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + i + "%]";
    }
}
