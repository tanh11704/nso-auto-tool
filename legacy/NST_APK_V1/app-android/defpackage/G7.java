package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Iterator;

/* JADX INFO: compiled from: CameraValidator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class G7 {

    /* JADX INFO: compiled from: CameraValidator.java */
    public static class a extends Exception {
        public a(IllegalArgumentException illegalArgumentException) {
            super("Expected camera missing from device.", illegalArgumentException);
        }
    }

    public static void a(Context context, C0860w7 c0860w7, C0932y7 c0932y7) throws a {
        Integer numC;
        if (c0932y7 != null) {
            try {
                numC = c0932y7.c();
                if (numC == null) {
                    C0622pk.g("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e) {
                C0622pk.c("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e);
                return;
            }
        } else {
            numC = null;
        }
        String str = Build.DEVICE;
        V0.u(numC);
        C0622pk.a("CameraValidator");
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c0932y7 == null || numC.intValue() == 1)) {
                Iterator<InterfaceC0573o7> it = C0932y7.c.a(c0860w7.a()).iterator();
                if (!it.hasNext()) {
                    throw new IllegalArgumentException("No available camera can be found");
                }
                it.next();
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (c0932y7 == null || numC.intValue() == 0) {
                    Iterator<InterfaceC0573o7> it2 = C0932y7.b.a(c0860w7.a()).iterator();
                    if (!it2.hasNext()) {
                        throw new IllegalArgumentException("No available camera can be found");
                    }
                    it2.next();
                }
            }
        } catch (IllegalArgumentException e2) {
            C0622pk.b("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + c0860w7.a());
            throw new a(e2);
        }
    }
}
