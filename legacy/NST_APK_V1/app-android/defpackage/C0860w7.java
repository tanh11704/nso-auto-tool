package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0860w7 {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();

    public C0860w7() {
        new HashSet();
    }

    public final LinkedHashSet<InterfaceC0573o7> a() {
        LinkedHashSet<InterfaceC0573o7> linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet<>((Collection<? extends InterfaceC0573o7>) this.b.values());
        }
        return linkedHashSet;
    }

    public final void b(InterfaceC0429k7 interfaceC0429k7) {
        synchronized (this.a) {
            try {
                for (String str : interfaceC0429k7.c()) {
                    C0622pk.a("CameraRepository");
                    this.b.put(str, interfaceC0429k7.b(str));
                }
            } catch (D7 e) {
                throw new C0226ei(e);
            }
        }
    }
}
