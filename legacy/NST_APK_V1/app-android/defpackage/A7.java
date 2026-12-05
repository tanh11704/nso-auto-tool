package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: CameraStateMachine.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class A7 {
    public final B7 a;
    public final Em<AbstractC0968z7> b;

    public A7(B7 b7) {
        this.a = b7;
        Em<AbstractC0968z7> em = new Em<>();
        this.b = em;
        em.k(new N3(5, null));
    }

    public final void a(InterfaceC0573o7.a aVar, O3 o3) {
        N3 n3;
        switch (aVar) {
            case c:
                B7 b7 = this.a;
                synchronized (b7.b) {
                    Iterator it = b7.e.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            n3 = new N3(1, null);
                        } else if (((B7.a) ((Map.Entry) it.next()).getValue()).a == InterfaceC0573o7.a.g) {
                            n3 = new N3(2, null);
                        }
                    }
                }
                break;
            case d:
                n3 = new N3(2, o3);
                break;
            case e:
            case f:
                n3 = new N3(3, o3);
                break;
            case g:
            case i:
                n3 = new N3(4, o3);
                break;
            case h:
            case j:
                n3 = new N3(5, o3);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        n3.toString();
        aVar.toString();
        V0.u(o3);
        C0622pk.a("CameraStateMachine");
        AbstractC0968z7 abstractC0968z7D = this.b.d();
        if (abstractC0968z7D != n3) {
            if (abstractC0968z7D == null || !abstractC0968z7D.equals(n3)) {
                n3.toString();
                C0622pk.a("CameraStateMachine");
                this.b.k(n3);
            }
        }
    }
}
