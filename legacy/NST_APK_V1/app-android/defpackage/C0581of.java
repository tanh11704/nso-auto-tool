package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: of, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ForceCloseDeferrableSurface.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0581of {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public C0581of(C0270fq c0270fq, C0270fq c0270fq2) {
        this.a = c0270fq2.a(Ev.class);
        this.b = c0270fq.a(C0591op.class);
        this.c = c0270fq.a(C0362ia.class);
    }

    public final void a(ArrayList arrayList) {
        if ((this.a || this.b || this.c) && arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Eb) it.next()).a();
            }
            C0622pk.a("ForceCloseDeferrableSurface");
        }
    }
}
