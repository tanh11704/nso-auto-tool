package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: WaitForRepeatingRequestStart.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fy {
    public final boolean a;
    public final Xj<Void> c;
    public C0607p5.a<Void> d;
    public boolean e;
    public final Object b = new Object();
    public final a f = new a();

    /* JADX INFO: compiled from: WaitForRepeatingRequestStart.java */
    public class a extends CameraCaptureSession.CaptureCallback {
        public a() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
            C0607p5.a<Void> aVar = Fy.this.d;
            if (aVar != null) {
                aVar.d = true;
                C0607p5.d<Void> dVar = aVar.b;
                if (dVar != null && dVar.c.cancel(true)) {
                    aVar.a = null;
                    aVar.b = null;
                    aVar.c = null;
                }
                Fy.this.d = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
            C0607p5.a<Void> aVar = Fy.this.d;
            if (aVar != null) {
                aVar.a(null);
                Fy.this.d = null;
            }
        }
    }

    /* JADX INFO: compiled from: WaitForRepeatingRequestStart.java */
    @FunctionalInterface
    public interface b {
    }

    public Fy(C0270fq c0270fq) {
        boolean zA = c0270fq.a(C0394j8.class);
        this.a = zA;
        if (zA) {
            this.c = C0607p5.a(new R2(19, this));
        } else {
            this.c = Th.c.c;
        }
    }

    public static C0761tg a(CameraDevice cameraDevice, C0450ks c0450ks, List list, ArrayList arrayList, S2 s2) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Uu) it.next()).g());
        }
        C0761tg c0761tgB = C0761tg.b(new Qj(new ArrayList(arrayList2), false, C0505mb.p()));
        Wu wu = new Wu(s2, cameraDevice, c0450ks, list);
        ExecutorC0470lc executorC0470lcP = C0505mb.p();
        c0761tgB.getClass();
        return C0797ug.f(c0761tgB, wu, executorC0470lcP);
    }
}
