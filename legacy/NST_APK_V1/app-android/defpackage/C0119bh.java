package defpackage;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: renamed from: bh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ICUCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0119bh {
    public static final Method a;
    public static final Method b;

    /* JADX INFO: renamed from: bh$a */
    /* JADX INFO: compiled from: ICUCompat.java */
    public static class a {
        public static String a(Locale locale) {
            return locale.getScript();
        }
    }

    /* JADX INFO: renamed from: bh$b */
    /* JADX INFO: compiled from: ICUCompat.java */
    public static class b {
        public static ULocale a(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        public static ULocale b(Locale locale) {
            return ULocale.forLocale(locale);
        }

        public static String c(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i < 24) {
                try {
                    b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                    return;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }
            return;
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            a = cls.getMethod("getScript", String.class);
            b = cls.getMethod("addLikelySubtags", String.class);
        } catch (Exception e2) {
            a = null;
            b = null;
            Log.w("ICUCompat", e2);
        }
    }

    public static String a(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return b.c(b.a(b.b(locale)));
        }
        Method method = b;
        if (i >= 21) {
            try {
                return a.a((Locale) method.invoke(null, locale));
            } catch (IllegalAccessException e) {
                Log.w("ICUCompat", e);
                return a.a(locale);
            } catch (InvocationTargetException e2) {
                Log.w("ICUCompat", e2);
                return a.a(locale);
            }
        }
        String string = locale.toString();
        if (method != null) {
            try {
                string = (String) method.invoke(null, string);
            } catch (IllegalAccessException e3) {
                Log.w("ICUCompat", e3);
            } catch (InvocationTargetException e4) {
                Log.w("ICUCompat", e4);
            }
        }
        if (string == null) {
            return null;
        }
        try {
            Method method2 = a;
            if (method2 != null) {
                return (String) method2.invoke(null, string);
            }
            return null;
        } catch (IllegalAccessException e5) {
            Log.w("ICUCompat", e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.w("ICUCompat", e6);
            return null;
        }
    }
}
