package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class F6 implements C0823v6.a {
    public final CameraCaptureSession a;
    public final Object b;

    /* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
    public static class a {
        public final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }
    }

    public F6(CameraCaptureSession cameraCaptureSession, a aVar) {
        cameraCaptureSession.getClass();
        this.a = C0966z5.e(cameraCaptureSession);
        this.b = aVar;
    }

    @Override // defpackage.C0823v6.a
    public int a(ArrayList arrayList, Executor executor, C0536n6 c0536n6) {
        return this.a.captureBurst(arrayList, new C0823v6.b(executor, c0536n6), ((a) this.b).a);
    }

    @Override // defpackage.C0823v6.a
    public int b(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.a.setRepeatingRequest(captureRequest, new C0823v6.b(executor, captureCallback), ((a) this.b).a);
    }
}
