package defpackage;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraAccessExceptionCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0500m6 extends Exception {
    public static final Set<Integer> c = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));
    public final int b;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));
    }

    public C0500m6(RuntimeException runtimeException) {
        super("Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.", runtimeException);
        this.b = 10001;
        if (c.contains(10001)) {
            new CameraAccessException(10001, null, runtimeException);
        }
    }

    public static C0500m6 a(CameraAccessException cameraAccessException) {
        return new C0500m6(cameraAccessException);
    }

    public C0500m6(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.b = cameraAccessException.getReason();
    }

    public C0500m6(String str, AssertionError assertionError) {
        super(String.format("%s (%d): %s", "CAMERA_CHARACTERISTICS_CREATION_ERROR", 10002, str), assertionError);
        this.b = 10002;
        if (c.contains(10002)) {
            new CameraAccessException(10002, str, assertionError);
        }
    }
}
