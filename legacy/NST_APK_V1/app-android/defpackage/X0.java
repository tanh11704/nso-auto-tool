package defpackage;

import android.content.DialogInterface;
import javax.microedition.lcdui.Alert;
import org.acra.dialog.CrashReportDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class X0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ DialogInterface.OnClickListener c;

    public /* synthetic */ X0(int i, DialogInterface.OnClickListener onClickListener) {
        this.b = i;
        this.c = onClickListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnClickListener onClickListener = this.c;
        switch (this.b) {
            case 0:
                ((Alert) onClickListener).lambda$prepareDialog$0(dialogInterface);
                break;
            default:
                int i = CrashReportDialog.j;
                CrashReportDialog crashReportDialog = (CrashReportDialog) onClickListener;
                Bi.e("this$0", crashReportDialog);
                crashReportDialog.finish();
                break;
        }
    }
}
