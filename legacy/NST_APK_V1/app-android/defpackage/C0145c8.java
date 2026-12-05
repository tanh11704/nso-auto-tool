package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: c8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureRequestOptions.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0145c8 implements InterfaceC0771tq {
    public final W9 E;

    /* JADX INFO: renamed from: c8$a */
    /* JADX INFO: compiled from: CaptureRequestOptions.java */
    public static final class a implements InterfaceC0073ae<C0145c8> {
        public final Hm a = Hm.L();

        public static a d(W9 w9) {
            a aVar = new a();
            w9.G(new J1(aVar, 4, w9));
            return aVar;
        }

        @Override // defpackage.InterfaceC0073ae
        public final Cm a() {
            throw null;
        }

        public final C0145c8 c() {
            return new C0145c8(Zn.K(this.a));
        }
    }

    public C0145c8(W9 w9) {
        this.E = w9;
    }

    @Override // defpackage.W9
    public final /* synthetic */ boolean C(W9.a aVar) {
        return V0.a(this, aVar);
    }

    @Override // defpackage.W9
    public final void G(J1 j1) {
        r().G(j1);
    }

    @Override // defpackage.W9
    public final /* synthetic */ W9.b I(W9.a aVar) {
        return V0.e(this, aVar);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object a(W9.a aVar, W9.b bVar) {
        return V0.j(this, aVar, bVar);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Set e(W9.a aVar) {
        return V0.f(this, aVar);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object j(W9.a aVar) {
        return V0.h(this, aVar);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object q(W9.a aVar, Object obj) {
        return V0.i(this, aVar, obj);
    }

    @Override // defpackage.InterfaceC0771tq
    public final W9 r() {
        return this.E;
    }

    @Override // defpackage.W9
    public final /* synthetic */ Set w() {
        return V0.g(this);
    }
}
