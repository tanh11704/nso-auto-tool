package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangesCompatApi33Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rc implements Qc.a {
    public final DynamicRangeProfiles a;

    public Rc(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static Set<Nc> d(Set<Long> set) {
        if (set.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<Long> it = set.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            Nc ncB = Oc.b(jLongValue);
            C0509mf.g("Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue, ncB);
            hashSet.add(ncB);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // Qc.a
    public final Set<Nc> a(Nc nc) {
        Long lA = Oc.a(nc, this.a);
        C0509mf.c("DynamicRange is not supported: " + nc, lA != null);
        return d(this.a.getProfileCaptureRequestConstraints(lA.longValue()));
    }

    @Override // Qc.a
    public final DynamicRangeProfiles b() {
        return this.a;
    }

    @Override // Qc.a
    public final Set<Nc> c() {
        return d(this.a.getSupportedProfiles());
    }
}
