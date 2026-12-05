package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: b6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0108b6 {

    /* JADX INFO: renamed from: b6$a */
    /* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
    public static class a {
        public static CaptureRequest.Builder a(CameraDevice cameraDevice, TotalCaptureResult totalCaptureResult) {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    public static void a(CaptureRequest.Builder builder, Zn zn) {
        C0145c8 c0145c8C = C0145c8.a.d(zn).c();
        for (W9.a<?> aVar : c0145c8C.r().w()) {
            CaptureRequest.Key keyF = N5.f(aVar.c());
            try {
                builder.set(keyF, c0145c8C.r().j(aVar));
            } catch (IllegalArgumentException unused) {
                C0622pk.b("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + keyF);
            }
        }
    }

    public static CaptureRequest b(W7 w7, CameraDevice cameraDevice, Map<Eb, Surface> map) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        InterfaceC0751t6 interfaceC0751t6;
        if (cameraDevice == null) {
            return null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(w7.a);
        ArrayList arrayList = new ArrayList();
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = map.get((Eb) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = w7.c;
        if (i < 23 || i2 != 5 || (interfaceC0751t6 = w7.h) == null || !N5.B(interfaceC0751t6.f())) {
            C0622pk.a("Camera2CaptureRequestBuilder");
            builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
        } else {
            C0622pk.a("Camera2CaptureRequestBuilder");
            builderCreateCaptureRequest = a.a(cameraDevice, C0966z5.i(interfaceC0751t6.f()));
        }
        W9 w9 = w7.b;
        a(builderCreateCaptureRequest, (Zn) w9);
        if (!C0145c8.a.d(w9).c().r().C(C0322h6.K(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE)) && !w7.d.equals(Lt.a)) {
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, w7.d);
        }
        S3 s3 = W7.i;
        if (w9.C(s3)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) w9.j(s3));
        }
        S3 s4 = W7.j;
        if (w9.C(s4)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) w9.j(s4)).byteValue()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it2.next());
        }
        builderCreateCaptureRequest.setTag(w7.g);
        return builderCreateCaptureRequest.build();
    }
}
