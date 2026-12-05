package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class E2 implements Xs, Nh.a, C0607p5.c, InterfaceC0784u3 {
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ E2(Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.InterfaceC0784u3
    public Xj apply(Object obj) {
        List list = (List) obj;
        Xu xu = (Xu) this.b;
        xu.getClass();
        xu.toString();
        C0622pk.a("SyncCaptureSessionBase");
        if (list.contains(null)) {
            return new Th.a(new Eb.a("Surface closed", (Eb) ((List) this.c).get(list.indexOf(null))));
        }
        return list.isEmpty() ? new Th.a(new IllegalArgumentException("Unable to open capture session without surfaces")) : C0797ug.c(list);
    }

    @Override // defpackage.C0607p5.c
    public Object e(C0607p5.a aVar) {
        Iu iu = (Iu) this.b;
        iu.getClass();
        ((AtomicReference) this.c).set(aVar);
        return "SurfaceRequest-surface-recreation(" + iu.hashCode() + ")";
    }

    @Override // Nh.a
    public void f(Nh nh) {
        C0303gn c0303gn = (C0303gn) this.b;
        c0303gn.getClass();
        ((Nh.a) this.c).f(c0303gn);
    }

    @Override // defpackage.Xs
    public void g(Ss.a aVar) throws IOException {
        F2 f2 = (F2) this.b;
        File fileF = Be.f(f2.b, (Uri) this.c);
        f2.j = fileF;
        Ub ubD = F2.d(fileF);
        f2.f = ubD;
        if (ubD.equals(f2.g)) {
            aVar.a(Integer.valueOf(f2.a()));
        } else {
            aVar.a(3);
        }
    }
}
