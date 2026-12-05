package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.hardware.camera2.CameraDevice;
import android.view.Surface;
import android.view.SurfaceView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.camera.core.c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.shell.MicroActivity;
import org.microemu.cldc.btspp.Connection;
import ru.playsoftware.j2meloader.GameBootActivity;

/* JADX INFO: renamed from: l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0459l1 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ RunnableC0459l1(Object obj, int i, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 2;
        int i2 = 19;
        switch (this.b) {
            case 0:
                C0495m1 c0495m1 = (C0495m1) this.c;
                c0495m1.getClass();
                ((Nh.a) this.d).f(c0495m1);
                return;
            case 1:
                ((C0930y5) this.c).b((C0607p5.a) this.d);
                return;
            case 2:
                ((AbstractC0572o6) this.c).b((InterfaceC0751t6) this.d);
                return;
            case 3:
                ((AbstractC0572o6) this.c).c((C0505mb) this.d);
                return;
            case 4:
                O5 o5 = (O5) this.c;
                Sl sl = o5.r;
                C0607p5.a aVar = (C0607p5.a) this.d;
                if (sl == null) {
                    aVar.a(Boolean.FALSE);
                    return;
                } else {
                    aVar.a(Boolean.valueOf(o5.a.d(O5.u(sl))));
                    return;
                }
            case 5:
                ((U6.b) this.c).a.onOpened((CameraDevice) this.d);
                return;
            case 6:
                ((Canvas) this.c).lambda$requestSharedInputFocus$3((SurfaceView) this.d);
                return;
            case 7:
                ((Connection) this.c).lambda$openConnection$0((String) this.d);
                return;
            case 8:
                Eb eb = (Eb) this.c;
                String str = (String) this.d;
                eb.getClass();
                try {
                    eb.e.get();
                    eb.e("Surface terminated", Eb.l.decrementAndGet(), Eb.k.get());
                    return;
                } catch (Exception e) {
                    C0622pk.b("DeferrableSurface", "Unexpected surface termination for " + eb + "\nStack Trace:\n" + str);
                    synchronized (eb.a) {
                        try {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", eb, Boolean.valueOf(eb.c), Integer.valueOf(eb.b)), e);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            case 9:
                ((MicroActivity) this.c).setTitle((String) this.d);
                return;
            case 10:
                ((Form) this.c).lambda$append$0((Item) this.d);
                return;
            case 11:
                int i3 = GameBootActivity.c;
                GameBootActivity gameBootActivity = (GameBootActivity) this.c;
                gameBootActivity.getClass();
                d.a aVar2 = new d.a(gameBootActivity);
                aVar2.h(2131820732);
                AlertController.b bVar = aVar2.a;
                bVar.n = false;
                bVar.g = "Không chuẩn bị được game: " + ((Throwable) this.d);
                aVar2.f(2131820739, new DialogInterfaceOnClickListenerC0315h(i, gameBootActivity));
                aVar2.j();
                return;
            case 12:
                ((Yj) this.c).a.i((Yj.a) this.d);
                return;
            case 13:
                Yj.a aVar3 = (Yj.a) this.c;
                if (aVar3.b.get()) {
                    Yj.b bVar2 = (Yj.b) this.d;
                    Throwable th2 = bVar2.b;
                    boolean z = th2 == null;
                    C0914xp.f fVar = C0914xp.f.IDLE;
                    InterfaceC0912xn.a<? super T> aVar4 = aVar3.c;
                    if (!z) {
                        th2.getClass();
                        C0770tp c0770tp = (C0770tp) aVar4;
                        C0761tg c0761tg = c0770tp.e;
                        if (c0761tg != null) {
                            c0761tg.cancel(false);
                            c0770tp.e = null;
                        }
                        c0770tp.a(fVar);
                        return;
                    }
                    if (th2 != null) {
                        throw new IllegalStateException("Result contains an error. Does not contain a value.");
                    }
                    C0770tp c0770tp2 = (C0770tp) aVar4;
                    c0770tp2.getClass();
                    InterfaceC0573o7.a aVar5 = (InterfaceC0573o7.a) bVar2.a;
                    if (aVar5 == InterfaceC0573o7.a.g || aVar5 == InterfaceC0573o7.a.h || aVar5 == InterfaceC0573o7.a.i || aVar5 == InterfaceC0573o7.a.j) {
                        c0770tp2.a(fVar);
                        if (c0770tp2.f) {
                            c0770tp2.f = false;
                            C0761tg c0761tg2 = c0770tp2.e;
                            if (c0761tg2 != null) {
                                c0761tg2.cancel(false);
                                c0770tp2.e = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if ((aVar5 == InterfaceC0573o7.a.d || aVar5 == InterfaceC0573o7.a.e || aVar5 == InterfaceC0573o7.a.c) && !c0770tp2.f) {
                        c0770tp2.a(fVar);
                        ArrayList arrayList = new ArrayList();
                        InterfaceC0537n7 interfaceC0537n7 = c0770tp2.a;
                        C0761tg c0761tgB = C0761tg.b(C0607p5.a(new C0181d8(c0770tp2, interfaceC0537n7, arrayList, i)));
                        S2 s2 = new S2(17, c0770tp2);
                        ExecutorC0470lc executorC0470lcP = C0505mb.p();
                        c0761tgB.getClass();
                        RunnableC0753t8 runnableC0753t8F = C0797ug.f(C0797ug.f(c0761tgB, s2, executorC0470lcP), new V1(6, new R2(15, c0770tp2)), C0505mb.p());
                        c0770tp2.e = runnableC0753t8F;
                        runnableC0753t8F.a(new C0797ug.b(runnableC0753t8F, new C0698rp(c0770tp2, arrayList, interfaceC0537n7)), C0505mb.p());
                        c0770tp2.f = true;
                        return;
                    }
                    return;
                }
                return;
            case 14:
                androidx.camera.core.d dVar = (androidx.camera.core.d) this.c;
                dVar.getClass();
                ((Nh.a) this.d).f(dVar);
                return;
            case 15:
                ((MicroActivity) this.c).lambda$startTreoAfterRuntimePerms$18((Tg) this.d);
                return;
            case 16:
                ((C0519mp.c) this.c).b((Iu) this.d);
                return;
            case 17:
                C0914xp.this.l.b((Iu) this.d);
                return;
            case 18:
                Gp gp = (Gp) this.c;
                gp.getClass();
                Gp.b bVar3 = (Gp.b) this.d;
                Hp hpB = bVar3.b();
                try {
                    bVar3.b().getClass();
                    C0505mb.E().execute(new N2(hpB, 13, gp.b(bVar3)));
                    return;
                } catch (OutOfMemoryError e2) {
                    C0505mb.E().execute(new RunnableC0459l1(hpB, i2, new C0798uh("Processing failed due to low memory.", e2)));
                    return;
                } catch (RuntimeException e3) {
                    C0505mb.E().execute(new RunnableC0459l1(hpB, i2, new C0798uh("Processing failed.", e3)));
                    return;
                } catch (C0798uh e4) {
                    C0505mb.E().execute(new RunnableC0459l1(hpB, i2, e4));
                    return;
                }
            case 19:
                Sq sq = (Sq) ((Hp) this.c).e;
                sq.getClass();
                Pv.a();
                if (sq.g) {
                    return;
                }
                C0509mf.i("onImageCaptured() must be called before onFinalResult()", sq.c.c.isDone());
                sq.a();
                Pv.a();
                AbstractC0525mv abstractC0525mv = sq.a;
                abstractC0525mv.a().execute(new N2(abstractC0525mv, 16, (C0798uh) this.d));
                return;
            case 20:
                ((Yq.f) this.c).c((Typeface) this.d);
                return;
            case 21:
                C0698rp c0698rp = (C0698rp) this.c;
                Bi.e("this$0", c0698rp);
                String str2 = (String) this.d;
                Context context = (Context) c0698rp.b;
                Bi.e("context", context);
                try {
                    Toast.makeText(context, str2, 1).show();
                    return;
                } catch (RuntimeException e5) {
                    C0101b.c.z(C0101b.b, "Could not send crash Toast", e5);
                    return;
                }
            case 22:
                Bu bu = (Bu) this.c;
                bu.getClass();
                ((InterfaceC0863wa) ((AtomicReference) this.d).get()).accept(new C0356i4(bu));
                return;
            case 23:
                ((Iu.e) this.c).a((Iu.d) this.d);
                return;
            case 24:
                ((InterfaceC0863wa) this.c).accept(new C0462l4(3, (Surface) this.d));
                return;
            case 25:
                ((C0489lv) this.c).e.remove((Sq) this.d);
                return;
            case 26:
                C0690rh.d dVarD = ((AbstractC0525mv) this.c).d();
                dVarD.getClass();
                c cVar = (c) this.d;
                cVar.getClass();
                dVarD.onCaptureSuccess(cVar);
                return;
            case 27:
                Dv dv = (Dv) this.c;
                Iu iu = dv.h;
                if (iu != null && iu == ((Iu) this.d)) {
                    dv.h = null;
                    dv.g = null;
                }
                AbstractC0950yp.a aVar6 = dv.l;
                if (aVar6 != null) {
                    ((C0181d8) aVar6).a();
                    dv.l = null;
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) this.c;
                Bi.e("$command", runnable);
                ExecutorC0741sw executorC0741sw = (ExecutorC0741sw) this.d;
                Bi.e("this$0", executorC0741sw);
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC0741sw.a();
                }
        }
    }
}
