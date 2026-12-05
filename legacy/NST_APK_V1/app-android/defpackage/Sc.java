package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangesCompatBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Sc implements Qc.a {
    public static final Qc a = new Qc(new Sc());
    public static final Set<Nc> b = Collections.singleton(Nc.d);

    @Override // Qc.a
    public final Set<Nc> a(Nc nc) {
        C0509mf.c("DynamicRange is not supported: " + nc, Nc.d.equals(nc));
        return b;
    }

    @Override // Qc.a
    public final DynamicRangeProfiles b() {
        return null;
    }

    @Override // Qc.a
    public final Set<Nc> c() {
        return b;
    }
}
