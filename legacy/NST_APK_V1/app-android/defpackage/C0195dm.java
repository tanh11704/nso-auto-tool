package defpackage;

import android.view.View;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: renamed from: dm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0195dm implements Fw.a, Hn {
    public final /* synthetic */ int b;
    public final /* synthetic */ MicroActivity c;

    public /* synthetic */ C0195dm(MicroActivity microActivity, int i) {
        this.b = i;
        this.c = microActivity;
    }

    @Override // Fw.a
    public void a(boolean z) {
        switch (this.b) {
            case 0:
                this.c.lambda$startToggleAfterRuntimePerms$20(z);
                break;
            default:
                this.c.lambda$autoStartStickyTreo$1(z);
                break;
        }
    }

    @Override // defpackage.Hn
    public Ty b(View view, Ty ty) {
        return this.c.lambda$onCreate$0(view, ty);
    }
}
