package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: sy, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0743sy extends AbstractC0572o6 {
    public final /* synthetic */ C0779ty a;

    public C0743sy(C0779ty c0779ty) {
        this.a = c0779ty;
    }

    @Override // defpackage.AbstractC0572o6
    public final void b(InterfaceC0751t6 interfaceC0751t6) {
        Iterator<AbstractC0455kx> it = this.a.a.iterator();
        while (it.hasNext()) {
            C0414js c0414js = it.next().m;
            Iterator<AbstractC0572o6> it2 = c0414js.f.e.iterator();
            while (it2.hasNext()) {
                it2.next().b(new C0815uy(interfaceC0751t6, c0414js.f.g, -1L));
            }
        }
    }
}
