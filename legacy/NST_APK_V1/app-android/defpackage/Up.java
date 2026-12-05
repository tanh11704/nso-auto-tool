package defpackage;

import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Spinner;
import java.util.List;
import javax.microedition.shell.ProxyDialog;
import javax.microedition.shell.SlotSession;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Up implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ ProxyDialog c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ Up(ProxyDialog proxyDialog, Object obj, Object obj2, int i) {
        this.b = i;
        this.c = proxyDialog;
        this.d = obj;
        this.e = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                this.c.lambda$showScreenPicker$17((SlotSession) this.d, (List) this.e, dialogInterface, i);
                break;
            case 1:
                this.c.lambda$showAdvancedProxyPicker$21((SlotSession) this.d, (List) this.e, dialogInterface, i);
                break;
            default:
                this.c.lambda$showImport$3((Spinner) this.d, (EditText) this.e, dialogInterface, i);
                break;
        }
    }
}
