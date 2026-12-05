package defpackage;

import android.content.DialogInterface;
import javax.microedition.shell.ProxyDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Vp implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ ProxyDialog c;

    public /* synthetic */ Vp(ProxyDialog proxyDialog, int i) {
        this.b = i;
        this.c = proxyDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                this.c.lambda$showScreenPicker$18(dialogInterface, i);
                break;
            case 1:
                this.c.lambda$showDisconnectQuestion$20(dialogInterface, i);
                break;
            case 2:
                this.c.lambda$showImport$4(dialogInterface, i);
                break;
            case 3:
                this.c.lambda$confirmDelete$7(dialogInterface, i);
                break;
            default:
                this.c.lambda$showProxyList$2(dialogInterface, i);
                break;
        }
    }
}
