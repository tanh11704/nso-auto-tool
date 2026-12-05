package defpackage;

import android.content.DialogInterface;
import javax.microedition.shell.ProxyDialog;
import ru.playsoftware.j2meloader.GameBootActivity;
import ru.playsoftware.j2meloader.config.ConfigActivity;
import ru.playsoftware.j2meloader.settings.SettingsFragment;

/* JADX INFO: renamed from: h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0315h implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0315h(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj = this.c;
        switch (this.b) {
            case 0:
                C0351i c0351i = (C0351i) obj;
                c0351i.getClass();
                new C0191di().h0(c0351i.l(), "more");
                break;
            case 1:
                Be.a(((ConfigActivity) obj).f);
                break;
            case 2:
                int i2 = GameBootActivity.c;
                ((GameBootActivity) obj).finish();
                break;
            case 3:
                ProxyDialog.lambda$showScreenPicker$15((int[]) obj, dialogInterface, i);
                break;
            default:
                ((SettingsFragment) obj).g0.a(null);
                break;
        }
    }
}
