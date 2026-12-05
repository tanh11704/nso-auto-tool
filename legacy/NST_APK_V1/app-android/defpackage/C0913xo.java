package defpackage;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.os.PowerManager;
import androidx.appcompat.app.d;

/* JADX INFO: renamed from: xo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PermGate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0913xo {
    public static void a(Activity activity, Runnable runnable) {
        PowerManager powerManager;
        if (Build.VERSION.SDK_INT >= 23 && (powerManager = (PowerManager) activity.getSystemService("power")) != null) {
            String packageName = activity.getPackageName();
            if (!powerManager.isIgnoringBatteryOptimizations(packageName)) {
                d.a aVar = new d.a(activity);
                aVar.h(2131821053);
                aVar.c(2131821052);
                aVar.f(R.string.ok, new DialogInterfaceOnClickListenerC0105b3(packageName, 7, activity));
                aVar.d(R.string.cancel, null);
                aVar.j();
            }
        }
        try {
            runnable.run();
        } catch (Exception unused) {
        }
    }

    public static boolean b(Activity activity) {
        return Build.VERSION.SDK_INT >= 33 && Da.a(activity, "android.permission.POST_NOTIFICATIONS") != 0;
    }

    public static void c(Activity activity) {
        if (b(activity)) {
            A0.f(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 42819);
        }
    }
}
