package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.EditText;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.ProxyDialog;
import javax.microedition.shell.SlotSession;
import org.microemu.cldc.socket.proxy.ProxyInfo;
import ru.playsoftware.j2meloader.MainActivity;
import ru.playsoftware.j2meloader.settings.BubbleSettingsFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class W4 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ W4(Object obj, int i, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.d;
        Object obj2 = this.c;
        switch (this.b) {
            case 0:
                Activity activity = (Activity) obj;
                BubbleSettingsFragment bubbleSettingsFragment = (BubbleSettingsFragment) obj2;
                bubbleSettingsFragment.getClass();
                try {
                    bubbleSettingsFragment.g0.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + activity.getPackageName())));
                } catch (Exception unused) {
                    Toast.makeText(activity, 2131820683, 0).show();
                    return;
                }
                break;
            case 1:
                String[] strArr = MainActivity.g;
                MainActivity mainActivity = (MainActivity) obj2;
                mainActivity.getClass();
                mainActivity.i(new File((String) obj));
                break;
            case 2:
                ((MicroActivity) obj2).lambda$showSetLayoutDialog$27((VirtualKeyboard) obj, dialogInterface, i);
                break;
            case 3:
                ((MicroActivity) obj2).lambda$showAddSlotsDialog$5((EditText) obj, dialogInterface, i);
                break;
            case 4:
                ((ProxyDialog) obj2).lambda$showDisconnectQuestion$19((SlotSession) obj, dialogInterface, i);
                break;
            case 5:
                ((ProxyDialog) obj2).lambda$showAssign$14((ArrayList) ((List) obj), dialogInterface, i);
                break;
            case 6:
                ((ProxyDialog) obj2).lambda$confirmDelete$8((ProxyInfo) obj, dialogInterface, i);
                break;
            default:
                ((Fr) obj2).i0((String) obj);
                break;
        }
    }
}
