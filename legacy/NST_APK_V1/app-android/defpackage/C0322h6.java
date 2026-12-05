package defpackage;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2ImplConfig.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0322h6 extends C0145c8 {
    public static final S3 F = W9.a.a(Integer.TYPE, "camera2.captureRequest.templateType");
    public static final S3 G = W9.a.a(Long.TYPE, "camera2.cameraCaptureSession.streamUseCase");
    public static final S3 H = W9.a.a(N5.h(), "camera2.cameraDevice.stateCallback");
    public static final S3 I = W9.a.a(C0966z5.j(), "camera2.cameraCaptureSession.stateCallback");
    public static final S3 J = W9.a.a(N5.y(), "camera2.cameraCaptureSession.captureCallback");
    public static final S3 K = W9.a.a(C0323h7.class, "camera2.cameraEvent.callback");
    public static final S3 L = W9.a.a(Object.class, "camera2.captureRequest.tag");
    public static final S3 M = W9.a.a(String.class, "camera2.cameraCaptureSession.physicalCameraId");

    /* JADX INFO: renamed from: h6$a */
    /* JADX INFO: compiled from: Camera2ImplConfig.java */
    public static final class a implements InterfaceC0073ae<C0322h6> {
        public final Hm a = Hm.L();

        @Override // defpackage.InterfaceC0073ae
        public final Cm a() {
            throw null;
        }

        public final void c(CaptureRequest.Key key, Object obj) {
            this.a.O(C0322h6.K(key), obj);
        }
    }

    public C0322h6(W9 w9) {
        super(w9);
    }

    public static S3 K(CaptureRequest.Key key) {
        return new S3("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
