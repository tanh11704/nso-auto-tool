package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: d8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class C0181d8 implements InterfaceC0784u3, C0607p5.c, AbstractC0950yp.a {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C0181d8(Cb cb, Nc nc) {
        this.b = 1;
        InterfaceC0701rs.a aVar = InterfaceC0701rs.a;
        this.c = cb;
        this.d = nc;
        this.e = aVar;
    }

    public void a() {
        C0914xp.a aVar = (C0914xp.a) this.c;
        C0770tp c0770tp = (C0770tp) this.d;
        InterfaceC0573o7 interfaceC0573o7 = (InterfaceC0573o7) this.e;
        AtomicReference<C0770tp> atomicReference = C0914xp.this.g;
        do {
            if (atomicReference.compareAndSet(c0770tp, null)) {
                c0770tp.a(C0914xp.f.IDLE);
                break;
            }
        } while (atomicReference.get() == c0770tp);
        C0761tg c0761tg = c0770tp.e;
        if (c0761tg != null) {
            c0761tg.cancel(false);
            c0770tp.e = null;
        }
        Yj yj = (Yj) interfaceC0573o7.k();
        synchronized (yj.b) {
            try {
                Yj.a aVar2 = (Yj.a) yj.b.remove(c0770tp);
                if (aVar2 != null) {
                    aVar2.b.set(false);
                    C0505mb.E().execute(new RunnableC0459l1(yj, 12, aVar2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0784u3
    public Xj apply(Object obj) {
        CameraDevice cameraDevice = (CameraDevice) this.e;
        return ((C0216e8) this.c).p((List) obj, (C0414js) this.d, cameraDevice);
    }

    @Override // defpackage.C0607p5.c
    public Object e(C0607p5.a aVar) {
        switch (this.b) {
            case 1:
                Cb cb = (Cb) this.c;
                cb.getClass();
                cb.f(new RunnableC0895x6(cb, (Nc) this.d, (InterfaceC0701rs) this.e, aVar, 2), new H3(1));
                return "Init GlRenderer";
            default:
                ((C0770tp) this.c).getClass();
                InterfaceC0501m7 interfaceC0501m7 = (InterfaceC0501m7) this.d;
                C0734sp c0734sp = new C0734sp(aVar, interfaceC0501m7);
                ((List) this.e).add(c0734sp);
                ((InterfaceC0537n7) interfaceC0501m7).f(C0505mb.p(), c0734sp);
                return "waitForCaptureResult";
        }
    }

    public /* synthetic */ C0181d8(Object obj, Object obj2, Object obj3, int i) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
