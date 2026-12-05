package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class P4 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ P4(Activity activity, int i) {
        this.b = i;
        this.c = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.b) {
            case 0:
                Activity activity = this.c;
                try {
                    try {
                        activity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + activity.getPackageName())), 42820);
                    } catch (Exception unused) {
                        activity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
                        return;
                    }
                } catch (Exception unused2) {
                    return;
                }
                break;
            default:
                boolean z = false;
                if (Build.VERSION.SDK_INT >= 23) {
                    Activity activity2 = this.c;
                    PowerManager powerManager = (PowerManager) activity2.getSystemService("power");
                    if (powerManager != null) {
                        String packageName = activity2.getPackageName();
                        if (!powerManager.isIgnoringBatteryOptimizations(packageName)) {
                            try {
                                try {
                                    Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                                    intent.setData(Uri.parse("package:" + packageName));
                                    activity2.startActivity(intent);
                                } catch (Exception unused3) {
                                    activity2.startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
                                }
                                z = true;
                                break;
                            } catch (Exception unused4) {
                            }
                        }
                    }
                }
                Sn.f = z;
                if (!z) {
                    Sn.a = 1;
                }
                break;
        }
    }
}
