package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.preference.e;
import java.util.Iterator;

/* JADX INFO: compiled from: HideStrategy.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public enum Tg {
    /* JADX INFO: Fake field, exist only in values array */
    OFF,
    SOFT,
    STEALTH,
    NINJA;

    public static Tg a(Context context) {
        try {
            return valueOf(e.a(context).getString("pref_hide_strategy", "SOFT"));
        } catch (Exception unused) {
            return SOFT;
        }
    }

    public static void d(Context context, boolean z) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return;
            }
            Iterator it = activityManager.getAppTasks().iterator();
            while (it.hasNext()) {
                try {
                    G8.e(it.next()).setExcludeFromRecents(z);
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static void e(Context context, boolean z) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context.getPackageName(), "ru.playsoftware.j2meloader.LauncherAlias"), z ? 2 : 0, 1);
        } catch (Exception unused) {
        }
    }

    public final void b(Activity activity) {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            activity.moveTaskToBack(true);
            return;
        }
        if (iOrdinal == 2) {
            d(activity, true);
            activity.moveTaskToBack(true);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            if (!(Q4.a ? true : new C0625pn(activity).a())) {
                STEALTH.b(activity);
                return;
            }
            e(activity, true);
            d(activity, true);
            activity.moveTaskToBack(true);
        }
    }

    public final void c(Context context) {
        if (this == NINJA) {
            e(context, false);
        }
        d(context, false);
    }
}
