package defpackage;

import android.util.Range;
import defpackage.AbstractC0455kx;

/* JADX INFO: renamed from: mx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface InterfaceC0527mx<T extends AbstractC0455kx> extends InterfaceC0561nv<T>, InterfaceC0599ox, Fh {
    public static final S3 A;
    public static final S3 B;
    public static final S3 C;
    public static final S3 t = W9.a.a(C0414js.class, "camerax.core.useCase.defaultSessionConfig");
    public static final S3 u = W9.a.a(W7.class, "camerax.core.useCase.defaultCaptureConfig");
    public static final S3 v = W9.a.a(C0414js.d.class, "camerax.core.useCase.sessionConfigUnpacker");
    public static final S3 w = W9.a.a(W7.b.class, "camerax.core.useCase.captureConfigUnpacker");
    public static final S3 x = W9.a.a(Integer.TYPE, "camerax.core.useCase.surfaceOccupancyPriority");
    public static final S3 y = W9.a.a(C0932y7.class, "camerax.core.useCase.cameraSelector");
    public static final S3 z = W9.a.a(C0910xl.w(), "camerax.core.useCase.targetFrameRate");

    /* JADX INFO: renamed from: mx$a */
    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface a<T extends AbstractC0455kx, C extends InterfaceC0527mx<T>, B> extends InterfaceC0073ae<T> {
        C b();
    }

    static {
        Class cls = Boolean.TYPE;
        A = W9.a.a(cls, "camerax.core.useCase.zslDisabled");
        B = W9.a.a(cls, "camerax.core.useCase.highResolutionDisabled");
        C = W9.a.a(InterfaceC0563nx.b.class, "camerax.core.useCase.captureType");
    }

    boolean F();

    InterfaceC0563nx.b d();

    C0932y7 f();

    boolean g();

    W7 k();

    Range s();

    int v();

    C0414js x();

    int y();

    C0414js.d z();
}
