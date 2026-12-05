package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.preference.e;

/* JADX INFO: compiled from: AutoStop.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class I3 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static S1 b;

    public static void a(Context context) {
        long j;
        S1 s1 = b;
        Handler handler = a;
        if (s1 != null) {
            handler.removeCallbacks(s1);
            b = null;
        }
        SharedPreferences sharedPreferencesA = e.a(context.getApplicationContext());
        if (sharedPreferencesA.getBoolean("pref_auto_stop_enabled", false)) {
            j = ((((long) sharedPreferencesA.getInt("pref_auto_stop_hours", 0)) * 60) + ((long) sharedPreferencesA.getInt("pref_auto_stop_minutes", 0))) * 60000;
        } else {
            j = 0;
        }
        if (j <= 0) {
            return;
        }
        S1 s2 = new S1(context.getApplicationContext(), 1);
        b = s2;
        handler.postDelayed(s2, j);
    }
}
