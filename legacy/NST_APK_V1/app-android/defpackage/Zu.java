package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: SynchronizedCaptureSessionImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Zu extends Xu {
    public final Object o;
    public List<Eb> p;
    public C0761tg q;
    public final C0581of r;
    public final Fy s;
    public final C0545nf t;

    public Zu(C0270fq c0270fq, C0270fq c0270fq2, C0360i8 c0360i8, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c0360i8, executor, scheduledExecutorService, handler);
        this.o = new Object();
        this.r = new C0581of(c0270fq, c0270fq2);
        this.s = new Fy(c0270fq);
        this.t = new C0545nf(c0270fq2);
    }

    public static /* synthetic */ void w(Zu zu) {
        zu.y("Session call super.close()");
        super.close();
    }

    @Override // defpackage.Xu, defpackage.C0096av.b
    public final Xj c(ArrayList arrayList) {
        Xj xjC;
        synchronized (this.o) {
            this.p = arrayList;
            xjC = super.c(arrayList);
        }
        return xjC;
    }

    @Override // defpackage.Xu, defpackage.Uu
    public final void close() {
        y("Session call close()");
        Fy fy = this.s;
        synchronized (fy.b) {
            try {
                if (fy.a && !fy.e) {
                    fy.c.cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0797ug.d(this.s.c).a(new V4(22, this), this.d);
    }

    @Override // defpackage.Xu, defpackage.C0096av.b
    public final Xj<Void> d(CameraDevice cameraDevice, C0450ks c0450ks, List<Eb> list) {
        Xj<Void> xjD;
        synchronized (this.o) {
            Fy fy = this.s;
            ArrayList arrayListB = this.b.b();
            S2 s2 = new S2(26, this);
            fy.getClass();
            C0761tg c0761tgA = Fy.a(cameraDevice, c0450ks, list, arrayListB, s2);
            this.q = c0761tgA;
            xjD = C0797ug.d(c0761tgA);
        }
        return xjD;
    }

    @Override // defpackage.Xu, defpackage.Uu
    public final Xj<Void> g() {
        return C0797ug.d(this.s.c);
    }

    @Override // defpackage.Xu, defpackage.Uu
    public final int j(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        int iJ;
        Fy fy = this.s;
        synchronized (fy.b) {
            try {
                if (fy.a) {
                    T5 t5 = new T5(Arrays.asList(fy.f, captureCallback));
                    fy.e = true;
                    captureCallback = t5;
                }
                iJ = super.j(captureRequest, captureCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iJ;
    }

    @Override // defpackage.Xu, Uu.a
    public final void m(Uu uu) {
        synchronized (this.o) {
            this.r.a((ArrayList) this.p);
        }
        y("onClosed()");
        super.m(uu);
    }

    @Override // defpackage.Xu, Uu.a
    public final void o(Xu xu) {
        Uu uu;
        Uu uu2;
        y("Session onConfigured()");
        C0360i8 c0360i8 = this.b;
        ArrayList arrayListC = c0360i8.c();
        ArrayList arrayListA = c0360i8.a();
        C0545nf c0545nf = this.t;
        if (c0545nf.a != null) {
            LinkedHashSet<Uu> linkedHashSet = new LinkedHashSet();
            Iterator it = arrayListC.iterator();
            while (it.hasNext() && (uu2 = (Uu) it.next()) != xu) {
                linkedHashSet.add(uu2);
            }
            for (Uu uu3 : linkedHashSet) {
                uu3.a().n(uu3);
            }
        }
        super.o(xu);
        if (c0545nf.a != null) {
            LinkedHashSet<Uu> linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = arrayListA.iterator();
            while (it2.hasNext() && (uu = (Uu) it2.next()) != xu) {
                linkedHashSet2.add(uu);
            }
            for (Uu uu4 : linkedHashSet2) {
                uu4.a().m(uu4);
            }
        }
    }

    @Override // defpackage.Xu, defpackage.C0096av.b
    public final boolean stop() {
        boolean zStop;
        synchronized (this.o) {
            try {
                if (u()) {
                    this.r.a((ArrayList) this.p);
                } else {
                    C0761tg c0761tg = this.q;
                    if (c0761tg != null) {
                        c0761tg.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }

    public final void y(String str) {
        C0622pk.a("SyncCaptureSessionImpl");
    }
}
