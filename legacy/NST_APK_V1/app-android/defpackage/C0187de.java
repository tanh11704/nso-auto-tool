package defpackage;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: de, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtraCroppingQuirk.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0187de implements InterfaceC0234eq {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("SM-T580", null);
        map.put("SM-J710MN", new Range(21, 26));
        map.put("SM-A320FL", null);
        map.put("SM-G570M", null);
        map.put("SM-G610F", null);
        map.put("SM-G610M", new Range(21, 26));
    }

    public static Size a(int i) {
        if (!b()) {
            return null;
        }
        int iS = P5.s(i);
        if (iS == 0) {
            return new Size(1920, 1080);
        }
        if (iS == 1) {
            return new Size(1280, 720);
        }
        if (iS != 2) {
            return null;
        }
        return new Size(3264, 1836);
    }

    public static boolean b() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        HashMap map = a;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (!map.containsKey(str.toUpperCase(locale))) {
            return false;
        }
        Range rangeJ = U.j(map.get(str.toUpperCase(locale)));
        if (rangeJ == null) {
            return true;
        }
        return rangeJ.contains(Integer.valueOf(Build.VERSION.SDK_INT));
    }
}
