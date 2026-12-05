package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Lj<E> extends AbstractC0960z<E> implements RandomAccess, Serializable {
    public E[] b;
    public final int c;
    public int d;
    public boolean e;
    public final Lj<E> f;
    public final Lj<E> g;

    /* JADX INFO: compiled from: ListBuilder.kt */
    public static final class a<E> implements ListIterator<E> {
        public final Lj<E> b;
        public int c;
        public int d;

        public a(Lj<E> lj, int i) {
            Bi.e("list", lj);
            this.b = lj;
            this.c = i;
            this.d = -1;
        }

        @Override // java.util.ListIterator
        public final void add(E e) {
            int i = this.c;
            this.c = i + 1;
            this.b.add(i, e);
            this.d = -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.c < this.b.d;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.c > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            int i = this.c;
            Lj<E> lj = this.b;
            if (i >= lj.d) {
                throw new NoSuchElementException();
            }
            this.c = i + 1;
            this.d = i;
            return lj.b[lj.c + i];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.c;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            int i = this.c;
            if (i <= 0) {
                throw new NoSuchElementException();
            }
            int i2 = i - 1;
            this.c = i2;
            this.d = i2;
            Lj<E> lj = this.b;
            return lj.b[lj.c + i2];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.c - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i = this.d;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.b.remove(i);
            this.c = this.d;
            this.d = -1;
        }

        @Override // java.util.ListIterator
        public final void set(E e) {
            int i = this.d;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.b.set(i, e);
        }
    }

    public Lj(E[] eArr, int i, int i2, boolean z, Lj<E> lj, Lj<E> lj2) {
        this.b = eArr;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = lj;
        this.g = lj2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        d();
        c(this.c + this.d, e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> collection) {
        Bi.e("elements", collection);
        d();
        int size = collection.size();
        b(this.c + this.d, collection, size);
        return size > 0;
    }

    public final void b(int i, Collection<? extends E> collection, int i2) {
        Lj<E> lj = this.f;
        if (lj != null) {
            lj.b(i, collection, i2);
            this.b = lj.b;
            this.d += i2;
        } else {
            e(i, i2);
            Iterator<? extends E> it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.b[i + i3] = it.next();
            }
        }
    }

    public final void c(int i, E e) {
        Lj<E> lj = this.f;
        if (lj == null) {
            e(i, 1);
            this.b[i] = e;
        } else {
            lj.c(i, e);
            this.b = lj.b;
            this.d++;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        h(this.c, this.d);
    }

    public final void d() {
        Lj<E> lj;
        if (this.e || ((lj = this.g) != null && lj.e)) {
            throw new UnsupportedOperationException();
        }
    }

    public final void e(int i, int i2) {
        int i3 = this.d + i2;
        if (this.f != null) {
            throw new IllegalStateException();
        }
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.b;
        if (i3 > eArr.length) {
            int length = eArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? ReverbSourceControl.DISCONNECT : 2147483639;
            }
            E[] eArr2 = (E[]) Arrays.copyOf(eArr, i4);
            Bi.d("copyOf(this, newSize)", eArr2);
            this.b = eArr2;
        }
        E[] eArr3 = this.b;
        C0641q3.B(i + i2, i, eArr3, this.c + this.d, eArr3);
        this.d += i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            E[] eArr = this.b;
            int i = this.d;
            if (i != list.size()) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (!Bi.a(eArr[this.c + i2], list.get(i2))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final E f(int i) {
        Lj<E> lj = this.f;
        if (lj != null) {
            E eF = lj.f(i);
            this.d--;
            return eF;
        }
        E[] eArr = this.b;
        E e = eArr[i];
        int i2 = this.d;
        int i3 = this.c;
        C0641q3.B(i, i + 1, eArr, i2 + i3, eArr);
        E[] eArr2 = this.b;
        int i4 = (i3 + this.d) - 1;
        Bi.e("<this>", eArr2);
        eArr2[i4] = null;
        this.d--;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        int i2 = this.d;
        if (i >= 0 && i < i2) {
            return this.b[this.c + i];
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    public final void h(int i, int i2) {
        Lj<E> lj = this.f;
        if (lj != null) {
            lj.h(i, i2);
        } else {
            E[] eArr = this.b;
            C0641q3.B(i, i + i2, eArr, this.d, eArr);
            E[] eArr2 = this.b;
            int i3 = this.d;
            Vi.r(i3 - i2, i3, eArr2);
        }
        this.d -= i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.b;
        int i = this.d;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            E e = eArr[this.c + i2];
            iHashCode = (iHashCode * 31) + (e != null ? e.hashCode() : 0);
        }
        return iHashCode;
    }

    public final int i(int i, int i2, Collection<? extends E> collection, boolean z) {
        Lj<E> lj = this.f;
        if (lj != null) {
            int i3 = lj.i(i, i2, collection, z);
            this.d -= i3;
            return i3;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = i + i4;
            if (collection.contains(this.b[i6]) == z) {
                E[] eArr = this.b;
                i4++;
                eArr[i5 + i] = eArr[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i2 - i5;
        E[] eArr2 = this.b;
        C0641q3.B(i + i5, i2 + i, eArr2, this.d, eArr2);
        E[] eArr3 = this.b;
        int i8 = this.d;
        Vi.r(i8 - i7, i8, eArr3);
        this.d -= i7;
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.d; i++) {
            if (Bi.a(this.b[this.c + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.d == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.d - 1; i >= 0; i--) {
            if (Bi.a(this.b[this.c + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return new a(this, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<? extends Object> collection) {
        Bi.e("elements", collection);
        d();
        return i(this.c, this.d, collection, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<? extends Object> collection) {
        Bi.e("elements", collection);
        d();
        return i(this.c, this.d, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        d();
        int i2 = this.d;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
        E[] eArr = this.b;
        int i3 = this.c;
        E e2 = eArr[i3 + i];
        eArr[i3 + i] = e;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List<E> subList(int i, int i2) {
        int i3 = this.d;
        if (i < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
        if (i > i2) {
            throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
        }
        E[] eArr = this.b;
        int i4 = this.c + i;
        int i5 = i2 - i;
        boolean z = this.e;
        Lj<E> lj = this.g;
        return new Lj(eArr, i4, i5, z, this, lj == null ? this : lj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] tArr) {
        Bi.e("destination", tArr);
        int length = tArr.length;
        int i = this.d;
        int i2 = this.c;
        if (length < i) {
            T[] tArr2 = (T[]) Arrays.copyOfRange(this.b, i2, i + i2, tArr.getClass());
            Bi.d("copyOfRange(array, offse…h, destination.javaClass)", tArr2);
            return tArr2;
        }
        C0641q3.B(0, i2, this.b, i + i2, tArr);
        int length2 = tArr.length;
        int i3 = this.d;
        if (length2 > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        E[] eArr = this.b;
        int i = this.d;
        StringBuilder sb = new StringBuilder((i * 3) + 2);
        sb.append("[");
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(eArr[this.c + i2]);
        }
        sb.append("]");
        String string = sb.toString();
        Bi.d("sb.toString()", string);
        return string;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i) {
        int i2 = this.d;
        if (i >= 0 && i <= i2) {
            return new a(this, i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        d();
        int i2 = this.d;
        if (i >= 0 && i <= i2) {
            c(this.c + i, e);
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends E> collection) {
        Bi.e("elements", collection);
        d();
        int i2 = this.d;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            b(this.c + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        E[] eArr = this.b;
        int i = this.d;
        int i2 = this.c;
        int i3 = i + i2;
        Bi.e("<this>", eArr);
        int length = eArr.length;
        if (i3 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(eArr, i2, i3);
            Bi.d("copyOfRange(this, fromIndex, toIndex)", objArrCopyOfRange);
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + length + ").");
    }

    public Lj() {
        this(new Object[10], 0, 0, false, null, null);
    }
}
