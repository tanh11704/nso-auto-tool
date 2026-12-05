package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: nn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationCompatJellybean.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0553nn {
    public static final Object a = new Object();
    public static Field b;
    public static boolean c;

    public static SparseArray a(ArrayList arrayList) {
        int size = arrayList.size();
        SparseArray sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = (Bundle) arrayList.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle[] b(Aq[] aqArr) {
        if (aqArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[aqArr.length];
        for (int i = 0; i < aqArr.length; i++) {
            Aq aq = aqArr[i];
            Bundle bundle = new Bundle();
            aq.getClass();
            bundle.putString("resultKey", null);
            bundle.putCharSequence("label", null);
            bundle.putCharSequenceArray("choices", null);
            bundle.putBoolean("allowFreeFormInput", false);
            bundle.putBundle("extras", null);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }
}
