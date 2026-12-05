package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0130bs extends C0165cs {
    public static InterfaceC0093as K(Iterator it) {
        Bi.e("<this>", it);
        return new C0504ma(new C0200ds(it));
    }

    public static List L(InterfaceC0093as interfaceC0093as) {
        ArrayList arrayList = new ArrayList();
        Iterator it = interfaceC0093as.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : C0505mb.D(arrayList.get(0));
        }
        return C0830vd.b;
    }
}
