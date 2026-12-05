package defpackage;

/* JADX INFO: renamed from: tk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LongSparseArray.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0765tk<E> implements Cloneable {
    public static final Object f = new Object();
    public boolean b = false;
    public long[] c;
    public Object[] d;
    public int e;

    public C0765tk() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.c = new long[i4];
        this.d = new Object[i4];
    }

    public final void a(long j, Long l) {
        int i = this.e;
        if (i != 0 && j <= this.c[i - 1]) {
            f(j, l);
            return;
        }
        if (this.b && i >= this.c.length) {
            d();
        }
        int i2 = this.e;
        if (i2 >= this.c.length) {
            int i3 = (i2 + 1) * 8;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 8;
            long[] jArr = new long[i6];
            Object[] objArr = new Object[i6];
            long[] jArr2 = this.c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.c = jArr;
            this.d = objArr;
        }
        this.c[i2] = j;
        this.d[i2] = l;
        this.e = i2 + 1;
    }

    public final void b() {
        int i = this.e;
        Object[] objArr = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.e = 0;
        this.b = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C0765tk<E> clone() {
        try {
            C0765tk<E> c0765tk = (C0765tk) super.clone();
            c0765tk.c = (long[]) this.c.clone();
            c0765tk.d = (Object[]) this.d.clone();
            return c0765tk;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final void d() {
        int i = this.e;
        long[] jArr = this.c;
        Object[] objArr = this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.b = false;
        this.e = i2;
    }

    public final Object e(long j, Long l) {
        Object obj;
        int iG = C0548ni.g(this.c, this.e, j);
        return (iG < 0 || (obj = this.d[iG]) == f) ? l : obj;
    }

    public final void f(long j, E e) {
        int iG = C0548ni.g(this.c, this.e, j);
        if (iG >= 0) {
            this.d[iG] = e;
            return;
        }
        int iG2 = iG ^ (-1);
        int i = this.e;
        if (iG2 < i) {
            Object[] objArr = this.d;
            if (objArr[iG2] == f) {
                this.c[iG2] = j;
                objArr[iG2] = e;
                return;
            }
        }
        if (this.b && i >= this.c.length) {
            d();
            iG2 = C0548ni.g(this.c, this.e, j) ^ (-1);
        }
        int i2 = this.e;
        if (i2 >= this.c.length) {
            int i3 = (i2 + 1) * 8;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 8;
            long[] jArr = new long[i6];
            Object[] objArr2 = new Object[i6];
            long[] jArr2 = this.c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.c = jArr;
            this.d = objArr2;
        }
        int i7 = this.e - iG2;
        if (i7 != 0) {
            long[] jArr3 = this.c;
            int i8 = iG2 + 1;
            System.arraycopy(jArr3, iG2, jArr3, i8, i7);
            Object[] objArr4 = this.d;
            System.arraycopy(objArr4, iG2, objArr4, i8, this.e - iG2);
        }
        this.c[iG2] = j;
        this.d[iG2] = e;
        this.e++;
    }

    public final int g() {
        if (this.b) {
            d();
        }
        return this.e;
    }

    public final E h(int i) {
        if (this.b) {
            d();
        }
        return (E) this.d[i];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append('{');
        for (int i = 0; i < this.e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (this.b) {
                d();
            }
            sb.append(this.c[i]);
            sb.append('=');
            E eH = h(i);
            if (eH != this) {
                sb.append(eH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
