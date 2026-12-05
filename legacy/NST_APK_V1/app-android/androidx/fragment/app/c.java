package androidx.fragment.app;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c implements Runnable {
    public final /* synthetic */ List b;
    public final /* synthetic */ m.d c;
    public final /* synthetic */ g d;

    public c(g gVar, ArrayList arrayList, m.d dVar) {
        this.d = gVar;
        this.b = arrayList;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.b;
        m.d dVar = this.c;
        if (list.contains(dVar)) {
            list.remove(dVar);
            this.d.getClass();
            dVar.a.a(dVar.c.H);
        }
    }
}
