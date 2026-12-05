package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraCaptureSessionCompatApi28Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class E6 extends F6 {
    public E6(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // defpackage.F6, defpackage.C0823v6.a
    public final int a(ArrayList arrayList, Executor executor, C0536n6 c0536n6) {
        return this.a.captureBurstRequests(arrayList, executor, c0536n6);
    }

    @Override // defpackage.F6, defpackage.C0823v6.a
    public final int b(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.a.setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
