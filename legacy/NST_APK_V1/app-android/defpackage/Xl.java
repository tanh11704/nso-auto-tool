package defpackage;

import android.content.DialogInterface;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Xl implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ MicroActivity c;

    public /* synthetic */ Xl(MicroActivity microActivity, int i) {
        this.b = i;
        this.c = microActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                this.c.lambda$showSaveVkAlert$26(dialogInterface, i);
                break;
            default:
                this.c.lambda$showLimitFpsDialog$29(dialogInterface, i);
                break;
        }
    }
}
