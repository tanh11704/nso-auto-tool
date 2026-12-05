package defpackage;

import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ib implements InterfaceC0725sg<List<Surface>> {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ C0607p5.a c;
    public final /* synthetic */ ScheduledFuture d;

    public Ib(boolean z, C0607p5.a aVar, ScheduledFuture scheduledFuture) {
        this.b = z;
        this.c = aVar;
        this.d = scheduledFuture;
    }

    @Override // defpackage.InterfaceC0725sg
    public final void a(Throwable th) {
        this.c.a(Collections.unmodifiableList(Collections.emptyList()));
        this.d.cancel(true);
    }

    @Override // defpackage.InterfaceC0725sg
    public final void onSuccess(List<Surface> list) {
        ArrayList arrayList = new ArrayList(list);
        if (this.b) {
            arrayList.removeAll(Collections.singleton(null));
        }
        this.c.a(arrayList);
        this.d.cancel(true);
    }
}
