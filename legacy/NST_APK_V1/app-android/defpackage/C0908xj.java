package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0908xj implements InterfaceC0465l7 {
    public final int b;

    public C0908xj(int i) {
        this.b = i;
    }

    @Override // defpackage.InterfaceC0465l7
    public final U3 a() {
        return InterfaceC0465l7.a;
    }

    @Override // defpackage.InterfaceC0465l7
    public final ArrayList b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC0501m7 interfaceC0501m7 = (InterfaceC0501m7) it.next();
            C0509mf.c("The camera info doesn't contain internal implementation.", interfaceC0501m7 instanceof InterfaceC0537n7);
            if (interfaceC0501m7.b() == this.b) {
                arrayList.add(interfaceC0501m7);
            }
        }
        return arrayList;
    }
}
