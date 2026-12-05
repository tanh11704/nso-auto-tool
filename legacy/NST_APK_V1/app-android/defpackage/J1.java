package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import androidx.camera.core.e;
import androidx.camera.lifecycle.b;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class J1 implements C0129br.a, C0607p5.c, Fw.a, Nh.a {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ J1(Object obj, int i, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // Fw.a
    public void a(boolean z) {
        ((MicroActivity) this.c).lambda$startTreoAfterRuntimePerms$17((Tg) this.d, z);
    }

    @Override // defpackage.C0607p5.c
    public Object e(C0607p5.a aVar) {
        switch (this.b) {
            case 2:
                ((W5.c) this.c).getClass();
                ((W7.a) this.d).b(new Z5(aVar));
                return "submitStillCapture";
            case 3:
                I7 i7 = (I7) this.c;
                Executor executor = i7.d;
                executor.execute(new RunnableC0967z6(i7, (Context) this.d, executor, aVar, SystemClock.elapsedRealtime(), 1));
                return "CameraX initInternal";
            case 4:
            case 5:
            case 7:
            default:
                Dv dv = (Dv) this.c;
                dv.getClass();
                C0622pk.a("TextureViewImpl");
                Iu iu = dv.h;
                ExecutorC0470lc executorC0470lcP = C0505mb.p();
                Y7 y7 = new Y7(5, aVar);
                Surface surface = (Surface) this.d;
                iu.a(surface, executorC0470lcP, y7);
                return "provideSurface[request=" + dv.h + " surface=" + surface + "]";
            case 6:
                b bVar = (b) this.c;
                I7 i8 = (I7) this.d;
                synchronized (bVar.a) {
                    C0761tg c0761tgB = C0761tg.b(bVar.c);
                    R2 r2 = new R2(17, i8);
                    ExecutorC0470lc executorC0470lcP2 = C0505mb.p();
                    c0761tgB.getClass();
                    RunnableC0753t8 runnableC0753t8F = C0797ug.f(c0761tgB, r2, executorC0470lcP2);
                    runnableC0753t8F.a(new C0797ug.b(runnableC0753t8F, new Bp(aVar, i8)), C0505mb.p());
                    break;
                }
                return "ProcessCameraProvider-initializeCameraX";
            case 8:
                ((AtomicReference) this.c).set(aVar);
                return Yt.d(new StringBuilder(), (String) this.d, "-status");
        }
    }

    @Override // Nh.a
    public void f(Nh nh) {
        e eVar = (e) this.c;
        eVar.getClass();
        ((Nh.a) this.d).f(eVar);
    }
}
