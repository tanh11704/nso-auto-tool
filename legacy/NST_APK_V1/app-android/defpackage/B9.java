package defpackage;

/* JADX INFO: compiled from: CompletableFromAction.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class B9 extends AbstractC0713s4 {
    public final InterfaceC0673r0 c;

    public B9(InterfaceC0673r0 interfaceC0673r0) {
        this.c = interfaceC0673r0;
    }

    @Override // defpackage.AbstractC0713s4
    public final void l(C9 c9) {
        C0880wr c0880wr = new C0880wr(C0689rg.b);
        c9.onSubscribe(c0880wr);
        try {
            this.c.run();
            if (c0880wr.a()) {
                return;
            }
            c9.a();
        } catch (Throwable th) {
            C0505mb.J(th);
            if (c0880wr.a()) {
                C0916xr.b(th);
            } else {
                c9.onError(th);
            }
        }
    }
}
