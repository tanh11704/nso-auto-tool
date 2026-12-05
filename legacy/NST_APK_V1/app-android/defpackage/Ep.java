package defpackage;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: ProcessingCaptureSession.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ep implements InterfaceC0288g8 {
    public static final ArrayList m = new ArrayList();
    public static int n = 0;
    public final InterfaceC0486ls a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final C0216e8 d;
    public C0414js f;
    public C0414js g;
    public final int l;
    public List<Eb> e = new ArrayList();
    public volatile List<W7> i = null;
    public C0145c8 j = new C0145c8(Zn.K(Hm.L()));
    public C0145c8 k = new C0145c8(Zn.K(Hm.L()));
    public int h = 1;

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    public class a implements InterfaceC0725sg<Void> {
        public a() {
        }

        @Override // defpackage.InterfaceC0725sg
        public final void a(Throwable th) {
            C0622pk.c("ProcessingCaptureSession", "open session failed ", th);
            Ep ep = Ep.this;
            ep.close();
            ep.a();
        }

        @Override // defpackage.InterfaceC0725sg
        public final /* bridge */ /* synthetic */ void onSuccess(Void r1) {
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    public static class b {
    }

    public Ep(InterfaceC0486ls interfaceC0486ls, S5 s5, Qc qc, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.l = 0;
        this.d = new C0216e8(qc);
        this.a = interfaceC0486ls;
        this.b = executor;
        this.c = scheduledExecutorService;
        int i = n;
        n = i + 1;
        this.l = i;
        C0622pk.a("ProcessingCaptureSession");
    }

    public static Xj i(Ep ep, C0414js c0414js, CameraDevice cameraDevice, C0096av c0096av, List list) {
        Executor executor;
        int i = ep.l;
        C0622pk.a("ProcessingCaptureSession");
        if (ep.h == 5) {
            return new Th.a(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        if (list.contains(null)) {
            return new Th.a(new Eb.a("Surface closed", c0414js.b().get(list.indexOf(null))));
        }
        boolean z = false;
        for (int i2 = 0; i2 < c0414js.b().size(); i2++) {
            Eb eb = c0414js.b().get(i2);
            Class<?> cls = eb.h;
            int i3 = eb.g;
            if (cls == C0519mp.class || (cls != null && cls.equals(C0519mp.class))) {
                new C0063a4(eb.c().get(), new Size(eb.f.getWidth(), eb.f.getHeight()), i3);
            } else {
                Class<?> cls2 = eb.h;
                if (cls2 == C0690rh.class || (cls2 != null && cls2.equals(C0690rh.class))) {
                    new C0063a4(eb.c().get(), new Size(eb.f.getWidth(), eb.f.getHeight()), i3);
                } else {
                    Class<?> cls3 = eb.h;
                    if (cls3 == C0583oh.class || (cls3 != null && cls3.equals(C0583oh.class))) {
                        new C0063a4(eb.c().get(), new Size(eb.f.getWidth(), eb.f.getHeight()), i3);
                    }
                }
            }
        }
        ep.h = 2;
        try {
            Jb.b(ep.e);
            C0622pk.g("ProcessingCaptureSession", "== initSession (id=" + i + ")");
            try {
                C0414js c0414jsE = ep.a.e();
                ep.g = c0414jsE;
                C0797ug.d(c0414jsE.b().get(0).e).a(new V4(17, ep), C0505mb.p());
                Iterator<Eb> it = ep.g.b().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    executor = ep.b;
                    if (!zHasNext) {
                        break;
                    }
                    Eb next = it.next();
                    m.add(next);
                    C0797ug.d(next.e).a(new I(21, next), executor);
                }
                C0414js.f fVar = new C0414js.f();
                fVar.a(c0414js);
                fVar.a.clear();
                fVar.b.a.clear();
                fVar.a(ep.g);
                if (fVar.j && fVar.i) {
                    z = true;
                }
                C0509mf.c("Cannot transform the SessionConfig", z);
                C0414js c0414jsB = fVar.b();
                cameraDevice.getClass();
                Xj<Void> xjC = ep.d.c(c0414jsB, cameraDevice, c0096av);
                xjC.a(new C0797ug.b(xjC, ep.new a()), executor);
                return xjC;
            } catch (Throwable th) {
                Jb.a(ep.e);
                throw th;
            }
        } catch (Eb.a e) {
            return new Th.a(e);
        }
    }

    public static void j(List<W7> list) {
        Iterator<W7> it = list.iterator();
        while (it.hasNext()) {
            Iterator<AbstractC0572o6> it2 = it.next().e.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final Xj a() {
        C0622pk.a("ProcessingCaptureSession");
        Xj xjA = this.d.a();
        int iS = P5.s(this.h);
        if (iS == 1 || iS == 3) {
            xjA.a(new I(22, this), this.b);
        }
        this.h = 5;
        return xjA;
    }

    @Override // defpackage.InterfaceC0288g8
    public final Xj<Void> c(final C0414js c0414js, final CameraDevice cameraDevice, final C0096av c0096av) {
        int i = this.h;
        C0509mf.c("Invalid state state:".concat(Wn.k(i)), i == 1);
        C0509mf.c("SessionConfig contains no surfaces", !c0414js.b().isEmpty());
        C0622pk.a("ProcessingCaptureSession");
        List<Eb> listB = c0414js.b();
        this.e = listB;
        ScheduledExecutorService scheduledExecutorService = this.c;
        Executor executor = this.b;
        C0761tg c0761tgB = C0761tg.b(Jb.c(listB, executor, scheduledExecutorService));
        InterfaceC0784u3 interfaceC0784u3 = new InterfaceC0784u3() { // from class: Dp
            @Override // defpackage.InterfaceC0784u3
            public final Xj apply(Object obj) {
                return Ep.i(this.b, c0414js, cameraDevice, c0096av, (List) obj);
            }
        };
        c0761tgB.getClass();
        return C0797ug.f(C0797ug.f(c0761tgB, interfaceC0784u3, executor), new V1(6, new S2(18, this)), executor);
    }

    @Override // defpackage.InterfaceC0288g8
    public final void close() {
        C0622pk.a("ProcessingCaptureSession");
        if (this.h == 3) {
            this.a.j();
            this.h = 4;
        }
        this.d.close();
    }

    @Override // defpackage.InterfaceC0288g8
    public final List<W7> d() {
        return this.i != null ? this.i : Collections.emptyList();
    }

    @Override // defpackage.InterfaceC0288g8
    public final void e(List<W7> list) {
        if (list.isEmpty()) {
            return;
        }
        C0622pk.a("ProcessingCaptureSession");
        int iS = P5.s(this.h);
        if (iS == 0 || iS == 1) {
            this.i = list;
            return;
        }
        if (iS != 2) {
            if (iS == 3 || iS == 4) {
                C0622pk.a("ProcessingCaptureSession");
                j(list);
                return;
            }
            return;
        }
        for (W7 w7 : list) {
            if (w7.c != 2) {
                C0622pk.a("ProcessingCaptureSession");
                Iterator<W9.a<?>> it = C0145c8.a.d(w7.b).c().r().w().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        j(Arrays.asList(w7));
                        break;
                    }
                    CaptureRequest.Key keyF = N5.f(it.next().c());
                    if (keyF.equals(CaptureRequest.CONTROL_AF_TRIGGER) || keyF.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                        this.a.i();
                        break;
                    }
                }
            } else {
                C0145c8.a aVarD = C0145c8.a.d(w7.b);
                S3 s3 = W7.i;
                W9 w9 = w7.b;
                if (w9.C(s3)) {
                    CaptureRequest.Key key = CaptureRequest.JPEG_ORIENTATION;
                    aVarD.a.O(C0322h6.K(key), (Integer) w9.j(s3));
                }
                S3 s4 = W7.j;
                if (w9.C(s4)) {
                    CaptureRequest.Key key2 = CaptureRequest.JPEG_QUALITY;
                    aVarD.a.O(C0322h6.K(key2), Byte.valueOf(((Integer) w9.j(s4)).byteValue()));
                }
                C0145c8 c0145c8C = aVarD.c();
                this.k = c0145c8C;
                k(this.j, c0145c8C);
                this.a.d();
            }
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final C0414js f() {
        return this.f;
    }

    @Override // defpackage.InterfaceC0288g8
    public final void g() {
        C0622pk.a("ProcessingCaptureSession");
        if (this.i != null) {
            Iterator<W7> it = this.i.iterator();
            while (it.hasNext()) {
                Iterator<AbstractC0572o6> it2 = it.next().e.iterator();
                while (it2.hasNext()) {
                    it2.next().a();
                }
            }
            this.i = null;
        }
    }

    @Override // defpackage.InterfaceC0288g8
    public final void h(C0414js c0414js) {
        C0622pk.a("ProcessingCaptureSession");
        this.f = c0414js;
        if (c0414js == null || this.h != 3) {
            return;
        }
        W7 w7 = c0414js.f;
        C0145c8 c0145c8C = C0145c8.a.d(w7.b).c();
        this.j = c0145c8C;
        k(c0145c8C, this.k);
        Iterator it = Collections.unmodifiableList(w7.a).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            InterfaceC0486ls interfaceC0486ls = this.a;
            if (!zHasNext) {
                interfaceC0486ls.b();
                return;
            }
            Class<?> cls = ((Eb) it.next()).h;
            if (cls == C0519mp.class || (cls != null && cls.equals(C0519mp.class))) {
                interfaceC0486ls.g();
                return;
            }
        }
    }

    public final void k(C0145c8 c0145c8, C0145c8 c0145c9) {
        Hm hmL = Hm.L();
        c0145c8.getClass();
        for (W9.a aVar : V0.g(c0145c8)) {
            hmL.O(aVar, V0.h(c0145c8, aVar));
        }
        c0145c9.getClass();
        for (W9.a aVar2 : V0.g(c0145c9)) {
            hmL.O(aVar2, V0.h(c0145c9, aVar2));
        }
        Zn.K(hmL);
        this.a.f();
    }

    @Override // defpackage.InterfaceC0288g8
    public final void b(HashMap map) {
    }
}
