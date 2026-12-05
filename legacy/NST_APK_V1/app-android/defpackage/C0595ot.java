package defpackage;

/* JADX INFO: renamed from: ot, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SparseArrayCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0595ot<E> implements Cloneable {
    public static final Object f = new Object();
    public boolean b = false;
    public int[] c;
    public Object[] d;
    public int e;

    public C0595ot() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.c = new int[i4];
        this.d = new Object[i4];
    }

    public final void a(int i, E e) {
        int i2 = this.e;
        if (i2 != 0 && i <= this.c[i2 - 1]) {
            e(i, e);
            return;
        }
        if (this.b && i2 >= this.c.length) {
            c();
        }
        int i3 = this.e;
        if (i3 >= this.c.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            int[] iArr = new int[i7];
            Object[] objArr = new Object[i7];
            int[] iArr2 = this.c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.c = iArr;
            this.d = objArr;
        }
        this.c[i3] = i;
        this.d[i3] = e;
        this.e = i3 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0595ot<E> clone() {
        try {
            C0595ot<E> c0595ot = (C0595ot) super.clone();
            c0595ot.c = (int[]) this.c.clone();
            c0595ot.d = (Object[]) this.d.clone();
            return c0595ot;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final void c() {
        int i = this.e;
        int[] iArr = this.c;
        Object[] objArr = this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.b = false;
        this.e = i2;
    }

    public final Object d(int i, Integer num) {
        Object obj;
        int iF = C0548ni.f(this.c, this.e, i);
        return (iF < 0 || (obj = this.d[iF]) == f) ? num : obj;
    }

    public final void e(int i, E e) {
        int iF = C0548ni.f(this.c, this.e, i);
        if (iF >= 0) {
            this.d[iF] = e;
            return;
        }
        int iF2 = iF ^ (-1);
        int i2 = this.e;
        if (iF2 < i2) {
            Object[] objArr = this.d;
            if (objArr[iF2] == f) {
                this.c[iF2] = i;
                objArr[iF2] = e;
                return;
            }
        }
        if (this.b && i2 >= this.c.length) {
            c();
            iF2 = C0548ni.f(this.c, this.e, i) ^ (-1);
        }
        int i3 = this.e;
        if (i3 >= this.c.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            int[] iArr = new int[i7];
            Object[] objArr2 = new Object[i7];
            int[] iArr2 = this.c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.c = iArr;
            this.d = objArr2;
        }
        int i8 = this.e - iF2;
        if (i8 != 0) {
            int[] iArr3 = this.c;
            int i9 = iF2 + 1;
            System.arraycopy(iArr3, iF2, iArr3, i9, i8);
            Object[] objArr4 = this.d;
            System.arraycopy(objArr4, iF2, objArr4, i9, this.e - iF2);
        }
        this.c[iF2] = i;
        this.d[iF2] = e;
        this.e++;
    }

    public final int f() {
        if (this.b) {
            c();
        }
        return this.e;
    }

    public final E g(int i) {
        if (this.b) {
            c();
        }
        return (E) this.d[i];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append('{');
        for (int i = 0; i < this.e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (this.b) {
                c();
            }
            sb.append(this.c[i]);
            sb.append('=');
            E eG = g(i);
            if (eG != this) {
                sb.append(eG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
