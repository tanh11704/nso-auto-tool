package defpackage;

import javax.microedition.location.LocationProviderImpl;

/* JADX INFO: renamed from: ik, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0371ik implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ LocationProviderImpl c;

    public /* synthetic */ RunnableC0371ik(LocationProviderImpl locationProviderImpl, int i) {
        this.b = i;
        this.c = locationProviderImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.lambda$reset$4();
                break;
            case 1:
                this.c.lambda$new$1();
                break;
            default:
                this.c.lambda$getLocation$2();
                break;
        }
    }
}
