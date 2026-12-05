package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class Kh {
    public static final /* synthetic */ int a = 0;

    static {
        S3 s3 = Lh.f;
    }

    public static int a(Lh lh) {
        return ((Integer) lh.q(Lh.h, -1)).intValue();
    }

    public static ArrayList b(Lh lh) {
        List list = (List) lh.q(Lh.o, null);
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    public static int c(Lh lh) {
        return ((Integer) lh.q(Lh.i, 0)).intValue();
    }

    public static int d(Lh lh) {
        return ((Integer) lh.q(Lh.g, 0)).intValue();
    }

    public static void e(Lh lh) {
        boolean zM = lh.m();
        boolean z = lh.c() != null;
        if (zM && z) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (lh.B() != null) {
            if (zM || z) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }
}
