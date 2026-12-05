package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;

/* JADX INFO: compiled from: DynamicRangesCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qc {
    public final a a;

    /* JADX INFO: compiled from: DynamicRangesCompat.java */
    public interface a {
        Set<Nc> a(Nc nc);

        DynamicRangeProfiles b();

        Set<Nc> c();
    }

    public Qc(a aVar) {
        this.a = aVar;
    }

    public static Qc a(K6 k6) {
        DynamicRangeProfiles dynamicRangeProfilesB;
        int i = Build.VERSION.SDK_INT;
        Qc qc = null;
        if (i >= 33 && (dynamicRangeProfilesB = C0280g0.b(k6.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
            C0509mf.i("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", i >= 33);
            qc = new Qc(new Rc(dynamicRangeProfilesB));
        }
        return qc == null ? Sc.a : qc;
    }
}
