package defpackage;

import android.content.DialogInterface;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: renamed from: ba, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0112ba implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ ConfigActivity c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0112ba(ConfigActivity configActivity, int i) {
        this.b = i;
        this.c = configActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ConfigActivity configActivity = this.c;
        switch (this.b) {
            case 0:
                int[] iArr = configActivity.c.get(i);
                configActivity.p.l.setText(Integer.toString(iArr[0]));
                configActivity.p.k.setText(Integer.toString(iArr[1]));
                configActivity.p.j.setText(Integer.toString(iArr[2]));
                break;
            default:
                int i2 = ConfigActivity.q;
                configActivity.finish();
                break;
        }
    }
}
