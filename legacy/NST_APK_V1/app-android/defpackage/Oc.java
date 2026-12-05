package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangeConversions.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Oc {
    public static final HashMap a;
    public static final HashMap b;

    static {
        Nc nc;
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        Nc nc2 = Nc.d;
        map.put(1L, nc2);
        map2.put(nc2, Collections.singletonList(1L));
        map.put(2L, Nc.e);
        map2.put((Nc) map.get(2L), Collections.singletonList(2L));
        Nc nc3 = Nc.f;
        map.put(4L, nc3);
        map2.put(nc3, Collections.singletonList(4L));
        Nc nc4 = Nc.g;
        map.put(8L, nc4);
        map2.put(nc4, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            nc = Nc.h;
            if (!zHasNext) {
                break;
            } else {
                a.put((Long) it.next(), nc);
            }
        }
        b.put(nc, listAsList);
        List listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            Nc nc5 = Nc.i;
            if (!zHasNext2) {
                b.put(nc5, listAsList2);
                return;
            }
            a.put((Long) it2.next(), nc5);
        }
    }

    public static Long a(Nc nc, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(nc);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l : list) {
            if (supportedProfiles.contains(l)) {
                return l;
            }
        }
        return null;
    }

    public static Nc b(long j) {
        return (Nc) a.get(Long.valueOf(j));
    }
}
