package defpackage;

import androidx.activity.OnBackPressedDispatcher;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Y7 implements InterfaceC0863wa {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Y7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC0863wa
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((C0110b8) this.b).c((Hp) obj);
                break;
            case 1:
                OnBackPressedDispatcher onBackPressedDispatcher = (OnBackPressedDispatcher) this.b;
                onBackPressedDispatcher.getClass();
                if (C0107b5.a()) {
                    onBackPressedDispatcher.c();
                }
                break;
            case 2:
                Gp.b bVar = (Gp.b) obj;
                Gp gp = (Gp) this.b;
                gp.getClass();
                if (!((Sq) bVar.b().e).g) {
                    gp.a.execute(new RunnableC0459l1(gp, 18, bVar));
                    break;
                }
                break;
            case 3:
                Hp hp = (Hp) obj;
                Qs qs = (Qs) this.b;
                qs.getClass();
                Pv.a();
                C0509mf.i("Cannot handle multi-image capture.", hp.g.size() == 1);
                C0509mf.i("Already has an existing request.", qs.a == null);
                qs.a = hp;
                Vr vr = new Vr(qs, 1, hp);
                ExecutorC0470lc executorC0470lcP = C0505mb.p();
                Xj<Void> xj = hp.h;
                xj.a(new C0797ug.b(xj, vr), executorC0470lcP);
                break;
            case 4:
                C0622pk.a("SurfaceViewImpl");
                AbstractC0950yp.a aVar = (AbstractC0950yp.a) this.b;
                if (aVar != null) {
                    ((C0181d8) aVar).a();
                }
                break;
            default:
                ((C0607p5.a) this.b).a((Iu.c) obj);
                break;
        }
    }
}
