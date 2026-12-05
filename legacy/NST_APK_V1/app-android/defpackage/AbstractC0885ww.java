package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ww, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0885ww<F, T> implements Iterator<T> {
    public final Iterator<? extends F> b;

    public AbstractC0885ww(Iterator<? extends F> it) {
        it.getClass();
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return (T) ((Map.Entry) this.b.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.b.remove();
    }
}
