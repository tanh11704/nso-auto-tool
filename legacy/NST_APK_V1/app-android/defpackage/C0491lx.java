package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: lx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UseCaseAttachState.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0491lx {
    public final LinkedHashMap a = new LinkedHashMap();

    /* JADX INFO: renamed from: lx$a */
    /* JADX INFO: compiled from: UseCaseAttachState.java */
    public static final class a {
        public final C0414js a;
        public final InterfaceC0527mx<?> b;
        public boolean c = false;
        public boolean d = false;

        public a(C0414js c0414js, InterfaceC0527mx<?> interfaceC0527mx) {
            this.a = c0414js;
            this.b = interfaceC0527mx;
        }
    }

    public C0491lx(String str) {
    }

    public final C0414js.f a() {
        C0414js.f fVar = new C0414js.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            a aVar = (a) entry.getValue();
            if (aVar.c) {
                fVar.a(aVar.a);
                arrayList.add((String) entry.getKey());
            }
        }
        arrayList.toString();
        C0622pk.a("UseCaseAttachState");
        return fVar;
    }

    public final Collection<C0414js> b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((a) entry.getValue()).c) {
                arrayList.add(((a) entry.getValue()).a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public final Collection<InterfaceC0527mx<?>> c() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((a) entry.getValue()).c) {
                arrayList.add(((a) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public final boolean d(String str) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            return ((a) linkedHashMap.get(str)).c;
        }
        return false;
    }

    public final void e(String str, C0414js c0414js, InterfaceC0527mx<?> interfaceC0527mx) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            a aVar = new a(c0414js, interfaceC0527mx);
            a aVar2 = (a) linkedHashMap.get(str);
            aVar.c = aVar2.c;
            aVar.d = aVar2.d;
            linkedHashMap.put(str, aVar);
        }
    }
}
