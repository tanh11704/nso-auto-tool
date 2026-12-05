package defpackage;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.preference.e;

/* JADX INFO: compiled from: OnboardingFlow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Sn {
    public static int a = 1;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;

    public static void a(Activity activity) {
        PowerManager powerManager;
        boolean z = false;
        if (a == 2) {
            SharedPreferences sharedPreferencesA = e.a(activity.getApplicationContext());
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && !Environment.isExternalStorageManager() && !sharedPreferencesA.getBoolean("pref_storage_cascade_asked", false)) {
                sharedPreferencesA.edit().putBoolean("pref_storage_cascade_asked", true).apply();
                if (i >= 30) {
                    try {
                        try {
                            activity.startActivityForResult(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + activity.getPackageName())), 42821);
                        } catch (Exception unused) {
                            activity.startActivityForResult(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"), 42821);
                        }
                        e = true;
                        return;
                    } catch (Exception unused2) {
                    }
                }
            }
            a = 3;
        }
        if (a != 3) {
            a = 1;
            return;
        }
        if (!c && !d) {
            if (Build.VERSION.SDK_INT >= 23 && (powerManager = (PowerManager) activity.getSystemService("power")) != null) {
                z = !powerManager.isIgnoringBatteryOptimizations(activity.getPackageName());
            }
            if (z) {
                c = true;
                d = true;
                d.a aVar = new d.a(activity);
                aVar.h(2131821053);
                aVar.c(2131821052);
                aVar.f(R.string.ok, new P4(activity, 1));
                aVar.d(R.string.cancel, new DialogInterface.OnClickListener() { // from class: Qn
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        Sn.a = 1;
                    }
                });
                DialogInterfaceOnCancelListenerC0338hm dialogInterfaceOnCancelListenerC0338hm = new DialogInterfaceOnCancelListenerC0338hm(1);
                AlertController.b bVar = aVar.a;
                bVar.o = dialogInterfaceOnCancelListenerC0338hm;
                bVar.p = new DialogInterface.OnDismissListener() { // from class: Rn
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        Sn.d = false;
                    }
                };
                aVar.j();
                return;
            }
        }
        a = 1;
    }

    public static void b(Activity activity) {
        PowerManager powerManager;
        if (b || d || e || f || a != 1) {
            return;
        }
        boolean z = false;
        c = false;
        SharedPreferences sharedPreferencesA = e.a(activity.getApplicationContext());
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || Environment.isExternalStorageManager() || sharedPreferencesA.getBoolean("pref_storage_cascade_asked", false)) {
            if (i >= 23 && (powerManager = (PowerManager) activity.getSystemService("power")) != null) {
                z = !powerManager.isIgnoringBatteryOptimizations(activity.getPackageName());
            }
            if (!z) {
                a = 1;
                return;
            }
            a = 3;
        } else {
            a = 2;
        }
        b = true;
    }

    public static void c(Activity activity) {
        if (b) {
            b = false;
            a(activity);
        } else {
            if (d || e || a == 1) {
                return;
            }
            a(activity);
        }
    }
}
