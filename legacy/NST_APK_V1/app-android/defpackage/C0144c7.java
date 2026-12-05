package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceStateCallbacks.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0144c7 extends CameraDevice.StateCallback {
    public final ArrayList a = new ArrayList();

    public C0144c7(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof C0180d7)) {
                this.a.add(stateCallback);
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            C0966z5.g(it.next()).onClosed(cameraDevice);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            C0966z5.g(it.next()).onDisconnected(cameraDevice);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            C0966z5.g(it.next()).onError(cameraDevice, i);
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            C0966z5.g(it.next()).onOpened(cameraDevice);
        }
    }
}
