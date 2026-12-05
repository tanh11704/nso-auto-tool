package defpackage;

import android.app.Application;
import ru.playsoftware.j2meloader.appsdb.AppDatabase;

/* JADX INFO: compiled from: AppListModel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class L2 extends C0639q1 {
    public final W2 e;

    public L2(Application application) {
        super(application);
        this.e = new W2(this);
    }

    @Override // defpackage.Ox
    public final void b() {
        W2 w2 = this.e;
        AppDatabase appDatabase = w2.h;
        if (appDatabase != null) {
            appDatabase.d();
        }
        w2.f.f();
    }
}
