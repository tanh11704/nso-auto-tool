package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: SimpleArrayMap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Ms<K, V> {
    public static Object[] e;
    public static int f;
    public static Object[] g;
    public static int h;
    public int[] b;
    public Object[] c;
    public int d;

    public Ms() {
        this.b = C0548ni.f;
        this.c = C0548ni.g;
        this.d = 0;
    }

    public static void e(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (Ms.class) {
                try {
                    if (h < 10) {
                        objArr[0] = g;
                        objArr[1] = iArr;
                        for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        g = objArr;
                        h++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (Ms.class) {
                try {
                    if (f < 10) {
                        objArr[0] = e;
                        objArr[1] = iArr;
                        for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        e = objArr;
                        f++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void c(int i) {
        if (i == 8) {
            synchronized (Ms.class) {
                try {
                    Object[] objArr = g;
                    if (objArr != null) {
                        this.c = objArr;
                        g = (Object[]) objArr[0];
                        this.b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        h--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i == 4) {
            synchronized (Ms.class) {
                try {
                    Object[] objArr2 = e;
                    if (objArr2 != null) {
                        this.c = objArr2;
                        e = (Object[]) objArr2[0];
                        this.b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.b = new int[i];
        this.c = new Object[i << 1];
    }

    public final void clear() {
        int i = this.d;
        if (i > 0) {
            int[] iArr = this.b;
            Object[] objArr = this.c;
            this.b = C0548ni.f;
            this.c = C0548ni.g;
            this.d = 0;
            e(iArr, objArr, i);
        }
        if (this.d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(int i) {
        int i2 = this.d;
        int[] iArr = this.b;
        if (iArr.length < i) {
            Object[] objArr = this.c;
            c(i);
            if (this.d > 0) {
                System.arraycopy(iArr, 0, this.b, 0, i2);
                System.arraycopy(objArr, 0, this.c, 0, i2 << 1);
            }
            e(iArr, objArr, i2);
        }
        if (this.d != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Ms) {
            Ms ms = (Ms) obj;
            if (this.d != ms.d) {
                return false;
            }
            for (int i = 0; i < this.d; i++) {
                try {
                    K kJ = j(i);
                    V vL = l(i);
                    Object orDefault = ms.getOrDefault(kJ, null);
                    if (vL == null) {
                        if (orDefault != null || !ms.containsKey(kJ)) {
                            return false;
                        }
                    } else if (!vL.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.d != map.size()) {
                return false;
            }
            for (int i2 = 0; i2 < this.d; i2++) {
                try {
                    K kJ2 = j(i2);
                    V vL2 = l(i2);
                    Object obj2 = map.get(kJ2);
                    if (vL2 == null) {
                        if (obj2 != null || !map.containsKey(kJ2)) {
                            return false;
                        }
                    } else if (!vL2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i, Object obj) {
        int i2 = this.d;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iF = C0548ni.f(this.b, i2, i);
            if (iF < 0 || obj.equals(this.c[iF << 1])) {
                return iF;
            }
            int i3 = iF + 1;
            while (i3 < i2 && this.b[i3] == i) {
                if (obj.equals(this.c[i3 << 1])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iF - 1; i4 >= 0 && this.b[i4] == i; i4--) {
                if (obj.equals(this.c[i4 << 1])) {
                    return i4;
                }
            }
            return i3 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int g(Object obj) {
        return obj == null ? h() : f(obj.hashCode(), obj);
    }

    public final V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final V getOrDefault(Object obj, V v) {
        int iG = g(obj);
        return iG >= 0 ? (V) this.c[(iG << 1) + 1] : v;
    }

    public final int h() {
        int i = this.d;
        if (i == 0) {
            return -1;
        }
        try {
            int iF = C0548ni.f(this.b, i, 0);
            if (iF < 0 || this.c[iF << 1] == null) {
                return iF;
            }
            int i2 = iF + 1;
            while (i2 < i && this.b[i2] == 0) {
                if (this.c[i2 << 1] == null) {
                    return i2;
                }
                i2++;
            }
            for (int i3 = iF - 1; i3 >= 0 && this.b[i3] == 0; i3--) {
                if (this.c[i3 << 1] == null) {
                    return i3;
                }
            }
            return i2 ^ (-1);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        int i = this.d;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final int i(Object obj) {
        int i = this.d * 2;
        Object[] objArr = this.c;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.d <= 0;
    }

    public final K j(int i) {
        return (K) this.c[i << 1];
    }

    public final V k(int i) {
        Object[] objArr = this.c;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.d;
        int i4 = 0;
        if (i3 <= 1) {
            e(this.b, objArr, i3);
            this.b = C0548ni.f;
            this.c = C0548ni.g;
        } else {
            int i5 = i3 - 1;
            int[] iArr = this.b;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i5) {
                    int i6 = i + 1;
                    int i7 = i5 - i;
                    System.arraycopy(iArr, i6, iArr, i, i7);
                    Object[] objArr2 = this.c;
                    System.arraycopy(objArr2, i6 << 1, objArr2, i2, i7 << 1);
                }
                Object[] objArr3 = this.c;
                int i8 = i5 << 1;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            } else {
                c(i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i3 != this.d) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.b, 0, i);
                    System.arraycopy(objArr, 0, this.c, 0, i2);
                }
                if (i < i5) {
                    int i9 = i + 1;
                    int i10 = i5 - i;
                    System.arraycopy(iArr, i9, this.b, i, i10);
                    System.arraycopy(objArr, i9 << 1, this.c, i2, i10 << 1);
                }
            }
            i4 = i5;
        }
        if (i3 != this.d) {
            throw new ConcurrentModificationException();
        }
        this.d = i4;
        return v;
    }

    public final V l(int i) {
        return (V) this.c[(i << 1) + 1];
    }

    public final V put(K k, V v) {
        int i;
        int iF;
        int i2 = this.d;
        if (k == null) {
            iF = h();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iF = f(iHashCode, k);
        }
        if (iF >= 0) {
            int i3 = (iF << 1) + 1;
            Object[] objArr = this.c;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = iF ^ (-1);
        int[] iArr = this.b;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            Object[] objArr2 = this.c;
            c(i5);
            if (i2 != this.d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.c, 0, objArr2.length);
            }
            e(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.b;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.d - i4) << 1);
        }
        int i7 = this.d;
        if (i2 == i7) {
            int[] iArr4 = this.b;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.c;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.d = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final V putIfAbsent(K k, V v) {
        V orDefault = getOrDefault(k, null);
        return orDefault == null ? put(k, v) : orDefault;
    }

    public final V remove(Object obj) {
        int iG = g(obj);
        if (iG >= 0) {
            return k(iG);
        }
        return null;
    }

    public final V replace(K k, V v) {
        int iG = g(k);
        if (iG < 0) {
            return null;
        }
        int i = (iG << 1) + 1;
        Object[] objArr = this.c;
        V v2 = (V) objArr[i];
        objArr[i] = v;
        return v2;
    }

    public final int size() {
        return this.d;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i = 0; i < this.d; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kJ = j(i);
            if (kJ != this) {
                sb.append(kJ);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vL = l(i);
            if (vL != this) {
                sb.append(vL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int iG = g(obj);
        if (iG < 0) {
            return false;
        }
        V vL = l(iG);
        if (obj2 != vL && (obj2 == null || !obj2.equals(vL))) {
            return false;
        }
        k(iG);
        return true;
    }

    public final boolean replace(K k, V v, V v2) {
        int iG = g(k);
        if (iG < 0) {
            return false;
        }
        V vL = l(iG);
        if (vL != v && (v == null || !v.equals(vL))) {
            return false;
        }
        int i = (iG << 1) + 1;
        Object[] objArr = this.c;
        Object obj = objArr[i];
        objArr[i] = v2;
        return true;
    }

    public Ms(int i) {
        if (i == 0) {
            this.b = C0548ni.f;
            this.c = C0548ni.g;
        } else {
            c(i);
        }
        this.d = 0;
    }
}
