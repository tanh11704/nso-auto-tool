package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Xu extends Uu.a implements Uu, C0096av.b {
    public final C0360i8 b;
    public final Handler c;
    public final Executor d;
    public final ScheduledExecutorService e;
    public Uu.a f;
    public C0823v6 g;
    public C0607p5.d h;
    public C0607p5.a<Void> i;
    public C0761tg j;
    public final Object a = new Object();
    public List<Eb> k = null;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    public class a implements InterfaceC0725sg<Void> {
        public a() {
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            Uu uu;
            Xu xu = Xu.this;
            xu.v();
            C0360i8 c0360i8 = xu.b;
            Iterator it = c0360i8.d().iterator();
            while (it.hasNext() && (uu = (Uu) it.next()) != xu) {
                uu.e();
            }
            synchronized (c0360i8.b) {
                c0360i8.e.remove(xu);
            }
        }

        @Override // defpackage.InterfaceC0725sg
        public final /* bridge */ /* synthetic */ void onSuccess(Void r1) {
        }
    }

    public Xu(C0360i8 c0360i8, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.b = c0360i8;
        this.c = handler;
        this.d = executor;
        this.e = scheduledExecutorService;
    }

    @Override // defpackage.Uu
    public final void b() throws CameraAccessException {
        C0509mf.g("Need to call openCaptureSession before using this API.", this.g);
        this.g.a.a.stopRepeating();
    }

    @Override // defpackage.C0096av.b
    public Xj c(ArrayList arrayList) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new Th.a(new CancellationException("Opener is disabled"));
                }
                C0761tg c0761tgB = C0761tg.b(Jb.c(arrayList, this.d, this.e));
                E2 e2 = new E2(this, arrayList);
                Executor executor = this.d;
                c0761tgB.getClass();
                RunnableC0753t8 runnableC0753t8F = C0797ug.f(c0761tgB, e2, executor);
                this.j = runnableC0753t8F;
                return C0797ug.d(runnableC0753t8F);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Uu
    public void close() {
        C0509mf.g("Need to call openCaptureSession before using this API.", this.g);
        C0360i8 c0360i8 = this.b;
        synchronized (c0360i8.b) {
            c0360i8.d.add(this);
        }
        this.g.a.a.close();
        this.d.execute(new I(29, this));
    }

    @Override // defpackage.C0096av.b
    public Xj<Void> d(CameraDevice cameraDevice, C0450ks c0450ks, List<Eb> list) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new Th.a(new CancellationException("Opener is disabled"));
                }
                this.b.e(this);
                C0607p5.d dVarA = C0607p5.a(new Wu(this, list, new U6(cameraDevice, this.c), c0450ks));
                this.h = dVarA;
                a aVar = new a();
                dVarA.a(new C0797ug.b(dVarA, aVar), C0505mb.p());
                return C0797ug.d(this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Uu
    public final void e() {
        v();
    }

    @Override // defpackage.Uu
    public final int f(ArrayList arrayList, C0536n6 c0536n6) {
        C0509mf.g("Need to call openCaptureSession before using this API.", this.g);
        return this.g.a.a(arrayList, this.d, c0536n6);
    }

    @Override // defpackage.Uu
    public Xj<Void> g() {
        return Th.c.c;
    }

    @Override // defpackage.Uu
    public final C0823v6 h() {
        this.g.getClass();
        return this.g;
    }

    @Override // defpackage.Uu
    public final CameraDevice i() {
        this.g.getClass();
        return this.g.a().getDevice();
    }

    @Override // defpackage.Uu
    public int j(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        C0509mf.g("Need to call openCaptureSession before using this API.", this.g);
        return this.g.a.b(captureRequest, this.d, captureCallback);
    }

    @Override // Uu.a
    public final void k(Xu xu) {
        this.f.getClass();
        this.f.k(xu);
    }

    @Override // Uu.a
    public final void l(Xu xu) {
        this.f.getClass();
        this.f.l(xu);
    }

    @Override // Uu.a
    public void m(Uu uu) {
        C0607p5.d dVar;
        synchronized (this.a) {
            try {
                if (this.l) {
                    dVar = null;
                } else {
                    this.l = true;
                    C0509mf.g("Need to call openCaptureSession before using this API.", this.h);
                    dVar = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        v();
        if (dVar != null) {
            dVar.c.a(new Vu(this, uu, 1), C0505mb.p());
        }
    }

    @Override // Uu.a
    public final void n(Uu uu) {
        Uu uu2;
        this.f.getClass();
        v();
        C0360i8 c0360i8 = this.b;
        Iterator it = c0360i8.d().iterator();
        while (it.hasNext() && (uu2 = (Uu) it.next()) != this) {
            uu2.e();
        }
        synchronized (c0360i8.b) {
            c0360i8.e.remove(this);
        }
        this.f.n(uu);
    }

    @Override // Uu.a
    public void o(Xu xu) {
        Uu uu;
        this.f.getClass();
        C0360i8 c0360i8 = this.b;
        synchronized (c0360i8.b) {
            c0360i8.c.add(this);
            c0360i8.e.remove(this);
        }
        Iterator it = c0360i8.d().iterator();
        while (it.hasNext() && (uu = (Uu) it.next()) != this) {
            uu.e();
        }
        this.f.o(xu);
    }

    @Override // Uu.a
    public final void p(Xu xu) {
        this.f.getClass();
        this.f.p(xu);
    }

    @Override // Uu.a
    public final void q(Uu uu) {
        C0607p5.d dVar;
        synchronized (this.a) {
            try {
                if (this.n) {
                    dVar = null;
                } else {
                    this.n = true;
                    C0509mf.g("Need to call openCaptureSession before using this API.", this.h);
                    dVar = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (dVar != null) {
            dVar.c.a(new Vu(this, uu, 0), C0505mb.p());
        }
    }

    @Override // Uu.a
    public final void r(Xu xu, Surface surface) {
        this.f.getClass();
        this.f.r(xu, surface);
    }

    public final void s(CameraCaptureSession cameraCaptureSession) {
        if (this.g == null) {
            this.g = new C0823v6(cameraCaptureSession, this.c);
        }
    }

    @Override // defpackage.C0096av.b
    public boolean stop() {
        boolean z;
        C0761tg c0761tg = null;
        try {
            synchronized (this.a) {
                try {
                    if (!this.m) {
                        C0761tg c0761tg2 = this.j;
                        c0761tg = c0761tg2 != null ? c0761tg2 : null;
                        this.m = true;
                    }
                    z = !u();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c0761tg != null) {
                c0761tg.cancel(true);
            }
            return z;
        } catch (Throwable th2) {
            if (c0761tg != null) {
                c0761tg.cancel(true);
            }
            throw th2;
        }
    }

    public final void t(List<Eb> list) {
        synchronized (this.a) {
            v();
            Jb.b(list);
            this.k = list;
        }
    }

    public final boolean u() {
        boolean z;
        synchronized (this.a) {
            z = this.h != null;
        }
        return z;
    }

    public final void v() {
        synchronized (this.a) {
            try {
                List<Eb> list = this.k;
                if (list != null) {
                    Jb.a(list);
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Uu
    public final Xu a() {
        return this;
    }
}
