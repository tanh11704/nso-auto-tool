package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: CameraDeviceCompatApi28Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Z6 extends Y6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z6(CameraDevice cameraDevice) {
        super(cameraDevice, null);
        cameraDevice.getClass();
    }

    @Override // defpackage.Y6, defpackage.X6, defpackage.C0109b7, U6.a
    public void a(C0450ks c0450ks) throws C0500m6 {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) c0450ks.a.c();
        sessionConfiguration.getClass();
        try {
            this.a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e) {
            throw new C0500m6(e);
        }
    }
}
