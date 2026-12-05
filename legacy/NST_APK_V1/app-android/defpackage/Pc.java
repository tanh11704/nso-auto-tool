package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeResolver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Pc {
    public final K6 a;
    public final Qc b;
    public final boolean c;

    /* JADX INFO: compiled from: DynamicRangeResolver.java */
    public static final class a {
        public static Nc a(K6 k6) {
            Long l = (Long) k6.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l != null) {
                return Oc.b(l.longValue());
            }
            return null;
        }
    }

    public Pc(K6 k6) {
        this.a = k6;
        this.b = Qc.a(k6);
        int[] iArr = (int[]) k6.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 18) {
                    z = true;
                    break;
                }
            }
        }
        this.c = z;
    }

    public static boolean a(Nc nc, Nc nc2) {
        C0509mf.i("Fully specified range is not actually fully specified.", nc2.b());
        int i = nc.a;
        int i2 = nc2.a;
        if (i == 2 && i2 == 1) {
            return false;
        }
        if (i != 2 && i != 0 && i != i2) {
            return false;
        }
        int i3 = nc.b;
        return i3 == 0 || i3 == nc2.b;
    }

    public static boolean b(Nc nc, Nc nc2, HashSet hashSet) {
        if (hashSet.contains(nc2)) {
            return a(nc, nc2);
        }
        nc.toString();
        nc2.toString();
        C0622pk.a("DynamicRangeResolver");
        return false;
    }

    public static Nc c(Nc nc, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (nc.a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Nc nc2 = (Nc) it.next();
            C0509mf.g("Fully specified DynamicRange cannot be null.", nc2);
            C0509mf.i("Fully specified DynamicRange must have fully defined encoding.", nc2.b());
            if (nc2.a != 1 && b(nc, nc2, hashSet)) {
                return nc2;
            }
        }
        return null;
    }

    public static void d(HashSet hashSet, Nc nc, Qc qc) {
        C0509mf.i("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set<Nc> setA = qc.a.a(nc);
        if (setA.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(setA);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + nc + "\nConstraints:\n  " + TextUtils.join("\n  ", setA) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }
}
