package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayMap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0497m3<K, V> extends Ms<K, V> implements Map<K, V> {
    public C0461l3 i;

    public C0497m3() {
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.i == null) {
            this.i = new C0461l3(0, this);
        }
        C0461l3 c0461l3 = this.i;
        if (c0461l3.a == null) {
            c0461l3.a = new Kk.b();
        }
        return c0461l3.a;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this.i == null) {
            this.i = new C0461l3(0, this);
        }
        C0461l3 c0461l3 = this.i;
        if (c0461l3.b == null) {
            c0461l3.b = new Kk.c();
        }
        return c0461l3.b;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        d(map.size() + this.d);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this.i == null) {
            this.i = new C0461l3(0, this);
        }
        C0461l3 c0461l3 = this.i;
        if (c0461l3.c == null) {
            c0461l3.c = new Kk.e();
        }
        return c0461l3.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0497m3(Ms ms) {
        if (ms != null) {
            int i = ms.d;
            d(this.d + i);
            if (this.d != 0) {
                for (int i2 = 0; i2 < i; i2++) {
                    put(ms.j(i2), ms.l(i2));
                }
            } else if (i > 0) {
                System.arraycopy(ms.b, 0, this.b, 0, i);
                System.arraycopy(ms.c, 0, this.c, 0, i << 1);
                this.d = i;
            }
        }
    }
}
