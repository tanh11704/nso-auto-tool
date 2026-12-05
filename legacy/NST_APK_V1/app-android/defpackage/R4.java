package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: BubblePrefs.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class R4 {
    public static int a(int i, Context context, String str) {
        Object obj;
        try {
            obj = c(context).getAll().get(str);
        } catch (Exception unused) {
            obj = null;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return i;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused2) {
            return i;
        }
    }

    public static void b(Context context) {
        c(context).edit().putBoolean("pref_bubble_enable", true).apply();
    }

    public static SharedPreferences c(Context context) {
        return context.getApplicationContext().getSharedPreferences(context.getPackageName() + "_preferences", 4);
    }
}
