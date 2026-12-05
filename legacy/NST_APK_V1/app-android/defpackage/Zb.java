package defpackage;

import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Zb {
    public static final C0270fq a;

    /* JADX WARN: Code duplicated, block: B:115:0x0240  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148  */
    static {
        boolean zContains;
        boolean zContains2;
        ArrayList arrayList = new ArrayList();
        List<String> list = C0978zh.a;
        String str = Build.MODEL;
        if (list.contains(str) && "Google".equals(Build.MANUFACTURER) && Build.VERSION.SDK_INT >= 26) {
            arrayList.add(new C0978zh());
        }
        if (C0187de.b()) {
            arrayList.add(new C0187de());
        }
        List<String> list2 = C0160cn.a;
        String str2 = Build.BRAND;
        if ("GOOGLE".equalsIgnoreCase(str2) && Build.VERSION.SDK_INT < 23) {
            if (C0160cn.a.contains(str.toUpperCase(Locale.US))) {
                arrayList.add(new C0160cn());
            }
        }
        if (("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) || (("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) || (("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) || Hd.b() || Hd.a()))) {
            arrayList.add(new Hd());
        }
        List<String> list3 = Xa.a;
        Locale locale = Locale.US;
        if (Xa.a.contains(str.toUpperCase(locale))) {
            arrayList.add(new Xa());
        }
        List<String> list4 = C0663qp.a;
        String str3 = Build.MANUFACTURER;
        if ("Google".equals(str3)) {
            if (C0663qp.a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()))) {
                arrayList.add(new C0663qp());
            }
        }
        if ("SAMSUNG".equals(str3.toUpperCase(locale)) && str.toUpperCase(locale).startsWith("SM-A716")) {
            arrayList.add(new Bt());
        }
        C0775tu c0775tu = C0294ge.a;
        String str4 = Build.DEVICE;
        boolean z = false;
        if ("heroqltevzw".equalsIgnoreCase(str4) || "heroqltetmo".equalsIgnoreCase(str4)) {
            arrayList.add(new C0294ge());
        } else {
            if ("samsung".equalsIgnoreCase(str2)) {
                zContains = C0294ge.d.contains(str.toUpperCase(locale));
            } else {
                zContains = false;
            }
            if (zContains) {
                arrayList.add(new C0294ge());
            } else {
                if ("google".equalsIgnoreCase(str2)) {
                    zContains2 = C0294ge.e.contains(str.toUpperCase(locale));
                } else {
                    zContains2 = false;
                }
                if (zContains2) {
                    arrayList.add(new C0294ge());
                }
            }
        }
        if (Ee.a.contains(new Pair(str3.toLowerCase(locale), str.toLowerCase(locale)))) {
            arrayList.add(new Ee());
        }
        if ("Huawei".equalsIgnoreCase(str2) && "mha-l29".equalsIgnoreCase(str)) {
            arrayList.add(new Cq());
        }
        int i = Build.VERSION.SDK_INT;
        if (i <= 23) {
            arrayList.add(new Ev());
        }
        if (i < 23) {
            arrayList.add(new C0324h8());
        }
        List<String> list5 = C0526mw.a;
        if (C0526mw.a.contains(str.toLowerCase(locale))) {
            arrayList.add(new C0526mw());
        }
        if (("samsung".equalsIgnoreCase(str2) && str.toUpperCase(locale).startsWith("SM-F936")) || ("xiaomi".equalsIgnoreCase(str2) && str.toUpperCase(locale).startsWith("MI 8"))) {
            arrayList.add(new zz());
        }
        if ("motorola".equalsIgnoreCase(str2) && "moto e5 play".equalsIgnoreCase(str)) {
            z = true;
        }
        if (z) {
            arrayList.add(new C0258fe());
        }
        List<String> list6 = Ci.a;
        if ("samsung".equalsIgnoreCase(str2) && Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a")) {
            arrayList.add(new Ci());
        } else {
            Locale locale2 = Locale.ROOT;
            if (Ci.a.contains(str.toLowerCase(locale2))) {
                String str5 = Build.ID;
                if (str5.toLowerCase(locale2).startsWith("tp1a") || str5.toLowerCase(locale2).startsWith("td1a")) {
                    arrayList.add(new Ci());
                }
            }
        }
        a = new C0270fq(arrayList);
    }
}
