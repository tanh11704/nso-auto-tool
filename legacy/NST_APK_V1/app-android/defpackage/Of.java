package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Of extends AbstractC0657qj implements Sf<Mf.b> {
    public final /* synthetic */ Mf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Of(Mf mf) {
        super(0);
        this.b = mf;
    }

    @Override // defpackage.Sf
    public final Mf.b c() {
        int i = Build.VERSION.SDK_INT;
        Mf mf = this.b;
        if (i >= 23) {
            String str = mf.c;
        }
        Mf.b bVar = new Mf.b(mf.b, mf.c, new Mf.a(), mf.d);
        if (i >= 16) {
            C0897x8.e(bVar, mf.f);
        }
        return bVar;
    }
}
