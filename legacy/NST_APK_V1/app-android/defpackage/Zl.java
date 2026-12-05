package defpackage;

import javax.microedition.shell.MicroActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Zl implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ MicroActivity c;

    public /* synthetic */ Zl(MicroActivity microActivity, int i) {
        this.b = i;
        this.c = microActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.lambda$startToggleAfterRuntimePerms$21();
                break;
            default:
                this.c.showExitConfirmation();
                break;
        }
    }
}
