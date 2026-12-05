package defpackage;

/* JADX INFO: renamed from: vg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0833vg implements InterfaceC0725sg<Object> {
    public final /* synthetic */ C0607p5.a b;
    public final /* synthetic */ InterfaceC0654qg c;

    public C0833vg(C0607p5.a aVar) {
        C0797ug.a aVar2 = C0797ug.a;
        this.b = aVar;
        this.c = aVar2;
    }

    @Override // defpackage.InterfaceC0725sg
    public final void a(Throwable th) {
        this.b.b(th);
    }

    @Override // defpackage.InterfaceC0725sg
    public final void onSuccess(Object obj) {
        C0607p5.a aVar = this.b;
        try {
            aVar.a(this.c.mo0apply(obj));
        } catch (Throwable th) {
            aVar.b(th);
        }
    }
}
