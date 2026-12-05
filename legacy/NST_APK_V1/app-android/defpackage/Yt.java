package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Yt {
    public static C0775tu a(int i, int i2, C0775tu c0775tu, ArrayList arrayList, C0775tu c0775tu2) {
        c0775tu.a(AbstractC0811uu.a(i, i2));
        arrayList.add(c0775tu2);
        return new C0775tu();
    }

    public static C0775tu b(ArrayList arrayList, C0775tu c0775tu) {
        arrayList.add(c0775tu);
        return new C0775tu();
    }

    public static String c(int i, String str) {
        return str + i;
    }

    public static String d(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static /* synthetic */ String e(int i) {
        if (i == 1) {
            return "LIGHT";
        }
        if (i == 2) {
            return "WIFI";
        }
        if (i == 3) {
            return "STRONG";
        }
        throw null;
    }

    public static /* synthetic */ int f(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("LIGHT")) {
            return 1;
        }
        if (str.equals("WIFI")) {
            return 2;
        }
        if (str.equals("STRONG")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant ru.playsoftware.j2meloader.keepalive.TreoMode.".concat(str));
    }
}
