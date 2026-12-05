package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: ImmutableEntry.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vh<K, V> extends AbstractC0888x<K, V> implements Serializable {
    public final K b;
    public final V c;

    /* JADX WARN: Multi-variable type inference failed */
    public Vh(Object obj, AbstractC0852w.d dVar) {
        this.b = obj;
        this.c = dVar;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
