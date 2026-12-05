package defpackage;

import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: WeakStack.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hy<T> extends AbstractCollection<T> {
    public final ArrayList b = new ArrayList();

    /* JADX INFO: compiled from: WeakStack.kt */
    public static final class a<T> implements Iterator<T> {
        public final Iterator<WeakReference<T>> b;
        public T c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Iterator<? extends WeakReference<T>> it) {
            Bi.e("iterator", it);
            this.b = it;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            T t;
            if (this.c != null) {
                return true;
            }
            do {
                Iterator<WeakReference<T>> it = this.b;
                if (!it.hasNext()) {
                    return false;
                }
                t = it.next().get();
            } while (t == null);
            this.c = t;
            return true;
        }

        @Override // java.util.Iterator
        public final T next() {
            T t = this.c;
            this.c = null;
            while (t == null) {
                t = this.b.next().get();
            }
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.b.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(T t) {
        return this.b.add(new WeakReference(t));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (obj.equals(((WeakReference) it.next()).get())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this.b.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj != null) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (obj.equals(((WeakReference) arrayList.get(i)).get())) {
                    arrayList.remove(i);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        ArrayList<WeakReference> arrayList = this.b;
        for (WeakReference weakReference : arrayList) {
            if (weakReference.get() == null) {
                arrayList.remove(weakReference);
            }
        }
        return arrayList.size();
    }
}
