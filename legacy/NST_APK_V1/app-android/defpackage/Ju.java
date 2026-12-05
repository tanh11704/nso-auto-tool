package defpackage;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ju implements InterfaceC0725sg<Void> {
    public final /* synthetic */ Runnable b;

    public Ju(I i) {
        this.b = i;
    }

    @Override // defpackage.InterfaceC0725sg
    public final void onSuccess(Void r1) {
        this.b.run();
    }

    @Override // defpackage.InterfaceC0725sg
    public final void a(Throwable th) {
    }
}
