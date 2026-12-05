package defpackage;

/* JADX INFO: compiled from: Camera2CapturePipeline.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Z5 extends AbstractC0572o6 {
    public final /* synthetic */ C0607p5.a a;

    public Z5(C0607p5.a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.AbstractC0572o6
    public final void a() {
        this.a.b(new C0798uh("Capture request is cancelled because camera is closed", null));
    }

    @Override // defpackage.AbstractC0572o6
    public final void b(InterfaceC0751t6 interfaceC0751t6) {
        this.a.a(null);
    }

    @Override // defpackage.AbstractC0572o6
    public final void c(C0505mb c0505mb) {
        this.a.b(new C0798uh("Capture request failed with reason ".concat("ERROR"), null));
    }
}
