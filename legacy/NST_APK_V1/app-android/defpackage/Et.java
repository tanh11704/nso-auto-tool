package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import java.util.HashMap;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Et {
    public final Gt a;
    public final C0340ho b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
    public interface a {
        Size[] a(int i);
    }

    public Et(StreamConfigurationMap streamConfigurationMap, C0340ho c0340ho) {
        new HashMap();
        if (Build.VERSION.SDK_INT >= 23) {
            this.a = new Ft(streamConfigurationMap);
        } else {
            this.a = new Gt(streamConfigurationMap);
        }
        this.b = c0340ho;
    }

    public final Size[] a(int i) {
        Size[] sizeArrA;
        HashMap map = this.d;
        if (map.containsKey(Integer.valueOf(i))) {
            if (((Size[]) map.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        Gt gt = this.a;
        if (Build.VERSION.SDK_INT >= 23) {
            sizeArrA = Gt.a.a(gt.a, i);
        } else {
            gt.getClass();
            sizeArrA = null;
        }
        if (sizeArrA != null && sizeArrA.length > 0) {
            sizeArrA = this.b.a(sizeArrA, i);
        }
        map.put(Integer.valueOf(i), sizeArrA);
        if (sizeArrA != null) {
            return (Size[]) sizeArrA.clone();
        }
        return null;
    }

    public final Size[] b(int i) {
        HashMap map = this.c;
        if (map.containsKey(Integer.valueOf(i))) {
            if (((Size[]) map.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        Size[] sizeArrA = this.a.a(i);
        if (sizeArrA != null && sizeArrA.length != 0) {
            Size[] sizeArrA2 = this.b.a(sizeArrA, i);
            map.put(Integer.valueOf(i), sizeArrA2);
            return (Size[]) sizeArrA2.clone();
        }
        C0622pk.g("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i);
        return sizeArrA;
    }
}
