package defpackage;

/* JADX INFO: renamed from: qh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0655qh implements C0414js.c {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Lt c;
    public final /* synthetic */ AbstractC0455kx d;
    public final /* synthetic */ InterfaceC0527mx e;

    public /* synthetic */ C0655qh(AbstractC0455kx abstractC0455kx, String str, InterfaceC0527mx interfaceC0527mx, Lt lt, int i) {
        this.a = i;
        this.d = abstractC0455kx;
        this.b = str;
        this.e = interfaceC0527mx;
        this.c = lt;
    }

    @Override // defpackage.C0414js.c
    public final void a() {
        switch (this.a) {
            case 0:
                C0690rh c0690rh = (C0690rh) this.d;
                String str = this.b;
                if (!c0690rh.j(str)) {
                    c0690rh.C(false);
                } else {
                    C0489lv c0489lv = c0690rh.u;
                    c0489lv.getClass();
                    Pv.a();
                    c0489lv.f = true;
                    Sq sq = c0489lv.d;
                    if (sq != null) {
                        Pv.a();
                        if (!sq.d.c.isDone()) {
                            C0798uh c0798uh = new C0798uh("The request is aborted silently and retried.", null);
                            Pv.a();
                            sq.g = true;
                            Xj<Void> xj = sq.h;
                            xj.getClass();
                            xj.cancel(true);
                            sq.e.b(c0798uh);
                            sq.f.a(null);
                            C0489lv c0489lv2 = (C0489lv) sq.b;
                            c0489lv2.getClass();
                            Pv.a();
                            c0489lv2.a.addFirst(sq.a);
                        }
                    }
                    c0690rh.C(true);
                    C0414js.b bVarD = c0690rh.D(str, (C0726sh) this.e, this.c);
                    c0690rh.s = bVarD;
                    c0690rh.B(bVarD.c());
                    c0690rh.o();
                    C0489lv c0489lv3 = c0690rh.u;
                    c0489lv3.getClass();
                    Pv.a();
                    c0489lv3.f = false;
                    c0489lv3.b();
                }
                break;
            default:
                It it = (It) this.d;
                it.C();
                String str2 = this.b;
                if (it.j(str2)) {
                    it.B(it.D(str2, this.e, this.c));
                    it.o();
                }
                break;
        }
    }
}
