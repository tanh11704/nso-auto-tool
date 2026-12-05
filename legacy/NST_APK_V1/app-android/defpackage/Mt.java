package defpackage;

import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: StreamUseCaseUtil.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mt {
    public static final S3 a = W9.a.a(Long.TYPE, "camera2.streamSpec.streamUseCase");
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap map = new HashMap();
        b = map;
        HashMap map2 = new HashMap();
        c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            InterfaceC0563nx.b bVar = InterfaceC0563nx.b.PREVIEW;
            hashSet.add(bVar);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(bVar);
            hashSet2.add(InterfaceC0563nx.b.IMAGE_ANALYSIS);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            InterfaceC0563nx.b bVar2 = InterfaceC0563nx.b.IMAGE_CAPTURE;
            hashSet3.add(bVar2);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            InterfaceC0563nx.b bVar3 = InterfaceC0563nx.b.VIDEO_CAPTURE;
            hashSet4.add(bVar3);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(bVar);
            hashSet5.add(bVar2);
            hashSet5.add(bVar3);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(bVar);
            hashSet6.add(bVar3);
            map2.put(3L, hashSet6);
        }
    }

    public static C0322h6 a(W9 w9, long j) {
        S3 s3 = a;
        if (w9.C(s3) && ((Long) w9.j(s3)).longValue() == j) {
            return null;
        }
        Hm hmM = Hm.M(w9);
        hmM.O(s3, Long.valueOf(j));
        return new C0322h6(hmM);
    }

    public static boolean b(InterfaceC0563nx.b bVar, long j, List<InterfaceC0563nx.b> list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (bVar != InterfaceC0563nx.b.STREAM_SHARING) {
            HashMap map = b;
            return map.containsKey(Long.valueOf(j)) && ((Set) map.get(Long.valueOf(j))).contains(bVar);
        }
        HashMap map2 = c;
        if (!map2.containsKey(Long.valueOf(j))) {
            return false;
        }
        Set set = (Set) map2.get(Long.valueOf(j));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator<InterfaceC0563nx.b> it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(W9 w9, InterfaceC0563nx.b bVar) {
        if (((Boolean) w9.q(InterfaceC0527mx.A, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        S3 s3 = C0726sh.F;
        if (!w9.C(s3)) {
            return false;
        }
        int iIntValue = ((Integer) w9.j(s3)).intValue();
        int iOrdinal = bVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 3 ? false : false;
        }
        return iIntValue == 2;
    }
}
