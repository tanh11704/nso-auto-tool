package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import org.acra.scheduler.SenderSchedulerFactory;

/* JADX INFO: compiled from: SchedulerStarter.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Vr implements InterfaceC0725sg {
    public final /* synthetic */ int b;
    public final Object c;
    public final Object d;

    public /* synthetic */ Vr(Object obj, int i, Object obj2) {
        this.b = i;
        this.d = obj;
        this.c = obj2;
    }

    @Override // defpackage.InterfaceC0725sg
    public void a(Throwable th) {
        switch (this.b) {
            case 1:
                Pv.a();
                Qs qs = (Qs) this.d;
                if (((Hp) this.c) == qs.a) {
                    qs.a = null;
                }
                break;
            default:
                if (!((Sq) ((InterfaceC0417jv) ((V1) this.c).c)).g) {
                    boolean z = th instanceof C0798uh;
                    C0489lv c0489lv = (C0489lv) this.d;
                    if (z) {
                        Mh mh = c0489lv.c;
                        mh.getClass();
                        Pv.a();
                        mh.f.i.accept((C0798uh) th);
                    } else {
                        Mh mh2 = c0489lv.c;
                        C0798uh c0798uh = new C0798uh("Failed to submit capture request", th);
                        mh2.getClass();
                        Pv.a();
                        mh2.f.i.accept(c0798uh);
                    }
                    ((C0690rh.a) c0489lv.b).a();
                    break;
                }
                break;
        }
    }

    public void b(File file) {
        if (file != null) {
            C0101b c0101b = C0101b.a;
            File dir = ((Context) ((C0646q8) this.c).c).getDir("ACRA-approved", 0);
            Bi.d("context.getDir(APPROVED_…ME, Context.MODE_PRIVATE)", dir);
            File file2 = new File(dir, file.getName());
            if (!file.renameTo(file2)) {
                C0101b.c.y(C0101b.b, "Could not rename approved report from " + file + " to " + file2);
            }
        }
        C0101b c0101b2 = C0101b.a;
        ((Yr) this.d).a();
    }

    @Override // defpackage.InterfaceC0725sg
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 1:
                break;
            default:
                ((C0690rh.a) ((C0489lv) this.d).b).a();
                break;
        }
    }

    public Vr(Context context, Ja ja) {
        this.b = 0;
        Bi.e("context", context);
        this.c = new C0646q8(context);
        ArrayList arrayListJ = ja.z.j(ja, SenderSchedulerFactory.class);
        if (arrayListJ.isEmpty()) {
            this.d = new C0936yb(context, ja);
            return;
        }
        Yr yrCreate = ((SenderSchedulerFactory) arrayListJ.get(0)).create(context, ja);
        this.d = yrCreate;
        if (arrayListJ.size() > 1) {
            C0101b.c.y(C0101b.b, "More than one SenderScheduler found. Will use only ".concat(yrCreate.getClass().getSimpleName()));
        }
    }
}
