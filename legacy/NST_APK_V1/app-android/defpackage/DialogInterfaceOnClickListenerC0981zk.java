package defpackage;

import android.content.DialogInterface;
import ru.playsoftware.j2meloader.MainActivity;

/* JADX INFO: renamed from: zk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0981zk implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ MainActivity c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0981zk(MainActivity mainActivity, int i) {
        this.b = i;
        this.c = mainActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MainActivity mainActivity = this.c;
        switch (this.b) {
            case 0:
                String[] strArr = MainActivity.g;
                mainActivity.finish();
                break;
            default:
                mainActivity.c.a(null);
                break;
        }
    }
}
