package androidx.recyclerview.widget;

import defpackage.B4;
import defpackage.C0831ve;
import defpackage.Uj;
import java.io.File;
import java.lang.reflect.Array;
import java.util.Comparator;

/* JADX INFO: compiled from: SortedList.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class B<T> {
    public T[] a;
    public b b;
    public a c;
    public final Class<T> e = File.class;
    public int d = 0;

    /* JADX INFO: compiled from: SortedList.java */
    public static class a<T2> extends b<T2> {
        public final b<T2> a;
        public final B4 b;

        public a(b<T2> bVar) {
            this.a = bVar;
            this.b = new B4(bVar);
        }

        @Override // defpackage.Uj
        public final void a(int i, int i2) {
            this.b.a(i, i2);
        }

        @Override // defpackage.Uj
        public final void b(int i, int i2) {
            this.b.b(i, i2);
        }

        @Override // androidx.recyclerview.widget.B.b, defpackage.Uj
        public final void c(int i, int i2, Object obj) {
            this.b.c(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.B.b, java.util.Comparator
        public final int compare(T2 t2, T2 t3) {
            return this.a.compare(t2, t3);
        }

        @Override // androidx.recyclerview.widget.B.b
        public final boolean d(Object obj, File file) {
            return this.a.d(obj, file);
        }

        @Override // androidx.recyclerview.widget.B.b
        public final boolean e(Object obj, File file) {
            return this.a.e(obj, file);
        }

        @Override // androidx.recyclerview.widget.B.b
        public final Object f(Object obj, File file) {
            return this.a.f(obj, file);
        }
    }

    /* JADX INFO: compiled from: SortedList.java */
    public static abstract class b<T2> implements Comparator<T2>, Uj {
        public abstract void c(int i, int i2, Object obj);

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t3);

        public abstract boolean d(Object obj, File file);

        public abstract boolean e(Object obj, File file);

        public Object f(Object obj, File file) {
            return null;
        }
    }

    public B(C0831ve c0831ve, int i) {
        this.a = (T[]) ((Object[]) Array.newInstance((Class<?>) File.class, i));
        this.b = c0831ve;
    }

    public final T a(int i) {
        if (i < this.d && i >= 0) {
            return this.a[i];
        }
        throw new IndexOutOfBoundsException("Asked to get item at " + i + " but size is " + this.d);
    }
}
