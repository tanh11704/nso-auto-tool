package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: renamed from: v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0816v implements Function {
    public final /* synthetic */ AbstractC0852w.a a;

    public /* synthetic */ C0816v(AbstractC0852w.a aVar) {
        this.a = aVar;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        AbstractC0852w.a aVar = this.a;
        Map.Entry entry = (Map.Entry) obj;
        aVar.getClass();
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        E e = (E) AbstractC0852w.this;
        e.getClass();
        return new Vh(key, new AbstractC0852w.d(key, (Set) collection));
    }
}
