package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class N5 {
    public static /* bridge */ /* synthetic */ boolean B(Object obj) {
        return obj instanceof TotalCaptureResult;
    }

    public static /* bridge */ /* synthetic */ CameraCaptureSession.StateCallback b(Object obj) {
        return (CameraCaptureSession.StateCallback) obj;
    }

    public static /* bridge */ /* synthetic */ CameraManager d(Object obj) {
        return (CameraManager) obj;
    }

    public static /* bridge */ /* synthetic */ CaptureRequest.Key f(Object obj) {
        return (CaptureRequest.Key) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return CameraDevice.StateCallback.class;
    }

    public static /* bridge */ /* synthetic */ boolean v(Object obj) {
        return obj instanceof CameraAccessException;
    }

    public static /* bridge */ /* synthetic */ Class y() {
        return CameraCaptureSession.CaptureCallback.class;
    }
}
