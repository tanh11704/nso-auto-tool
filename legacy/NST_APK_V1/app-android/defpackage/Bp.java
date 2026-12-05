package defpackage;

/* JADX INFO: compiled from: ProcessCameraProvider.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Bp implements InterfaceC0725sg<Void> {
    public final /* synthetic */ C0607p5.a b;
    public final /* synthetic */ I7 c;

    public Bp(C0607p5.a aVar, I7 i7) {
        this.b = aVar;
        this.c = i7;
    }

    @Override // defpackage.InterfaceC0725sg
    public final void a(Throwable th) {
        this.b.b(th);
    }

    @Override // defpackage.InterfaceC0725sg
    public final void onSuccess(Void r2) {
        this.b.a(this.c);
    }
}
