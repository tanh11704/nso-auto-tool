package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImageOutputConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Lh extends InterfaceC0771tq {
    public static final S3 f = W9.a.a(C0676r3.class, "camerax.core.imageOutput.targetAspectRatio");
    public static final S3 g;
    public static final S3 h;
    public static final S3 i;
    public static final S3 j;
    public static final S3 k;
    public static final S3 l;
    public static final S3 m;
    public static final S3 n;
    public static final S3 o;

    static {
        Class cls = Integer.TYPE;
        g = W9.a.a(cls, "camerax.core.imageOutput.targetRotation");
        h = W9.a.a(cls, "camerax.core.imageOutput.appTargetRotation");
        i = W9.a.a(cls, "camerax.core.imageOutput.mirrorMode");
        j = W9.a.a(E8.m(), "camerax.core.imageOutput.targetResolution");
        k = W9.a.a(E8.m(), "camerax.core.imageOutput.defaultResolution");
        l = W9.a.a(E8.m(), "camerax.core.imageOutput.maxResolution");
        m = W9.a.a(List.class, "camerax.core.imageOutput.supportedResolutions");
        n = W9.a.a(Uq.class, "camerax.core.imageOutput.resolutionSelector");
        o = W9.a.a(List.class, "camerax.core.imageOutput.customOrderedResolutions");
    }

    ArrayList A();

    Uq B();

    Size D();

    Size H();

    int J();

    int b();

    Size c();

    boolean m();

    List n();

    int o();

    Uq p();

    int u();
}
