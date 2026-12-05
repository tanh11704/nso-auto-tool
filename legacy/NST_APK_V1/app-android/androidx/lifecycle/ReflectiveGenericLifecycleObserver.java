package androidx.lifecycle;

import defpackage.Cj;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements d {
    public final Object a;
    public final a.C0026a b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        a aVar = a.c;
        Class<?> cls = obj.getClass();
        a.C0026a c0026a = (a.C0026a) aVar.a.get(cls);
        this.b = c0026a == null ? aVar.a(cls, null) : c0026a;
    }

    @Override // androidx.lifecycle.d
    public final void d(Cj cj, c.b bVar) {
        HashMap map = this.b.a;
        List list = (List) map.get(bVar);
        Object obj = this.a;
        a.C0026a.a(list, cj, bVar, obj);
        a.C0026a.a((List) map.get(c.b.ON_ANY), cj, bVar, obj);
    }
}
