package defpackage;

import android.os.Handler;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class J7 implements InterfaceC0561nv<I7> {
    public static final S3 F = W9.a.a(InterfaceC0429k7.a.class, "camerax.core.appConfig.cameraFactoryProvider");
    public static final S3 G = W9.a.a(InterfaceC0215e7.a.class, "camerax.core.appConfig.deviceSurfaceManagerProvider");
    public static final S3 H = W9.a.a(InterfaceC0563nx.c.class, "camerax.core.appConfig.useCaseConfigFactoryProvider");
    public static final S3 I = W9.a.a(Executor.class, "camerax.core.appConfig.cameraExecutor");
    public static final S3 J = W9.a.a(Handler.class, "camerax.core.appConfig.schedulerHandler");
    public static final S3 K = W9.a.a(Integer.TYPE, "camerax.core.appConfig.minimumLoggingLevel");
    public static final S3 L = W9.a.a(C0932y7.class, "camerax.core.appConfig.availableCamerasLimiter");
    public final Zn E;

    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a {
        public final Hm a;

        public a() {
            Object objJ;
            Hm hmL = Hm.L();
            this.a = hmL;
            Object objJ2 = null;
            try {
                objJ = hmL.j(InterfaceC0561nv.r);
            } catch (IllegalArgumentException unused) {
                objJ = null;
            }
            Class cls = (Class) objJ;
            if (cls != null && !cls.equals(I7.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            S3 s3 = InterfaceC0561nv.r;
            Hm hm = this.a;
            hm.O(s3, I7.class);
            try {
                objJ2 = hm.j(InterfaceC0561nv.q);
            } catch (IllegalArgumentException unused2) {
            }
            if (objJ2 == null) {
                hm.O(InterfaceC0561nv.q, I7.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
        }
    }

    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        J7 getCameraXConfig();
    }

    public J7(Zn zn) {
        this.E = zn;
    }

    @Override // defpackage.W9
    public final /* synthetic */ boolean C(W9.a aVar) {
        return V0.a(this, aVar);
    }

    @Override // defpackage.InterfaceC0561nv
    public final /* synthetic */ String E(String str) {
        throw null;
    }

    @Override // defpackage.W9
    public final /* synthetic */ void G(J1 j1) {
        V0.c(this, j1);
    }

    @Override // defpackage.W9
    public final /* synthetic */ W9.b I(W9.a aVar) {
        return V0.e(this, aVar);
    }

    public final C0932y7 K() {
        Object objJ;
        S3 s3 = L;
        Zn zn = this.E;
        zn.getClass();
        try {
            objJ = zn.j(s3);
        } catch (IllegalArgumentException unused) {
            objJ = null;
        }
        return (C0932y7) objJ;
    }

    public final InterfaceC0429k7.a L() {
        Object objJ;
        S3 s3 = F;
        Zn zn = this.E;
        zn.getClass();
        try {
            objJ = zn.j(s3);
        } catch (IllegalArgumentException unused) {
            objJ = null;
        }
        return (InterfaceC0429k7.a) objJ;
    }

    public final InterfaceC0215e7.a M() {
        Object objJ;
        S3 s3 = G;
        Zn zn = this.E;
        zn.getClass();
        try {
            objJ = zn.j(s3);
        } catch (IllegalArgumentException unused) {
            objJ = null;
        }
        return (InterfaceC0215e7.a) objJ;
    }

    public final InterfaceC0563nx.c N() {
        Object objJ;
        S3 s3 = H;
        Zn zn = this.E;
        zn.getClass();
        try {
            objJ = zn.j(s3);
        } catch (IllegalArgumentException unused) {
            objJ = null;
        }
        return (InterfaceC0563nx.c) objJ;
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object a(W9.a aVar, W9.b bVar) {
        return V0.j(this, aVar, bVar);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Set e(W9.a aVar) {
        return V0.f(this, aVar);
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object j(W9.a aVar) {
        return V0.h(this, aVar);
    }

    @Override // defpackage.InterfaceC0561nv
    public final /* synthetic */ String l() {
        throw null;
    }

    @Override // defpackage.W9
    public final /* synthetic */ Object q(W9.a aVar, Object obj) {
        return V0.i(this, aVar, obj);
    }

    @Override // defpackage.InterfaceC0771tq
    public final W9 r() {
        return this.E;
    }

    @Override // defpackage.W9
    public final /* synthetic */ Set w() {
        return V0.g(this);
    }
}
