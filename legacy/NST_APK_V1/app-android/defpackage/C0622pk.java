package defpackage;

import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: pk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0622pk {
    public static int a = 3;

    public static void a(String str) {
        e(3, f(str));
    }

    public static void b(String str, String str2) {
        String strF = f(str);
        if (e(6, strF)) {
            Log.e(strF, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        String strF = f(str);
        if (e(6, strF)) {
            Log.e(strF, str2, th);
        }
    }

    public static boolean d(String str) {
        return e(3, f(str));
    }

    public static boolean e(int i, String str) {
        return a <= i || Log.isLoggable(str, i);
    }

    public static String f(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static void g(String str, String str2) {
        String strF = f(str);
        if (e(5, strF)) {
            Log.w(strF, str2);
        }
    }

    public static void h(String str, String str2, Throwable th) {
        String strF = f(str);
        if (e(5, strF)) {
            Log.w(strF, str2, th);
        }
    }
}
