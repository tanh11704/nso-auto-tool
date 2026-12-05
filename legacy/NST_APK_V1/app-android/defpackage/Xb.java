package defpackage;

import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: DeviceQuirks.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Xb {
    public static final C0270fq a;

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    static {
        ArrayList arrayList = new ArrayList();
        String str = Build.BRAND;
        if (("HUAWEI".equalsIgnoreCase(str) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
            arrayList.add(new Ah());
        } else {
            String str2 = Build.FINGERPRINT;
            if (!str2.startsWith("generic") && !str2.startsWith("unknown")) {
                String str3 = Build.MODEL;
                if (str3.contains("google_sdk") || str3.contains("Emulator") || str3.contains("Cuttlefish") || str3.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || ((str.startsWith("generic") && Build.DEVICE.startsWith("generic")) || Build.PRODUCT.equals("google_sdk") || Build.HARDWARE.contains("ranchu"))) {
                    if (Build.VERSION.SDK_INT == 21) {
                        arrayList.add(new Ah());
                    }
                }
            } else if (Build.VERSION.SDK_INT == 21) {
                arrayList.add(new Ah());
            }
        }
        arrayList.add(new C0991zu());
        HashSet hashSet = X7.a;
        Locale locale = Locale.US;
        String upperCase = str.toUpperCase(locale);
        String str4 = Build.MODEL;
        if (X7.a.contains(Pair.create(upperCase, str4.toUpperCase(locale)))) {
            arrayList.add(new X7());
        }
        if (C0837vk.a.contains(str4.toUpperCase(locale))) {
            arrayList.add(new C0837vk());
        }
        a = new C0270fq(arrayList);
    }
}
