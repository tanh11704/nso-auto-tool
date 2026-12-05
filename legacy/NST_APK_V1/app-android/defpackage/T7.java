package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: CaptureCallbackAdapter.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class T7 extends CameraCaptureSession.CaptureCallback {
    public final AbstractC0572o6 a;

    public T7(AbstractC0572o6 abstractC0572o6) {
        if (abstractC0572o6 == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.a = abstractC0572o6;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        C0381iv c0381iv;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            C0509mf.c("The tagBundle object from the CaptureResult is not a TagBundle object.", tag instanceof C0381iv);
            c0381iv = (C0381iv) tag;
        } else {
            c0381iv = C0381iv.b;
        }
        this.a.b(new C0822v5(c0381iv, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.a.c(new C0505mb(10));
    }
}
