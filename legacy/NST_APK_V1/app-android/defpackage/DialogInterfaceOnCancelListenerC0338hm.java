package defpackage;

import android.content.DialogInterface;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: renamed from: hm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class DialogInterfaceOnCancelListenerC0338hm implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int b;

    public /* synthetic */ DialogInterfaceOnCancelListenerC0338hm(int i) {
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.b) {
            case 0:
                MicroActivity.lambda$showMidletDialog$10(dialogInterface);
                break;
            default:
                Sn.a = 1;
                break;
        }
    }
}
