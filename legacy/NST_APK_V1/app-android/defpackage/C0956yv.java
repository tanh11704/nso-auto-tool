package defpackage;

import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: renamed from: yv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextUtilsCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0956yv {
    public static final Locale a = new Locale("", "");

    /* JADX INFO: renamed from: yv$a */
    /* JADX INFO: compiled from: TextUtilsCompat.java */
    public static class a {
        public static int a(Locale locale) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
    }

    public static int a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            return a.a(locale);
        }
        if (locale != null && !locale.equals(a)) {
            String strA = C0119bh.a(locale);
            if (strA == null) {
                byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
                return (directionality == 1 || directionality == 2) ? 1 : 0;
            }
            if (strA.equalsIgnoreCase("Arab") || strA.equalsIgnoreCase("Hebr")) {
                return 1;
            }
        }
        return 0;
    }
}
