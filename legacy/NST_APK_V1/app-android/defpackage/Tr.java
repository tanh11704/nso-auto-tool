package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Tr extends Kd {
    public final Qa c;

    public Tr(int i, int i2, long j) {
        this.c = new Qa(i, i2, j);
    }

    @Override // defpackage.Na
    public final void J(Ma ma, Runnable runnable) {
        Qa qa = this.c;
        AtomicLongFieldUpdater atomicLongFieldUpdater = Qa.i;
        qa.o(runnable, C0740sv.f, false);
    }
}
