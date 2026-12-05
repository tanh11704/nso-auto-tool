package defpackage;

import android.view.Surface;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Hu implements InterfaceC0725sg<Surface> {
    public final /* synthetic */ Xj b;
    public final /* synthetic */ C0607p5.a c;
    public final /* synthetic */ String d;

    public Hu(Xj xj, C0607p5.a aVar, String str) {
        this.b = xj;
        this.c = aVar;
        this.d = str;
    }

    @Override // defpackage.InterfaceC0725sg
    public final void a(Throwable th) {
        boolean z = th instanceof CancellationException;
        C0607p5.a aVar = this.c;
        if (z) {
            C0509mf.i(null, aVar.b(new Iu.b(Yt.d(new StringBuilder(), this.d, " cancelled."), th)));
        } else {
            aVar.a(null);
        }
    }

    @Override // defpackage.InterfaceC0725sg
    public final void onSuccess(Surface surface) {
        C0797ug.e(true, this.b, this.c, C0505mb.p());
    }
}
