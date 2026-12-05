package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import android.view.SurfaceView;
import androidx.camera.core.c;
import androidx.camera.core.e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import javax.microedition.lcdui.Canvas;
import javax.microedition.shell.MicroActivity;
import org.microemu.cldc.btl2cap.Connection;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class N2 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ N2(Object obj, int i, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Runnable runnable = (Runnable) this.d;
                O2.a aVar = (O2.a) this.c;
                aVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    aVar.a();
                }
            case 1:
                ((C0930y5) this.c).b((C0607p5.a) this.d);
                return;
            case 2:
                final F5 f5 = (F5) this.c;
                final long jQ = f5.q();
                C0797ug.e(true, C0607p5.a(new C0607p5.c() { // from class: E5
                    @Override // defpackage.C0607p5.c
                    public final Object e(final C0607p5.a aVar2) {
                        F5 f6 = f5;
                        f6.getClass();
                        final long j = jQ;
                        f6.h(new F5.c() { // from class: A5
                            @Override // F5.c
                            public final boolean a(TotalCaptureResult totalCaptureResult) {
                                if (!F5.n(totalCaptureResult, j)) {
                                    return false;
                                }
                                aVar2.a(null);
                                return true;
                            }
                        });
                        return "waitForSessionUpdateId:" + j;
                    }
                }), (C0607p5.a) this.d, C0505mb.p());
                return;
            case 3:
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) this.d;
                F5.b bVar = (F5.b) this.c;
                bVar.getClass();
                HashSet hashSet = new HashSet();
                for (F5.c cVar : bVar.a) {
                    if (cVar.a(totalCaptureResult)) {
                        hashSet.add(cVar);
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                bVar.a.removeAll(hashSet);
                return;
            case 4:
                ((Surface) this.c).release();
                ((SurfaceTexture) this.d).release();
                return;
            case 5:
                O5 o5 = (O5) this.c;
                o5.getClass();
                StringBuilder sb = new StringBuilder("Use case ");
                String str = (String) this.d;
                sb.append(str);
                sb.append(" INACTIVE");
                o5.r(sb.toString());
                LinkedHashMap linkedHashMap = o5.a.a;
                if (linkedHashMap.containsKey(str)) {
                    C0491lx.a aVar2 = (C0491lx.a) linkedHashMap.get(str);
                    aVar2.d = false;
                    if (!aVar2.c) {
                        linkedHashMap.remove(str);
                    }
                }
                o5.J();
                return;
            case 6:
                ((Canvas) this.c).lambda$wakeDisplayable$2((SurfaceView) this.d);
                return;
            case 7:
                ((Connection) this.c).lambda$openConnection$0((String) this.d);
                return;
            case 8:
                ((Cb) this.c).k.add((Cb.a) this.d);
                return;
            case 9:
                Cb cb = (Cb) this.c;
                Jg jg = cb.c;
                Au au = (Au) this.d;
                Surface surfaceW = au.w(jg, new E7(cb, 1, au));
                Xn xn = cb.a;
                xn.d(true);
                xn.c();
                HashMap map = xn.b;
                if (!map.containsKey(surfaceW)) {
                    map.put(surfaceW, Xn.t);
                }
                cb.h.put(au, surfaceW);
                return;
            case 10:
                final Cb cb2 = (Cb) this.c;
                cb2.i++;
                Xn xn2 = cb2.a;
                xn2.d(true);
                xn2.c();
                final SurfaceTexture surfaceTexture = new SurfaceTexture(xn2.i);
                Iu iu = (Iu) this.d;
                surfaceTexture.setDefaultBufferSize(iu.b.getWidth(), iu.b.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                iu.a(surface, cb2.c, new InterfaceC0863wa() { // from class: Ab
                    @Override // defpackage.InterfaceC0863wa
                    public final void accept(Object obj) {
                        Cb cb3 = cb2;
                        cb3.getClass();
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface.release();
                        cb3.i--;
                        cb3.e();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(cb2, cb2.d);
                return;
            case 11:
                ((e) this.c).d();
                e eVar = (e) this.d;
                if (eVar != null) {
                    eVar.d();
                    return;
                }
                return;
            case 12:
                ((MicroActivity) this.c).lambda$hideAndTreo$15((Tg) this.d);
                return;
            case 13:
                Sq sq = (Sq) ((Hp) this.c).e;
                sq.getClass();
                Pv.a();
                if (sq.g) {
                    return;
                }
                C0509mf.i("onImageCaptured() must be called before onFinalResult()", sq.c.c.isDone());
                sq.a();
                AbstractC0525mv abstractC0525mv = sq.a;
                abstractC0525mv.a().execute(new RunnableC0459l1(abstractC0525mv, 26, (c) this.d));
                return;
            case 14:
                ((Iu.e) this.c).a((Iu.d) this.d);
                return;
            case 15:
                ((InterfaceC0863wa) this.c).accept(new C0462l4(4, (Surface) this.d));
                return;
            default:
                AbstractC0525mv abstractC0525mv2 = (AbstractC0525mv) this.c;
                boolean z = abstractC0525mv2.d() != null;
                abstractC0525mv2.f();
                if (!z) {
                    throw new IllegalStateException("One and only one callback is allowed.");
                }
                C0690rh.d dVarD = abstractC0525mv2.d();
                dVarD.getClass();
                dVarD.onError((C0798uh) this.d);
                return;
        }
    }
}
