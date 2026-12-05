package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: AbstractSetMultimap.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class E<K, V> extends AbstractC0852w<K, V> {
    public E(HashMap map) {
        super(map);
    }

    @Override // defpackage.Am
    public final AbstractC0852w.a a() {
        AbstractC0852w.a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        AbstractC0852w.a aVar2 = new AbstractC0852w.a(this.d);
        this.c = aVar2;
        return aVar2;
    }
}
