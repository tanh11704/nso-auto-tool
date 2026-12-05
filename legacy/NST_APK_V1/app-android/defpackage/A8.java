package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class A8 extends Oi implements InterfaceC0969z8 {
    @Override // defpackage.Uf
    public final /* bridge */ /* synthetic */ C0505mb d(Throwable th) {
        n(th);
        return C0505mb.p;
    }

    @Override // defpackage.InterfaceC0969z8
    public final boolean e(Throwable th) {
        Qi qi = this.e;
        if (qi == null) {
            Bi.h("job");
            throw null;
        }
        if (th instanceof CancellationException) {
            return true;
        }
        return qi.h(th);
    }

    @Override // defpackage.H9
    public final void n(Throwable th) {
        if (this.e != null) {
            throw null;
        }
        Bi.h("job");
        throw null;
    }
}
