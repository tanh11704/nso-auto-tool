package defpackage;

import android.content.DialogInterface;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatCheckBox;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.MicroLoader;
import javax.microedition.shell.SlotSession;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Wl implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ Wl(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                ((MicroActivity) this.c).lambda$showHideButtonDialog$24((boolean[]) this.d, (boolean[]) this.e, (VirtualKeyboard) this.f, dialogInterface, i);
                break;
            case 1:
                ((MicroActivity) this.c).lambda$showAutoStopDialog$22((EditText) this.d, (EditText) this.e, (AppCompatCheckBox) this.f, dialogInterface, i);
                break;
            default:
                MicroActivity.lambda$showMidletDialog$9((String[]) this.c, (String[]) this.d, (SlotSession) this.e, (MicroLoader) this.f, dialogInterface, i);
                break;
        }
    }
}
