package defpackage;

import defpackage.Nv;
import java.lang.Comparable;
import java.util.Arrays;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Mv<T extends Nv & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;
    public T[] a;

    public final void a(T t) {
        t.f((Ed.b) this);
        T[] tArr = this.a;
        if (tArr == null) {
            tArr = (T[]) new Nv[4];
            this.a = tArr;
        } else if (this._size >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, this._size * 2);
            Bi.d("copyOf(this, newSize)", objArrCopyOf);
            tArr = (T[]) ((Nv[]) objArrCopyOf);
            this.a = tArr;
        }
        int i = this._size;
        this._size = i + 1;
        tArr[i] = t;
        t.a(i);
        g(i);
    }

    public final boolean b() {
        return this._size == 0;
    }

    public final T c() {
        T t;
        synchronized (this) {
            T[] tArr = this.a;
            t = tArr == null ? null : tArr[0];
        }
        return t;
    }

    public final void d(Nv nv) {
        synchronized (this) {
            if (nv.d() != null) {
                e(nv.b());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e A[LOOP:0: B:9:0x0033->B:21:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[EDGE_INSN: B:24:0x0073->B:22:0x0073 BREAK  A[LOOP:0: B:9:0x0033->B:21:0x006e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[EDGE_INSN: B:25:0x0073->B:22:0x0073 BREAK  A[LOOP:0: B:9:0x0033->B:21:0x006e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final T e(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        T[] tArr = this.a;
        Bi.b(tArr);
        this._size--;
        if (i < this._size) {
            h(i, this._size);
            int i5 = (i - 1) / 2;
            if (i > 0) {
                Object obj5 = tArr[i];
                Bi.b(obj5);
                Object obj6 = tArr[i5];
                Bi.b(obj6);
                if (((Comparable) obj5).compareTo(obj6) < 0) {
                    h(i, i5);
                    g(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= this._size) {
                            break;
                        }
                        objArr = this.a;
                        Bi.b(objArr);
                        i4 = i2 + 2;
                        if (i4 < this._size) {
                            obj3 = objArr[i4];
                            Bi.b(obj3);
                            obj4 = objArr[i3];
                            Bi.b(obj4);
                            if (((Comparable) obj3).compareTo(obj4) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        obj = objArr[i];
                        Bi.b(obj);
                        obj2 = objArr[i4];
                        Bi.b(obj2);
                        if (((Comparable) obj).compareTo(obj2) <= 0) {
                            break;
                        }
                        h(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= this._size) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    Bi.b(objArr);
                    i4 = i2 + 2;
                    if (i4 < this._size) {
                        obj3 = objArr[i4];
                        Bi.b(obj3);
                        obj4 = objArr[i3];
                        Bi.b(obj4);
                        if (((Comparable) obj3).compareTo(obj4) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    obj = objArr[i];
                    Bi.b(obj);
                    obj2 = objArr[i4];
                    Bi.b(obj2);
                    if (((Comparable) obj).compareTo(obj2) <= 0) {
                        break;
                        break;
                    }
                    h(i, i4);
                    i = i4;
                }
            }
        }
        T t = (T) tArr[this._size];
        Bi.b(t);
        t.f(null);
        t.a(-1);
        tArr[this._size] = null;
        return t;
    }

    public final T f() {
        T t;
        synchronized (this) {
            t = this._size > 0 ? (T) e(0) : null;
        }
        return t;
    }

    public final void g(int i) {
        while (i > 0) {
            Object[] objArr = this.a;
            Bi.b(objArr);
            int i2 = (i - 1) / 2;
            Object obj = objArr[i2];
            Bi.b(obj);
            Object obj2 = objArr[i];
            Bi.b(obj2);
            if (((Comparable) obj).compareTo(obj2) <= 0) {
                return;
            }
            h(i, i2);
            i = i2;
        }
    }

    public final void h(int i, int i2) {
        T[] tArr = this.a;
        Bi.b(tArr);
        T t = tArr[i2];
        Bi.b(t);
        T t2 = tArr[i];
        Bi.b(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.a(i);
        t2.a(i2);
    }
}
