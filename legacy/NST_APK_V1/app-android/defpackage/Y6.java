package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.List;

/* JADX INFO: compiled from: CameraDeviceCompatApi24Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Y6 extends X6 {
    public Y6(CameraDevice cameraDevice, C0109b7.a aVar) {
        super(cameraDevice, aVar);
    }

    @Override // defpackage.X6, defpackage.C0109b7, U6.a
    public void a(C0450ks c0450ks) throws C0500m6 {
        C0109b7.b(this.a, c0450ks);
        C0450ks.c cVar = c0450ks.a;
        C0823v6.c cVar2 = new C0823v6.c(cVar.f(), cVar.a());
        List<C0089ao> listE = cVar.e();
        C0109b7.a aVar = (C0109b7.a) this.b;
        aVar.getClass();
        C0298gi c0298giB = cVar.b();
        Handler handler = aVar.a;
        try {
            if (c0298giB != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) c0298giB.a.b();
                inputConfiguration.getClass();
                this.a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, C0450ks.a(listE), cVar2, handler);
            } else if (cVar.d() == 1) {
                this.a.createConstrainedHighSpeedCaptureSession(C0109b7.d(listE), cVar2, handler);
            } else {
                this.a.createCaptureSessionByOutputConfigurations(C0450ks.a(listE), cVar2, handler);
            }
        } catch (CameraAccessException e) {
            throw new C0500m6(e);
        }
    }
}
