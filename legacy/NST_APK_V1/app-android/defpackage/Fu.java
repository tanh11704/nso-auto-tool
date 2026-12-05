package defpackage;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fu implements InterfaceC0725sg<Void> {
    public final /* synthetic */ C0607p5.a b;
    public final /* synthetic */ Xj c;

    public Fu(C0607p5.a aVar, C0607p5.d dVar) {
        this.b = aVar;
        this.c = dVar;
    }

    @Override // defpackage.InterfaceC0725sg
    public final void a(Throwable th) {
        if (th instanceof Iu.b) {
            C0509mf.i(null, this.c.cancel(false));
        } else {
            C0509mf.i(null, this.b.a(null));
        }
    }

    @Override // defpackage.InterfaceC0725sg
    public final void onSuccess(Void r2) {
        C0509mf.i(null, this.b.a(null));
    }
}
