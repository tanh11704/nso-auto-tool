package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0852w<K, V> extends AbstractC0924y<K, V> implements Serializable {
    public final transient Map<K, Collection<V>> d;
    public transient int e;

    /* JADX INFO: renamed from: w$a */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    public class a extends Nk.d<K, Collection<V>> {
        public final transient Map<K, Collection<V>> d;

        /* JADX INFO: renamed from: w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        public class C0055a extends Nk.a<K, Collection<V>> {
            public C0055a() {
            }

            @Override // Nk.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(@CheckForNull Object obj) {
                Set<Map.Entry<K, Collection<V>>> setEntrySet = a.this.d.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return a.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(@CheckForNull Object obj) {
                Collection<V> collectionRemove;
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                AbstractC0852w abstractC0852w = AbstractC0852w.this;
                Object key = entry.getKey();
                Map<K, Collection<V>> map = abstractC0852w.d;
                map.getClass();
                try {
                    collectionRemove = map.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    collectionRemove = null;
                }
                Collection<V> collection = collectionRemove;
                if (collection == null) {
                    return true;
                }
                int size = collection.size();
                collection.clear();
                abstractC0852w.e -= size;
                return true;
            }

            @Override // java.util.Collection, java.lang.Iterable, java.util.Set
            public final Spliterator<Map.Entry<K, Collection<V>>> spliterator() {
                a aVar = a.this;
                Spliterator spliterator = aVar.d.entrySet().spliterator();
                C0816v c0816v = new C0816v(aVar);
                spliterator.getClass();
                return new C0431k9(spliterator, c0816v);
            }
        }

        /* JADX INFO: renamed from: w$a$b */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        public class b implements Iterator<Map.Entry<K, Collection<V>>> {
            public final Iterator<Map.Entry<K, Collection<V>>> b;

            @CheckForNull
            public Collection<V> c;

            public b() {
                this.b = a.this.d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                Map.Entry<K, Collection<V>> next = this.b.next();
                this.c = next.getValue();
                a aVar = a.this;
                aVar.getClass();
                K key = next.getKey();
                Collection<V> value = next.getValue();
                E e = (E) AbstractC0852w.this;
                e.getClass();
                return new Vh(key, new d(key, (Set) value));
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (!(this.c != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.b.remove();
                AbstractC0852w.this.e -= this.c.size();
                this.c.clear();
                this.c = null;
            }
        }

        public a(Map<K, Collection<V>> map) {
            this.d = map;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            AbstractC0852w abstractC0852w = AbstractC0852w.this;
            Map<K, Collection<V>> map = abstractC0852w.d;
            if (this.d != map) {
                b bVar = new b();
                while (bVar.hasNext()) {
                    bVar.next();
                    bVar.remove();
                }
                return;
            }
            Iterator<Collection<V>> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().clear();
            }
            map.clear();
            abstractC0852w.e = 0;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(@CheckForNull Object obj) {
            Map<K, Collection<V>> map = this.d;
            map.getClass();
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(@CheckForNull Object obj) {
            return this == obj || this.d.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public final Object get(@CheckForNull Object obj) {
            Collection<V> collection;
            Map<K, Collection<V>> map = this.d;
            map.getClass();
            try {
                collection = map.get(obj);
            } catch (ClassCastException | NullPointerException unused) {
                collection = null;
            }
            Collection<V> collection2 = collection;
            if (collection2 == null) {
                return null;
            }
            E e = (E) AbstractC0852w.this;
            e.getClass();
            return new d(obj, (Set) collection2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
            return this.d.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set<K> keySet() {
            AbstractC0852w abstractC0852w = AbstractC0852w.this;
            b bVar = abstractC0852w.b;
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = new b(abstractC0852w.d);
            abstractC0852w.b = bVar2;
            return bVar2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public final Object remove(@CheckForNull Object obj) {
            Collection<V> collectionRemove = this.d.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            AbstractC0852w abstractC0852w = AbstractC0852w.this;
            Mg mg = (Mg) abstractC0852w;
            mg.getClass();
            int i = Ao.a;
            HashSet hashSet = new HashSet(Nk.a(mg.f));
            hashSet.addAll(collectionRemove);
            abstractC0852w.e -= collectionRemove.size();
            collectionRemove.clear();
            return hashSet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.d.size();
        }

        @Override // java.util.AbstractMap
        public final String toString() {
            return this.d.toString();
        }
    }

    /* JADX INFO: renamed from: w$b */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    public class b extends Nk.b<K, Collection<V>> {

        /* JADX INFO: renamed from: w$b$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        public class a implements Iterator<K> {

            @CheckForNull
            public Map.Entry<K, Collection<V>> b;
            public final /* synthetic */ Iterator c;

            public a(Iterator it) {
                this.c = it;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.c.hasNext();
            }

            @Override // java.util.Iterator
            public final K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.c.next();
                this.b = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public final void remove() {
                Map.Entry<K, Collection<V>> entry = this.b;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection<V> value = entry.getValue();
                this.c.remove();
                AbstractC0852w.this.e -= value.size();
                value.clear();
                this.b = null;
            }
        }

        public b(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            Iterator<K> it = iterator();
            while (true) {
                a aVar = (a) it;
                if (!aVar.hasNext()) {
                    return;
                }
                aVar.next();
                aVar.remove();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return this.b.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(@CheckForNull Object obj) {
            return this == obj || this.b.keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return this.b.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a(this.b.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(@CheckForNull Object obj) {
            int size;
            Collection collection = (Collection) this.b.remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC0852w.this.e -= size;
            } else {
                size = 0;
            }
            return size > 0;
        }

        @Override // java.util.Collection, java.lang.Iterable, java.util.Set
        public final Spliterator<K> spliterator() {
            return this.b.keySet().spliterator();
        }
    }

    /* JADX INFO: renamed from: w$c */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    public class c extends AbstractCollection<V> {
        public final K b;
        public Collection<V> c;

        @CheckForNull
        public final AbstractC0852w<K, V>.c d = null;

        @CheckForNull
        public final Collection<V> e = null;

        /* JADX INFO: renamed from: w$c$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        public class a implements Iterator<V> {
            public final Iterator<V> b;
            public final Collection<V> c;

            public a() {
                Collection<V> collection = c.this.c;
                this.c = collection;
                this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                c cVar = c.this;
                cVar.c();
                if (cVar.c == this.c) {
                    return this.b.hasNext();
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final V next() {
                c cVar = c.this;
                cVar.c();
                if (cVar.c == this.c) {
                    return this.b.next();
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.b.remove();
                c cVar = c.this;
                AbstractC0852w.this.e--;
                cVar.d();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Object obj, Collection collection) {
            this.b = obj;
            this.c = collection;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V v) {
            c();
            boolean zIsEmpty = this.c.isEmpty();
            boolean zAdd = this.c.add(v);
            if (zAdd) {
                AbstractC0852w.this.e++;
                if (zIsEmpty) {
                    b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.c.addAll(collection);
            if (zAddAll) {
                AbstractC0852w.this.e += this.c.size() - size;
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        public final void b() {
            AbstractC0852w<K, V>.c cVar = this.d;
            if (cVar != null) {
                cVar.b();
            } else {
                AbstractC0852w.this.d.put(this.b, this.c);
            }
        }

        public final void c() {
            Collection<V> collection;
            AbstractC0852w<K, V>.c cVar = this.d;
            if (cVar != null) {
                cVar.c();
                if (cVar.c != this.e) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.c.isEmpty() || (collection = AbstractC0852w.this.d.get(this.b)) == null) {
                    return;
                }
                this.c = collection;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.c.clear();
            AbstractC0852w.this.e -= size;
            d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(@CheckForNull Object obj) {
            c();
            return this.c.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            c();
            return this.c.containsAll(collection);
        }

        public final void d() {
            AbstractC0852w<K, V>.c cVar = this.d;
            if (cVar != null) {
                cVar.d();
            } else if (this.c.isEmpty()) {
                AbstractC0852w.this.d.remove(this.b);
            }
        }

        @Override // java.util.Collection
        public final boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            c();
            return this.c.equals(obj);
        }

        @Override // java.util.Collection
        public final int hashCode() {
            c();
            return this.c.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            c();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(@CheckForNull Object obj) {
            c();
            boolean zRemove = this.c.remove(obj);
            if (zRemove) {
                AbstractC0852w.this.e--;
                d();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            collection.getClass();
            int size = size();
            boolean zRetainAll = this.c.retainAll(collection);
            if (zRetainAll) {
                AbstractC0852w.this.e += this.c.size() - size;
                d();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            c();
            return this.c.size();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<V> spliterator() {
            c();
            return this.c.spliterator();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            c();
            return this.c.toString();
        }
    }

    /* JADX INFO: renamed from: w$d */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    public class d extends AbstractC0852w<K, V>.c implements Set<V> {
        public d(K k, Set<V> set) {
            super(k, set);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zA = C0594os.a((Set) this.c, collection);
            if (zA) {
                AbstractC0852w.this.e += this.c.size() - size;
                d();
            }
            return zA;
        }
    }

    public AbstractC0852w(HashMap map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.d = map;
    }
}
