package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class K5 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ O5 c;
    public final /* synthetic */ List d;

    public /* synthetic */ K5(O5 o5, ArrayList arrayList, int i) {
        this.b = i;
        this.c = o5;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                O5 o5 = this.c;
                List<O5.f> list = this.d;
                o5.getClass();
                ArrayList arrayList = new ArrayList();
                boolean z = false;
                for (O5.f fVar : list) {
                    if (o5.a.d(fVar.d())) {
                        o5.a.a.remove(fVar.d());
                        arrayList.add(fVar.d());
                        if (fVar.e() == C0519mp.class) {
                            z = true;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                o5.r("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
                if (z) {
                    o5.g.h.getClass();
                }
                o5.o();
                if (o5.a.c().isEmpty()) {
                    o5.g.l.f(false);
                } else {
                    o5.K();
                }
                if (!o5.a.b().isEmpty()) {
                    o5.J();
                    o5.C();
                    if (o5.B == 4) {
                        o5.z();
                        return;
                    }
                    return;
                }
                o5.g.i();
                o5.C();
                o5.g.o(false);
                o5.l = o5.x();
                o5.r("Closing camera.");
                int iS = P5.s(o5.B);
                if (iS == 1) {
                    C0509mf.i(null, o5.j == null);
                    o5.D(1);
                    return;
                }
                if (iS != 2) {
                    if (iS == 3 || iS == 4) {
                        o5.D(6);
                        o5.p();
                        return;
                    } else if (iS != 6) {
                        o5.r("close() ignored due to being in state: ".concat(V0.x(o5.B)));
                        return;
                    }
                }
                boolean zA = o5.h.a();
                o5.D(6);
                if (zA) {
                    C0509mf.i(null, o5.w());
                    o5.s();
                    return;
                }
                return;
            default:
                List list2 = this.d;
                O5 o6 = this.c;
                F5 f5 = o6.g;
                try {
                    o6.G((ArrayList) list2);
                    return;
                } finally {
                    f5.i();
                }
        }
    }
}
