package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraDeviceCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class U6 {
    public final C0109b7 a;

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    public interface a {
        void a(C0450ks c0450ks);
    }

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    public static final class b extends CameraDevice.StateCallback {
        public final CameraDevice.StateCallback a;
        public final Executor b;

        public b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.b = executor;
            this.a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(CameraDevice cameraDevice) {
            this.b.execute(new V6(this, cameraDevice, 0));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(CameraDevice cameraDevice) {
            this.b.execute(new V6(this, cameraDevice, 1));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(CameraDevice cameraDevice, int i) {
            this.b.execute(new W6(this, cameraDevice, i, 0));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(CameraDevice cameraDevice) {
            this.b.execute(new RunnableC0459l1(this, 5, cameraDevice));
        }
    }

    public U6(CameraDevice cameraDevice, Handler handler) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.a = new Z6(cameraDevice);
            return;
        }
        if (i >= 24) {
            this.a = new Y6(cameraDevice, new C0109b7.a(handler));
        } else if (i >= 23) {
            this.a = new X6(cameraDevice, new C0109b7.a(handler));
        } else {
            this.a = new C0109b7(cameraDevice, new C0109b7.a(handler));
        }
    }
}
