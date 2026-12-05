package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: MapBuilder.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Gk<K, V> implements Map<K, V>, Serializable {
    public K[] b;
    public V[] c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public Ik<K> j;
    public Jk<V> k;
    public Hk<K, V> l;
    public boolean m;

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class a {
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Gk<K, V> gk) {
            super(gk);
            Bi.e("map", gk);
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.c;
            Gk<K, V> gk = this.b;
            if (i >= gk.g) {
                throw new NoSuchElementException();
            }
            this.c = i + 1;
            this.d = i;
            c cVar = new c(gk, i);
            a();
            return cVar;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class c<K, V> implements Map.Entry<K, V> {
        public final Gk<K, V> b;
        public final int c;

        public c(Gk<K, V> gk, int i) {
            Bi.e("map", gk);
            this.b = gk;
            this.c = i;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (Bi.a(entry.getKey(), getKey()) && Bi.a(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.b.b[this.c];
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            V[] vArr = this.b.c;
            Bi.b(vArr);
            return vArr[this.c];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            Gk<K, V> gk = this.b;
            gk.d();
            V[] vArr = gk.c;
            if (vArr == null) {
                int length = gk.b.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                vArr = (V[]) new Object[length];
                gk.c = vArr;
            }
            int i = this.c;
            V v2 = vArr[i];
            vArr[i] = v;
            return v2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static class d<K, V> {
        public final Gk<K, V> b;
        public int c;
        public int d;

        public d(Gk<K, V> gk) {
            Bi.e("map", gk);
            this.b = gk;
            this.d = -1;
            a();
        }

        public final void a() {
            while (true) {
                int i = this.c;
                Gk<K, V> gk = this.b;
                if (i >= gk.g || gk.d[i] >= 0) {
                    return;
                } else {
                    this.c = i + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.c < this.b.g;
        }

        public final void remove() {
            if (this.d == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
            }
            Gk<K, V> gk = this.b;
            gk.d();
            gk.n(this.d);
            this.d = -1;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class e<K, V> extends d<K, V> implements Iterator<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Gk<K, V> gk) {
            super(gk);
            Bi.e("map", gk);
        }

        @Override // java.util.Iterator
        public final K next() {
            int i = this.c;
            Gk<K, V> gk = this.b;
            if (i >= gk.g) {
                throw new NoSuchElementException();
            }
            this.c = i + 1;
            this.d = i;
            K k = gk.b[i];
            a();
            return k;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    public static final class f<K, V> extends d<K, V> implements Iterator<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Gk<K, V> gk) {
            super(gk);
            Bi.e("map", gk);
        }

        @Override // java.util.Iterator
        public final V next() {
            int i = this.c;
            Gk<K, V> gk = this.b;
            if (i >= gk.g) {
                throw new NoSuchElementException();
            }
            this.c = i + 1;
            this.d = i;
            V[] vArr = gk.c;
            Bi.b(vArr);
            V v = vArr[this.d];
            a();
            return v;
        }
    }

    public Gk() {
        int iHighestOneBit = Integer.highestOneBit(24);
        this.b = (K[]) new Object[8];
        this.c = null;
        this.d = new int[8];
        this.e = new int[iHighestOneBit];
        this.f = 2;
        this.g = 0;
        this.h = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int c(K k) {
        d();
        while (true) {
            int iL = l(k);
            int i = this.f * 2;
            int length = this.e.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.e;
                int i3 = iArr[iL];
                if (i3 <= 0) {
                    int i4 = this.g;
                    K[] kArr = this.b;
                    if (i4 >= kArr.length) {
                        h(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.g = i5;
                    kArr[i4] = k;
                    this.d[i4] = iL;
                    iArr[iL] = i5;
                    this.i++;
                    if (i2 > this.f) {
                        this.f = i2;
                    }
                    return i4;
                }
                if (Bi.a(this.b[i3 - 1], k)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    m(this.e.length * 2);
                    break;
                }
                iL = iL == 0 ? this.e.length - 1 : iL - 1;
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        d();
        C0943yi c0943yi = new C0943yi(0, this.g - 1);
        C0907xi c0907xi = new C0907xi(0, c0943yi.c, c0943yi.d);
        while (c0907xi.d) {
            int iA = c0907xi.a();
            int[] iArr = this.d;
            int i = iArr[iA];
            if (i >= 0) {
                this.e[i] = 0;
                iArr[iA] = -1;
            }
        }
        Vi.r(0, this.g, this.b);
        V[] vArr = this.c;
        if (vArr != null) {
            Vi.r(0, this.g, vArr);
        }
        this.i = 0;
        this.g = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return i(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return k(obj) >= 0;
    }

    public final void d() {
        if (this.m) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean e(Collection<?> collection) {
        Bi.e("m", collection);
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Hk<K, V> hk = this.l;
        if (hk != null) {
            return hk;
        }
        Hk<K, V> hk2 = new Hk<>(this);
        this.l = hk2;
        return hk2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.i != map.size() || !e(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f(Map.Entry<? extends K, ? extends V> entry) {
        Bi.e("entry", entry);
        int i = i(entry.getKey());
        if (i < 0) {
            return false;
        }
        V[] vArr = this.c;
        Bi.b(vArr);
        return Bi.a(vArr[i], entry.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V get(Object obj) {
        int i = i(obj);
        if (i < 0) {
            return null;
        }
        V[] vArr = this.c;
        Bi.b(vArr);
        return vArr[i];
    }

    public final void h(int i) {
        V[] vArr;
        K[] kArr = this.b;
        int length = kArr.length;
        int i2 = this.g;
        int i3 = length - i2;
        int i4 = i2 - this.i;
        if (i3 < i && i3 + i4 >= i && i4 >= kArr.length / 4) {
            m(this.e.length);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > kArr.length) {
            int length2 = (kArr.length * 3) / 2;
            if (i5 <= length2) {
                i5 = length2;
            }
            K[] kArr2 = (K[]) Arrays.copyOf(kArr, i5);
            Bi.d("copyOf(this, newSize)", kArr2);
            this.b = kArr2;
            V[] vArr2 = this.c;
            if (vArr2 != null) {
                vArr = (V[]) Arrays.copyOf(vArr2, i5);
                Bi.d("copyOf(this, newSize)", vArr);
            } else {
                vArr = null;
            }
            this.c = vArr;
            int[] iArrCopyOf = Arrays.copyOf(this.d, i5);
            Bi.d("copyOf(this, newSize)", iArrCopyOf);
            this.d = iArrCopyOf;
            if (i5 < 1) {
                i5 = 1;
            }
            int iHighestOneBit = Integer.highestOneBit(i5 * 3);
            if (iHighestOneBit > this.e.length) {
                m(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this);
        int i = 0;
        while (bVar.hasNext()) {
            int i2 = bVar.c;
            Gk<K, V> gk = bVar.b;
            if (i2 >= gk.g) {
                throw new NoSuchElementException();
            }
            bVar.c = i2 + 1;
            bVar.d = i2;
            K k = gk.b[i2];
            int iHashCode = k != null ? k.hashCode() : 0;
            V[] vArr = gk.c;
            Bi.b(vArr);
            V v = vArr[bVar.d];
            int iHashCode2 = v != null ? v.hashCode() : 0;
            bVar.a();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(K k) {
        int iL = l(k);
        int i = this.f;
        while (true) {
            int i2 = this.e[iL];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (Bi.a(this.b[i3], k)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iL = iL == 0 ? this.e.length - 1 : iL - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.i == 0;
    }

    public final int k(V v) {
        int i = this.g;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.d[i] >= 0) {
                V[] vArr = this.c;
                Bi.b(vArr);
                if (Bi.a(vArr[i], v)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        Ik<K> ik = this.j;
        if (ik != null) {
            return ik;
        }
        Ik<K> ik2 = new Ik<>(this);
        this.j = ik2;
        return ik2;
    }

    public final int l(K k) {
        return ((k != null ? k.hashCode() : 0) * (-1640531527)) >>> this.h;
    }

    public final void m(int i) {
        int[] iArr;
        int i2;
        int i3 = 0;
        if (this.g > this.i) {
            V[] vArr = this.c;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i2 = this.g;
                if (i4 >= i2) {
                    break;
                }
                if (this.d[i4] >= 0) {
                    K[] kArr = this.b;
                    kArr[i5] = kArr[i4];
                    if (vArr != null) {
                        vArr[i5] = vArr[i4];
                    }
                    i5++;
                }
                i4++;
            }
            Vi.r(i5, i2, this.b);
            if (vArr != null) {
                Vi.r(i5, this.g, vArr);
            }
            this.g = i5;
        }
        int[] iArr2 = this.e;
        if (i != iArr2.length) {
            this.e = new int[i];
            this.h = Integer.numberOfLeadingZeros(i) + 1;
        } else {
            int length = iArr2.length;
            Bi.e("<this>", iArr2);
            Arrays.fill(iArr2, 0, length, 0);
        }
        while (i3 < this.g) {
            int i6 = i3 + 1;
            int iL = l(this.b[i3]);
            int i7 = this.f;
            while (true) {
                iArr = this.e;
                if (iArr[iL] == 0) {
                    break;
                }
                i7--;
                if (i7 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                iL = iL == 0 ? iArr.length - 1 : iL - 1;
            }
            iArr[iL] = i6;
            this.d[i3] = iL;
            i3 = i6;
        }
    }

    public final void n(int i) {
        K[] kArr = this.b;
        Bi.e("<this>", kArr);
        kArr[i] = null;
        int length = this.d[i];
        int i2 = this.f * 2;
        int length2 = this.e.length / 2;
        if (i2 > length2) {
            i2 = length2;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = length;
        do {
            length = length == 0 ? this.e.length - 1 : length - 1;
            i4++;
            if (i4 > this.f) {
                this.e[i5] = 0;
            } else {
                int[] iArr = this.e;
                int i6 = iArr[length];
                if (i6 == 0) {
                    iArr[i5] = 0;
                } else {
                    if (i6 < 0) {
                        iArr[i5] = -1;
                    } else {
                        int i7 = i6 - 1;
                        int iL = l(this.b[i7]) - length;
                        int[] iArr2 = this.e;
                        if ((iL & (iArr2.length - 1)) >= i4) {
                            iArr2[i5] = i6;
                            this.d[i7] = i5;
                        }
                        i3--;
                    }
                    i5 = length;
                    i4 = 0;
                    i3--;
                }
            }
            this.d[i] = -1;
            this.i--;
        } while (i3 >= 0);
        this.e[i5] = -1;
        this.d[i] = -1;
        this.i--;
    }

    @Override // java.util.Map
    public final V put(K k, V v) {
        d();
        int iC = c(k);
        V[] vArr = this.c;
        if (vArr == null) {
            int length = this.b.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            vArr = (V[]) new Object[length];
            this.c = vArr;
        }
        if (iC >= 0) {
            vArr[iC] = v;
            return null;
        }
        int i = (-iC) - 1;
        V v2 = vArr[i];
        vArr[i] = v;
        return v2;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        Bi.e("from", map);
        d();
        Set<Map.Entry<? extends K, ? extends V>> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        h(setEntrySet.size());
        for (Map.Entry<? extends K, ? extends V> entry : setEntrySet) {
            int iC = c(entry.getKey());
            V[] vArr = this.c;
            if (vArr == null) {
                int length = this.b.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                vArr = (V[]) new Object[length];
                this.c = vArr;
            }
            if (iC >= 0) {
                vArr[iC] = entry.getValue();
            } else {
                int i = (-iC) - 1;
                if (!Bi.a(entry.getValue(), vArr[i])) {
                    vArr[i] = entry.getValue();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public final V remove(Object obj) {
        d();
        int i = i(obj);
        if (i < 0) {
            i = -1;
        } else {
            n(i);
        }
        if (i < 0) {
            return null;
        }
        V[] vArr = this.c;
        Bi.b(vArr);
        V v = vArr[i];
        vArr[i] = null;
        return v;
    }

    @Override // java.util.Map
    public final int size() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.i * 3) + 2);
        sb.append("{");
        b bVar = new b(this);
        int i = 0;
        while (bVar.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = bVar.c;
            Gk<K, V> gk = bVar.b;
            if (i2 >= gk.g) {
                throw new NoSuchElementException();
            }
            bVar.c = i2 + 1;
            bVar.d = i2;
            K k = gk.b[i2];
            if (Bi.a(k, gk)) {
                sb.append("(this Map)");
            } else {
                sb.append(k);
            }
            sb.append('=');
            V[] vArr = gk.c;
            Bi.b(vArr);
            V v = vArr[bVar.d];
            if (Bi.a(v, gk)) {
                sb.append("(this Map)");
            } else {
                sb.append(v);
            }
            bVar.a();
            i++;
        }
        sb.append("}");
        String string = sb.toString();
        Bi.d("sb.toString()", string);
        return string;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        Jk<V> jk = this.k;
        if (jk != null) {
            return jk;
        }
        Jk<V> jk2 = new Jk<>(this);
        this.k = jk2;
        return jk2;
    }
}
