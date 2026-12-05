package defpackage;

import android.content.DialogInterface;
import javax.microedition.shell.MicroActivity;
import ru.playsoftware.j2meloader.settings.KeyMapperActivity;

/* JADX INFO: renamed from: g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0279g implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0279g(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                C0351i c0351i = (C0351i) this.c;
                c0351i.getClass();
                new C0944yj().h0(c0351i.l(), "licenses");
                break;
            case 1:
                KeyMapperActivity.h((KeyMapperActivity) this.c);
                break;
            case 2:
                ((MicroActivity) this.c).lambda$showExitConfirmation$13(dialogInterface, i);
                break;
            default:
                ((Runnable) this.c).run();
                break;
        }
    }
}
