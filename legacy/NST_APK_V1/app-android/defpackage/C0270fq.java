package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: fq, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0270fq {
    public final ArrayList a;

    public C0270fq(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }

    public final boolean a(Class<? extends InterfaceC0234eq> cls) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC0234eq) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public final <T extends InterfaceC0234eq> T b(Class<T> cls) {
        for (T t : this.a) {
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }
}
