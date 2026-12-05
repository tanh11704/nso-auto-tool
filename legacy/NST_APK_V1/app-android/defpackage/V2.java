package defpackage;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class V2 implements InterfaceC0673r0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ W2 b;
    public final /* synthetic */ G2 c;

    public /* synthetic */ V2(W2 w2, G2 g2, int i) {
        this.a = i;
        this.b = w2;
        this.c = g2;
    }

    @Override // defpackage.InterfaceC0673r0
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.i.g(this.c);
                break;
            default:
                this.b.i.f(this.c);
                break;
        }
    }
}
