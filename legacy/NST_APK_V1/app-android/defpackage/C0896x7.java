package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import java.util.List;

/* JADX INFO: renamed from: x7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraSelectionOptimizer.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0896x7 {
    public static String a(C0645q7 c0645q7, Integer num, List<String> list) {
        if (num == null || !list.contains("0") || !list.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) c0645q7.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) c0645q7.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }
}
