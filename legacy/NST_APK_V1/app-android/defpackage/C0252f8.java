package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import java.util.Collections;

/* JADX INFO: renamed from: f8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0252f8 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ C0216e8 a;

    public C0252f8(C0216e8 c0216e8) {
        this.a = c0216e8;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        synchronized (this.a.a) {
            try {
                C0414js c0414js = this.a.g;
                if (c0414js == null) {
                    return;
                }
                W7 w7 = c0414js.f;
                C0622pk.a("CaptureSession");
                C0216e8 c0216e8 = this.a;
                c0216e8.q.getClass();
                c0216e8.e(Collections.singletonList(C0562nw.a(w7)));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
